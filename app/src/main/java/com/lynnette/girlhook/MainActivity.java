package com.lynnette.girlhook;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;

import com.lynnette.girlhook.constants.UIConstants;
import com.lynnette.girlhook.factory.TestDataFactory;
import com.lynnette.girlhook.hook.HookTestHandler;
import com.lynnette.girlhook.model.TestStruct;
import com.lynnette.girlhook.ui.DriftAnimationController;

import java.util.List;

/**
 * Main Activity for GirlHook demo application.
 * Demonstrates the GirlHook framework's ability to hook Java methods.
 */
public class MainActivity extends AppCompatActivity {

    static {
        System.loadLibrary("girlhook");
    }

    private static final String TAG = "MainActivity";
    private static final String HOOKED_TEXT = "动态方法被hook！！";
    private static final String NOT_HOOKED_TEXT = "动态方法没被Hook";
    private static final String STATIC_HOOKED_TEXT = "静态方法被hook！！";
    private static final String STATIC_NOT_HOOKED_TEXT = "静态方法没被Hook";

    // UI Components
    private TextView sampleTextView;
    private TextView sampleTextView2;
    private TextView hookTextView;
    private TextView hookStaticTextView;
    private TextView param1;
    private TextView param2;
    private TextView intervalValue;
    private TextView execTime;
    
    // Controllers and Handlers
    private volatile boolean keepRunning = true;
    private DriftAnimationController driftController;
    private final HookTestHandler hookTestHandler = new HookTestHandler();
    
    // Configuration
    private int intervalMs = UIConstants.DEFAULT_INTERVAL_MS;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        hideActionBar();
        setContentView(R.layout.activity_main);
        
        initializeViews();
        setupKeepScreenOnSwitch();
        setupIntervalSeekBar();
        startDriftAnimation();
        startTestingThread();
    }
    
    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopTestingThread();
        stopDriftAnimation();
    }
    
    /**
     * Hide the action bar for full-screen experience.
     */
    private void hideActionBar() {
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
    }
    
    /**
     * Initialize all view references.
     */
    private void initializeViews() {
        sampleTextView = findViewById(R.id.sample_text);
        sampleTextView2 = findViewById(R.id.sample_text2);
        hookTextView = findViewById(R.id.textifhooked);
        hookStaticTextView = findViewById(R.id.textifhooked2);
        param1 = findViewById(R.id.textParam1);
        param2 = findViewById(R.id.textParam2);
        intervalValue = findViewById(R.id.interval_value);
        execTime = findViewById(R.id.execution_time);
    }
    
    /**
     * Setup the keep screen on switch.
     */
    private void setupKeepScreenOnSwitch() {
        Switch keepScreenOnSwitch = findViewById(R.id.keep_screen_on_switch);
        keepScreenOnSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
            } else {
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
            }
        });
    }
    
    /**
     * Setup the interval seek bar for controlling test frequency.
     */
    private void setupIntervalSeekBar() {
        SeekBar seekBar = findViewById(R.id.interval_seekbar);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                intervalMs = Math.max(progress, UIConstants.MIN_INTERVAL_MS);
                intervalValue.setText(intervalMs + " ms");
            }

            public void onStartTrackingTouch(SeekBar seekBar) {}
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }
    
    /**
     * Start the drift animation controller.
     */
    private void startDriftAnimation() {
        FrameLayout floatWrapper = findViewById(R.id.float_wrapper);
        driftController = new DriftAnimationController(floatWrapper, this::updateUIDisplays);
        driftController.start();
    }
    
    /**
     * Stop the drift animation.
     */
    private void stopDriftAnimation() {
        if (driftController != null) {
            driftController.stop();
        }
    }
    
    /**
     * Update UI displays with current values.
     */
    private void updateUIDisplays() {
        sampleTextView.setText("原方法调用次数：" + hookTestHandler.getInstanceCallCount());
        sampleTextView2.setText("原方法调用次数：" + HookTestHandler.getStaticCallCount());
        param1.setText(getInstanceParameterDisplay());
        param2.setText(getStaticParameterDisplay());
    }
    
    private String instanceParamDisplay = "";
    private String staticParamDisplay = "";
    
    private String getInstanceParameterDisplay() {
        return instanceParamDisplay;
    }
    
    private String getStaticParameterDisplay() {
        return staticParamDisplay;
    }
    
    /**
     * Start the background testing thread.
     */
    private void startTestingThread() {
        long startTime = System.currentTimeMillis();
        
        new Thread(() -> {
            while (keepRunning) {
                runTestIteration(startTime);
                sleep();
            }
        }).start();
    }
    
    /**
     * Stop the testing thread.
     */
    private void stopTestingThread() {
        keepRunning = false;
    }
    
    /**
     * Run a single test iteration.
     */
    private void runTestIteration(long startTime) {
        long elapsed = System.currentTimeMillis() - startTime;
        
        if (hookTestHandler.getInstanceCallCount() <= HookTestHandler.getStaticCallCount()) {
            runInstanceMethodTest(elapsed);
        } else {
            runStaticMethodTest(elapsed);
        }
    }
    
    /**
     * Run instance method test.
     */
    private void runInstanceMethodTest(long elapsed) {
        TestStruct testStruct = TestDataFactory.createTestStruct(UIConstants.TEST_CHAR_A);
        double[] doubleArray = TestDataFactory.createDoubleArray();
        String[] stringArray = TestDataFactory.createStringArray();
        TestStruct[] structArray = TestDataFactory.createTestStructArray();
        List<String> stringList = TestDataFactory.createStringList();
        
        TestStruct result = hookTestHandler.loopFunction(
            testStruct, doubleArray, stringArray, structArray, stringList, "aaa");
        
        instanceParamDisplay = hookTestHandler.getInstanceInputParameter(testStruct);
        
        runOnUiThread(() -> {
            execTime.setText("已执行时间：" + elapsed / 1000 + " s");
            updateHookStatus(result.tint > 1);
        });
    }
    
    /**
     * Run static method test.
     */
    private void runStaticMethodTest(long elapsed) {
        boolean result = HookTestHandler.loopFunctionStatic(
            2, 3, 4, 5, 6, 7,
            0, 11, 22, 33, 44, 55, 66, 77,
            0xdeadbeefcafecaf1L, 0xdeadbeefcafecaf2L);
        
        staticParamDisplay = HookTestHandler.getStaticInputParameter(2);
        
        runOnUiThread(() -> {
            execTime.setText("已执行时间：" + elapsed / 1000 + " s");
            updateStaticHookStatus(result);
        });
    }
    
    /**
     * Update hook status display for instance method.
     */
    private void updateHookStatus(boolean isHooked) {
        hookTextView.setText(isHooked ? HOOKED_TEXT : NOT_HOOKED_TEXT);
    }
    
    /**
     * Update hook status display for static method.
     */
    private void updateStaticHookStatus(boolean isHooked) {
        hookStaticTextView.setText(isHooked ? STATIC_HOOKED_TEXT : STATIC_NOT_HOOKED_TEXT);
    }
    
    /**
     * Sleep for the configured interval.
     */
    private void sleep() {
        try {
            Thread.sleep(intervalMs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    // The following methods are kept for GirlHook framework compatibility
    // They delegate to HookTestHandler for better code organization
    
    /**
     * Wrapper method for hook testing - delegates to HookTestHandler.
     * This method signature is used by the GirlHook framework for hooking.
     */
    private TestStruct loopFunction(TestStruct structTest, double[] darraytest, 
                                    String[] sarraytest, TestStruct[] structArray, 
                                    List<String> ListTest, String modtest) {
        return hookTestHandler.loopFunction(structTest, darraytest, sarraytest, 
                                           structArray, ListTest, modtest);
    }
    
    /**
     * Wrapper static method for hook testing - delegates to HookTestHandler.
     * This method signature is used by the GirlHook framework for hooking.
     */
    private static boolean loopFunction_static(long x2, int x3, int x4, int x5, int x6, int x7,
                                              double v0, double v1, double v2, double v3,
                                              double v4, double v5, double v6, double v7,
                                              long stackV1, long stackV2) {
        return HookTestHandler.loopFunctionStatic(x2, x3, x4, x5, x6, x7,
                                                  v0, v1, v2, v3, v4, v5, v6, v7,
                                                  stackV1, stackV2);
    }
    
    /**
     * Test caller method (instance) - delegates to HookTestHandler.
     */
    private int testCaller(int in) {
        return hookTestHandler.testCaller(in);
    }
    
    /**
     * Test caller method (static) - delegates to HookTestHandler.
     */
    private static int testCaller_static(int in) {
        return HookTestHandler.testCallerStatic(in);
    }

}
