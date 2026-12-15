// default package

import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class xma implements kv7 {
    public final /* synthetic */ TLRPC.Dialog a;
    public final /* synthetic */ AtomicReference b;
    public final /* synthetic */ View c;
    public final /* synthetic */ qna d;

    public xma(qna qnaVar, TLRPC.Dialog dialog, AtomicReference atomicReference, View view) {
        this.d = qnaVar;
        this.a = dialog;
        this.b = atomicReference;
        this.c = view;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qna qnaVar = this.d;
        ag9 ag9Var = qnaVar.v1;
        ona onaVar = qnaVar.C1;
        a aVar = qnaVar.q2;
        long longValue = ((Long) objArr[0]).longValue();
        TLRPC.Dialog dialog = this.a;
        if (longValue == (-dialog.id)) {
            ArrayList arrayList = onaVar.f;
            AtomicReference atomicReference = this.b;
            boolean z = (arrayList == null && ij7.s1(qnaVar.a).j4.l(-dialog.id) != null) || atomicReference.get() == null;
            onaVar.f = ij7.s1(qnaVar.a).j4.l(-dialog.id);
            onaVar.d = klc.w(ij7.s1(qnaVar.a).X1(Long.valueOf(dialog.id)));
            onaVar.e = klc.x(ij7.s1(qnaVar.a).X1(Long.valueOf(dialog.id)));
            if (z) {
                onaVar.f();
            }
            if (onaVar.f != null) {
                ov7.f(qnaVar.a).n(this, ov7.v5);
            }
            if (z) {
                ag9Var.setVisibility(0);
                ag9Var.setAlpha(0.0f);
                aVar.setVisibility(0);
                aVar.setAlpha(0.0f);
                if (klc.w(ij7.s1(qnaVar.a).X1(Long.valueOf(dialog.id)))) {
                    aVar.setTitle(ri3.t(ij7.s1(qnaVar.a).X1(Long.valueOf(dialog.id))));
                    aVar.setSubtitle(fi6.M0(2131745303, null));
                } else if (bf2.o0(qnaVar.a, dialog.id)) {
                    int i3 = qnaVar.a;
                    aVar.setTitle(ms4.i(i3, ij7.s1(i3).M0(Long.valueOf(-dialog.id)), false));
                    aVar.setSubtitle(fi6.M0(2131745303, null));
                } else {
                    aVar.setTitle(ij7.s1(qnaVar.a).M0(Long.valueOf(-dialog.id)).title);
                    aVar.setSubtitle(fi6.M0(2131745283, null));
                }
                qnaVar.D2 = qnaVar.C2;
                jza jzaVar = qnaVar.s2;
                if (jzaVar != null) {
                    jzaVar.d();
                }
                int[] iArr = new int[2];
                jza jzaVar2 = new jza(new so4(0.0f));
                kza kzaVar = new kza(1000.0f);
                gw1 gw1Var = qnaVar.W1;
                kzaVar.b((gw1Var == null || !gw1Var.b) ? 800.0f : 10.0f);
                kzaVar.a(1.0f);
                jzaVar2.m = kzaVar;
                qnaVar.s2 = jzaVar2;
                jzaVar2.b(new ima(this, this.c, iArr, (byte) 1));
                qnaVar.s2.a(new qx0(this, (byte) 12));
                qnaVar.s2.h();
                if (atomicReference.get() != null) {
                    bm.r((Runnable) atomicReference.get());
                    atomicReference.set(null);
                }
            }
        }
    }
}
