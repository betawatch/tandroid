// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yla extends xe9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final vn6 e = new vn6();
    public final /* synthetic */ gma f;

    public yla(gma gmaVar, Context context) {
        this.f = gmaVar;
        this.c = context;
        E();
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return zf9Var.f != 1;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        vn6 vn6Var = this.e;
        vn6Var.b();
        gma gmaVar = this.f;
        long j = djc.h(gmaVar.a).n;
        if (gmaVar.Q1) {
            xla xlaVar = new xla();
            xlaVar.id = Long.MAX_VALUE;
            arrayList.add(xlaVar);
            vn6Var.k(xlaVar.id, xlaVar);
        }
        if (!li7.s1(gmaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) li7.s1(gmaVar.a).E.get(0);
            arrayList.add(dialog);
            vn6Var.k(dialog.id, dialog);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = li7.s1(gmaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog2 instanceof TLRPC.TL_dialog) {
                long j2 = dialog2.id;
                if (j2 != j && !fi3.B(j2)) {
                    if (fi3.D(dialog2.id)) {
                        if (dialog2.folder_id == 1) {
                            arrayList2.add(dialog2);
                        } else {
                            arrayList.add(dialog2);
                        }
                        vn6Var.k(dialog2.id, dialog2);
                    } else {
                        TLRPC.Chat M0 = li7.s1(gmaVar.a).M0(Long.valueOf(-dialog2.id));
                        if (M0 != null && !ve2.r0(M0) && ((!M0.gigagroup || ve2.N(M0)) && (!ve2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog2.folder_id == 1) {
                                arrayList2.add(dialog2);
                            } else {
                                arrayList.add(dialog2);
                            }
                            vn6Var.k(dialog2.id, dialog2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        hw1 hw1Var = gmaVar.W1;
        if (hw1Var != null) {
            int i2 = hw1Var.a;
            if (i2 == 1) {
                ArrayList arrayList4 = new ArrayList(arrayList.subList(0, Math.min(4, arrayList.size())));
                arrayList.clear();
                arrayList.addAll(arrayList4);
            } else if (i2 == 2) {
                while (!arrayList.isEmpty() && arrayList.size() < 80) {
                    arrayList.add((TLRPC.Dialog) j10.g(1, arrayList));
                }
            }
        }
        f();
    }

    @Override // df9
    public final int b() {
        int size = this.d.size();
        return size != 0 ? size + 1 : size;
    }

    @Override // df9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        TLRPC.Dialog dialog;
        if (zf9Var.f != 0) {
            return;
        }
        jma jmaVar = (jma) zf9Var.a;
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                dialog = (TLRPC.Dialog) arrayList.get(i2);
                if (dialog == null) {
                    gma gmaVar = this.f;
                    jmaVar.d((TLRPC.TL_forumTopic) gmaVar.M1.get(dialog), li7.s1(gmaVar.a).B2(dialog.id), false);
                    long j = dialog.id;
                    jmaVar.c(j, gmaVar.L1.h(j) >= 0, null);
                    return;
                }
                return;
            }
        }
        dialog = null;
        if (dialog == null) {
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        gma gmaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            view.setLayoutParams(new lf9(-1, am.M((!gmaVar.Y1 || gmaVar.f2[1] == null) ? 56.0f : 109.0f)));
        } else {
            wla wlaVar = new wla(this, context, gmaVar.H0);
            wlaVar.setLayoutParams(new lf9(-1, am.M(100.0f)));
            view = wlaVar;
        }
        return new ie9(view);
    }
}
