// default package

import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class vn extends x1e {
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

    @Override // x1e
    public final boolean a() {
        return this.b;
    }

    @Override // x1e
    public final void b() {
        this.a.reverse();
    }

    @Override // x1e
    public final void c() {
        this.a.start();
    }

    @Override // x1e
    public final void d() {
        this.a.cancel();
    }
}
