// default package

import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class wn extends dce {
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
        it2.a(ofInt, true);
        ofInt.setDuration(xnVar.c);
        ofInt.setInterpolator(xnVar);
        this.b = z2;
        this.a = ofInt;
    }

    @Override // dce
    public final boolean a() {
        return this.b;
    }

    @Override // dce
    public final void b() {
        this.a.reverse();
    }

    @Override // dce
    public final void c() {
        this.a.start();
    }

    @Override // dce
    public final void d() {
        this.a.cancel();
    }
}
