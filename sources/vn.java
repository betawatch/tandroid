// default package

import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class vn extends v1e {
    public final ObjectAnimator a;
    public final boolean b;

    public vn(AnimationDrawable animationDrawable, boolean z, boolean z2) {
        int i;
        int numberOfFrames = animationDrawable.getNumberOfFrames() - 1;
        if (z) {
            i = numberOfFrames;
            numberOfFrames = 0;
        } else {
            i = 0;
        }
        wn wnVar = new wn();
        int numberOfFrames2 = animationDrawable.getNumberOfFrames();
        wnVar.b = numberOfFrames2;
        int[] iArr = wnVar.a;
        if (iArr == null || iArr.length < numberOfFrames2) {
            iArr = new int[numberOfFrames2];
            wnVar.a = iArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < numberOfFrames2; i3++) {
            int duration = animationDrawable.getDuration(z ? (numberOfFrames2 - i3) - 1 : i3);
            iArr[i3] = duration;
            i2 += duration;
        }
        wnVar.c = i2;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, numberOfFrames);
        ds2.a(ofInt, true);
        ofInt.setDuration(wnVar.c);
        ofInt.setInterpolator(wnVar);
        this.b = z2;
        this.a = ofInt;
    }

    @Override // v1e
    public final boolean a() {
        return this.b;
    }

    @Override // v1e
    public final void b() {
        this.a.reverse();
    }

    @Override // v1e
    public final void c() {
        this.a.start();
    }

    @Override // v1e
    public final void d() {
        this.a.cancel();
    }
}
