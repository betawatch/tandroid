// default package

import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vo extends fyf {
    public final ObjectAnimator a;
    public final boolean b;

    public vo(AnimationDrawable animationDrawable, boolean z, boolean z2) {
        int i;
        int numberOfFrames = animationDrawable.getNumberOfFrames() - 1;
        if (z) {
            i = numberOfFrames;
            numberOfFrames = 0;
        } else {
            i = 0;
        }
        wo woVar = new wo();
        int numberOfFrames2 = animationDrawable.getNumberOfFrames();
        woVar.b = numberOfFrames2;
        int[] iArr = woVar.a;
        if (iArr == null || iArr.length < numberOfFrames2) {
            iArr = new int[numberOfFrames2];
            woVar.a = iArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < numberOfFrames2; i3++) {
            int duration = animationDrawable.getDuration(z ? (numberOfFrames2 - i3) - 1 : i3);
            iArr[i3] = duration;
            i2 += duration;
        }
        woVar.c = i2;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, numberOfFrames);
        du2.a(ofInt, true);
        ofInt.setDuration(woVar.c);
        ofInt.setInterpolator(woVar);
        this.b = z2;
        this.a = ofInt;
    }

    @Override // fyf
    public final boolean a() {
        return this.b;
    }

    @Override // fyf
    public final void b() {
        this.a.reverse();
    }

    @Override // fyf
    public final void c() {
        this.a.start();
    }

    @Override // fyf
    public final void d() {
        this.a.cancel();
    }
}
