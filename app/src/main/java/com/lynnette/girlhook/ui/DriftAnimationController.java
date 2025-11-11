package com.lynnette.girlhook.ui;

import android.widget.FrameLayout;
import android.os.Handler;
import android.os.Looper;
import com.lynnette.girlhook.constants.UIConstants;

/**
 * Handles the floating view animation with vertical drift effect.
 */
public class DriftAnimationController {
    
    private final FrameLayout floatWrapper;
    private final Handler handler;
    private final Runnable updateCallback;
    
    private boolean movingDown = true;
    private int currentOffset = 0;
    
    public DriftAnimationController(FrameLayout floatWrapper, Runnable updateCallback) {
        this.floatWrapper = floatWrapper;
        this.handler = new Handler(Looper.getMainLooper());
        this.updateCallback = updateCallback;
    }
    
    /**
     * Start the drift animation.
     */
    public void start() {
        handler.post(driftRunnable);
    }
    
    /**
     * Stop the drift animation.
     */
    public void stop() {
        handler.removeCallbacks(driftRunnable);
    }
    
    private final Runnable driftRunnable = new Runnable() {
        @Override
        public void run() {
            if (floatWrapper == null) return;
            
            updateOffset();
            applyOffset();
            
            if (updateCallback != null) {
                updateCallback.run();
            }
            
            handler.postDelayed(this, UIConstants.MOVE_INTERVAL_MS);
        }
    };
    
    private void updateOffset() {
        currentOffset += movingDown ? UIConstants.MOVE_STEP_PIXELS : -UIConstants.MOVE_STEP_PIXELS;
        
        if (currentOffset >= UIConstants.MAX_OFFSET_PIXELS) {
            currentOffset = UIConstants.MAX_OFFSET_PIXELS;
            movingDown = false;
        } else if (currentOffset <= UIConstants.MIN_OFFSET_PIXELS) {
            currentOffset = UIConstants.MIN_OFFSET_PIXELS;
            movingDown = true;
        }
    }
    
    private void applyOffset() {
        floatWrapper.setTranslationY(currentOffset);
    }
}
