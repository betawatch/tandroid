// default package

import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vm extends jtd {
    public final ObjectAnimator a;
    public final boolean b;

    public vm(AnimationDrawable animationDrawable, boolean z, boolean z2) {
        int i;
        int numberOfFrames = animationDrawable.getNumberOfFrames() - 1;
        if (z) {
            i = numberOfFrames;
            numberOfFrames = 0;
        } else {
            i = 0;
        }
        wm wmVar = new wm();
        int numberOfFrames2 = animationDrawable.getNumberOfFrames();
        wmVar.b = numberOfFrames2;
        int[] iArr = wmVar.a;
        if (iArr == null || iArr.length < numberOfFrames2) {
            iArr = new int[numberOfFrames2];
            wmVar.a = iArr;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < numberOfFrames2; i3++) {
            int duration = animationDrawable.getDuration(z ? (numberOfFrames2 - i3) - 1 : i3);
            iArr[i3] = duration;
            i2 += duration;
        }
        wmVar.c = i2;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, numberOfFrames);
        bq2.a(ofInt, true);
        ofInt.setDuration(wmVar.c);
        ofInt.setInterpolator(wmVar);
        this.b = z2;
        this.a = ofInt;
    }

    @Override // jtd
    public final boolean a() {
        return this.b;
    }

    @Override // jtd
    public final void b() {
        this.a.reverse();
    }

    @Override // jtd
    public final void c() {
        this.a.start();
    }

    @Override // jtd
    public final void d() {
        this.a.cancel();
    }
}
