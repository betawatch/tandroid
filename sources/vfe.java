// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vfe extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ xfe c;

    public /* synthetic */ vfe(xfe xfeVar, int i, byte b) {
        this.a = b;
        this.c = xfeVar;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        xfe xfeVar = this.c;
        switch (b) {
            case 0:
                xfeVar.r = 0;
                xfeVar.setBackgroundColor(i);
                xfeVar.invalidate();
                break;
            default:
                xfeVar.setBackgroundColor(i);
                xfeVar.r = 0;
                xfeVar.invalidate();
                break;
        }
    }
}
