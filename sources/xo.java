// default package

import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class xo extends uee {
    public final ObjectAnimator a;
    public final boolean b;

    public xo(AnimationDrawable animationDrawable, boolean z, boolean z2) {
        int i;
        int numberOfFrames = animationDrawable.getNumberOfFrames() - 1;
        if (z) {
            i = numberOfFrames;
            numberOfFrames = 0;
        } else {
            i = 0;
        }
        yo yoVar = new yo();
        int numberOfFrames2 = animationDrawable.getNumberOfFrames();
        yoVar.b = numberOfFrames2;
        int[] iArr = yoVar.a;
        if (iArr == null || iArr.length < numberOfFrames2) {
            iArr = new int[numberOfFrames2];
            yoVar.a = iArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < numberOfFrames2; i3++) {
            int duration = animationDrawable.getDuration(z ? (numberOfFrames2 - i3) - 1 : i3);
            iArr[i3] = duration;
            i2 += duration;
        }
        yoVar.c = i2;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, numberOfFrames);
        lu2.a(ofInt, true);
        ofInt.setDuration(yoVar.c);
        ofInt.setInterpolator(yoVar);
        this.b = z2;
        this.a = ofInt;
    }

    @Override // uee
    public final boolean a() {
        return this.b;
    }

    @Override // uee
    public final void b() {
        this.a.reverse();
    }

    @Override // uee
    public final void c() {
        this.a.start();
    }

    @Override // uee
    public final void d() {
        this.a.cancel();
    }
}
