// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yqc extends AnimatorListenerAdapter {
    public final /* synthetic */ zqc a;

    public yqc(zqc zqcVar) {
        this.a = zqcVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        zqc zqcVar = this.a;
        zqcVar.e = zqcVar.c;
        zqcVar.f = zqcVar.d;
        SecureRandom secureRandom = Utilities.b;
        zqcVar.c = gl.M(12.0f) + secureRandom.nextInt(gl.M(16.0f));
        zqcVar.d = gl.M(12.0f) + secureRandom.nextInt(gl.M(16.0f));
        ValueAnimator valueAnimator = zqcVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
