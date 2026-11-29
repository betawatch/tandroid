// default package

import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wn extends xtd {
    public final ObjectAnimator a;
    public final boolean b;

    public wn(AnimationDrawable animationDrawable, boolean z, boolean z2) {
        int i;
        int numberOfFrames = animationDrawable.getNumberOfFrames() - 1;
        if (z) {
            i = numberOfFrames;
            numberOfFrames = 0;
        } else {
            i = 0;
        }
        xn xnVar = new xn();
        int numberOfFrames2 = animationDrawable.getNumberOfFrames();
        xnVar.b = numberOfFrames2;
        int[] iArr = xnVar.a;
        if (iArr == null || iArr.length < numberOfFrames2) {
            iArr = new int[numberOfFrames2];
            xnVar.a = iArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < numberOfFrames2; i3++) {
            int duration = animationDrawable.getDuration(z ? (numberOfFrames2 - i3) - 1 : i3);
            iArr[i3] = duration;
            i2 += duration;
        }
        xnVar.c = i2;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, numberOfFrames);
        yq2.a(ofInt, true);
        ofInt.setDuration(xnVar.c);
        ofInt.setInterpolator(xnVar);
        this.b = z2;
        this.a = ofInt;
    }

    @Override // xtd
    public final boolean a() {
        return this.b;
    }

    @Override // xtd
    public final void b() {
        this.a.reverse();
    }

    @Override // xtd
    public final void c() {
        this.a.start();
    }

    @Override // xtd
    public final void d() {
        this.a.cancel();
    }
}
