// default package

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yka implements ut7 {
    public final /* synthetic */ TLRPC.Dialog a;
    public final /* synthetic */ AtomicReference b;
    public final /* synthetic */ View c;
    public final /* synthetic */ qla d;

    public yka(qla qlaVar, TLRPC.Dialog dialog, AtomicReference atomicReference, View view) {
        this.d = qlaVar;
        this.a = dialog;
        this.b = atomicReference;
        this.c = view;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qla qlaVar = this.d;
        ce9 ce9Var = qlaVar.v1;
        ola olaVar = qlaVar.C1;
        a aVar = qlaVar.q2;
        long longValue = ((Long) objArr[0]).longValue();
        TLRPC.Dialog dialog = this.a;
        if (longValue == (-dialog.id)) {
            ArrayList arrayList = olaVar.f;
            AtomicReference atomicReference = this.b;
            boolean z = (arrayList == null && qh7.s1(qlaVar.a).j4.l(-dialog.id) != null) || atomicReference.get() == null;
            olaVar.f = qh7.s1(qlaVar.a).j4.l(-dialog.id);
            olaVar.d = ijc.w(qh7.s1(qlaVar.a).X1(Long.valueOf(dialog.id)));
            olaVar.e = ijc.x(qh7.s1(qlaVar.a).X1(Long.valueOf(dialog.id)));
            if (z) {
                olaVar.f();
            }
            if (olaVar.f != null) {
                yt7.f(qlaVar.a).n(this, yt7.v5);
            }
            if (z) {
                ce9Var.setVisibility(0);
                ce9Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (ijc.w(qh7.s1(qlaVar.a).X1(Long.valueOf(dialog.id)))) {
                    aVar.setTitle(ai3.t(qh7.s1(qlaVar.a).X1(Long.valueOf(dialog.id))));
                    aVar.setSubtitle(fg6.M0(2131745342, null));
                } else if (se2.o0(qlaVar.a, dialog.id)) {
                    int i3 = qlaVar.a;
                    aVar.setTitle(vr4.j(i3, qh7.s1(i3).M0(Long.valueOf(-dialog.id)), false));
                    aVar.setSubtitle(fg6.M0(2131745342, null));
                } else {
                    aVar.setTitle(qh7.s1(qlaVar.a).M0(Long.valueOf(-dialog.id)).title);
                    aVar.setSubtitle(fg6.M0(2131745322, null));
                }
                qlaVar.D2 = qlaVar.C2;
                jxa jxaVar = qlaVar.s2;
                if (jxaVar != null) {
                    jxaVar.d();
                }
                int[] iArr = new int[2];
                jxa jxaVar2 = new jxa(new ao4(0.0f));
                kxa kxaVar = new kxa(1000.0f);
                gw1 gw1Var = qlaVar.W1;
                kxaVar.b((gw1Var == null || !gw1Var.b) ? 800.0f : 10.0f);
                kxaVar.a(1.0f);
                jxaVar2.m = kxaVar;
                qlaVar.s2 = jxaVar2;
                jxaVar2.b(new jka(this, this.c, iArr, (byte) 1));
                qlaVar.s2.a(new lx0(this, (byte) 12));
                qlaVar.s2.h();
                if (atomicReference.get() != null) {
                    ul.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
