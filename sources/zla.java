// default package

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zla implements uv7 {
    public final /* synthetic */ yxb a;
    public final /* synthetic */ AtomicReference b;
    public final /* synthetic */ View c;
    public final /* synthetic */ rma d;

    public zla(rma rmaVar, yxb yxbVar, AtomicReference atomicReference, View view) {
        this.d = rmaVar;
        this.a = yxbVar;
        this.b = atomicReference;
        this.c = view;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rma rmaVar = this.d;
        kf9 kf9Var = rmaVar.y1;
        pma pmaVar = rmaVar.F1;
        a aVar = rmaVar.t2;
        long longValue = ((Long) objArr[0]).longValue();
        yxb yxbVar = this.a;
        if (longValue == (-yxbVar.id)) {
            ArrayList arrayList = pmaVar.f;
            AtomicReference atomicReference = this.b;
            boolean z = (arrayList == null && gj7.w1(rmaVar.a).m4.m(-yxbVar.id) != null) || atomicReference.get() == null;
            pmaVar.f = gj7.w1(rmaVar.a).m4.m(-yxbVar.id);
            pmaVar.d = n6f.w(gj7.w1(rmaVar.a).b2(Long.valueOf(yxbVar.id)));
            pmaVar.e = n6f.x(gj7.w1(rmaVar.a).b2(Long.valueOf(yxbVar.id)));
            if (z) {
                pmaVar.f();
            }
            if (pmaVar.f != null) {
                yv7.f(rmaVar.a).n(this, yv7.z5);
            }
            if (z) {
                kf9Var.setVisibility(0);
                kf9Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (n6f.w(gj7.w1(rmaVar.a).b2(Long.valueOf(yxbVar.id)))) {
                    aVar.setTitle(fj3.t(gj7.w1(rmaVar.a).b2(Long.valueOf(yxbVar.id))));
                    aVar.setSubtitle(ki6.M0(2131745225, null));
                } else if (pe2.o0(rmaVar.a, yxbVar.id)) {
                    int i3 = rmaVar.a;
                    aVar.setTitle(kt4.i(i3, gj7.w1(i3).O0(Long.valueOf(-yxbVar.id)), false));
                    aVar.setSubtitle(ki6.M0(2131745225, null));
                } else {
                    aVar.setTitle(gj7.w1(rmaVar.a).O0(Long.valueOf(-yxbVar.id)).title);
                    aVar.setSubtitle(ki6.M0(2131745205, null));
                }
                rmaVar.G2 = rmaVar.F2;
                xxa xxaVar = rmaVar.v2;
                if (xxaVar != null) {
                    xxaVar.d();
                }
                int[] iArr = new int[2];
                xxa xxaVar2 = new xxa(new op4(0.0f));
                yxa yxaVar = new yxa(1000.0f);
                yv1 yv1Var = rmaVar.Z1;
                yxaVar.b((yv1Var == null || !yv1Var.b) ? 800.0f : 10.0f);
                yxaVar.a(1.0f);
                xxaVar2.m = yxaVar;
                rmaVar.v2 = xxaVar2;
                xxaVar2.b(new kla(this, this.c, iArr, (byte) 1));
                rmaVar.v2.a(new yx0(this, (byte) 12));
                rmaVar.v2.h();
                if (atomicReference.get() != null) {
                    nm.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
