// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vk8 implements ki8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ vk8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0059, code lost:
    
        if (r0.C() != null) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        uhb uhbVar;
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.s7 == null) {
            return;
        }
        bgf bgfVar = photoViewer.o7;
        boolean z = true;
        boolean z2 = (bgfVar == null || (uhbVar = bgfVar.b) == null || uhbVar.f == null) ? false : true;
        boolean z3 = z2 && bgfVar.d;
        photoViewer.s0.R(ex7.J1, z2);
        photoViewer.t7.a(z3, true);
        photoViewer.s7.setSubtext(fj6.M0(z3 ? 2131743000 : 2131743001, null));
        if (z3) {
            bgf bgfVar2 = photoViewer.o7;
            if (bgfVar2.d) {
                if (LocalTranslate.h()) {
                    uhb uhbVar2 = bgfVar2.b;
                    if (uhbVar2 != null) {
                    }
                }
            }
        }
        z = false;
        photoViewer.s0.R(ex7.M1, z);
        if (z) {
            bgf bgfVar3 = photoViewer.o7;
            bgfVar3.getClass();
            String d = bgf.d();
            uhb uhbVar3 = bgfVar3.b;
            String C = uhbVar3 == null ? null : uhbVar3.C();
            if (d == null || d.equals(C)) {
                d = null;
            }
            photoViewer.u7.setSubtext(d != null ? h2f.B0(h2f.H0(d, null, null)) : fj6.M0(2131743001, null));
        }
        photoViewer.J2();
    }

    public final void b(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.Z0.isClickable() != z2) {
            photoViewer.Z0.setClickable(z2);
            photoViewer.Z0.setVisibility(0);
            photoViewer.Z0.clearAnimation();
            photoViewer.Z0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(i63.f).setDuration(150L).withEndAction(new f18((Object) photoViewer, z2, (byte) 3));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        yff yffVar = photoViewer.J2;
        if (yffVar == null) {
            return;
        }
        yffVar.o0((long) (yffVar.U() * photoViewer.K8));
        photoViewer.J2.f0();
        photoViewer.g8.setProgress(photoViewer.K8);
        photoViewer.n();
        zh8 zh8Var = new zh8(this, (byte) 10);
        photoViewer.L2 = zh8Var;
        nm.i3(zh8Var, 860L);
    }
}
