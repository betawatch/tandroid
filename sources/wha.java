// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wha extends qa9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final ik6 e = new ik6();
    public final /* synthetic */ dia f;

    public wha(dia diaVar, Context context) {
        this.f = diaVar;
        this.c = context;
        E();
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ub9Var.f != 1;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        ik6 ik6Var = this.e;
        ik6Var.b();
        dia diaVar = this.f;
        long j = wec.h(diaVar.a).n;
        if (diaVar.U1) {
            vha vhaVar = new vha();
            vhaVar.id = Long.MAX_VALUE;
            arrayList.add(vhaVar);
            ik6Var.k(vhaVar.id, vhaVar);
        }
        if (!ef7.s1(diaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) ef7.s1(diaVar.a).E.get(0);
            arrayList.add(dialog);
            ik6Var.k(dialog.id, dialog);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = ef7.s1(diaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog2 instanceof TLRPC.TL_dialog) {
                long j2 = dialog2.id;
                if (j2 != j && !ig3.B(j2)) {
                    if (ig3.D(dialog2.id)) {
                        if (dialog2.folder_id == 1) {
                            arrayList2.add(dialog2);
                        } else {
                            arrayList.add(dialog2);
                        }
                        ik6Var.k(dialog2.id, dialog2);
                    } else {
                        TLRPC.Chat M0 = ef7.s1(diaVar.a).M0(Long.valueOf(-dialog2.id));
                        if (M0 != null && !gd2.r0(M0) && ((!M0.gigagroup || gd2.N(M0)) && (!gd2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog2.folder_id == 1) {
                                arrayList2.add(dialog2);
                            } else {
                                arrayList.add(dialog2);
                            }
                            ik6Var.k(dialog2.id, dialog2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        cv1 cv1Var = diaVar.a2;
        if (cv1Var != null) {
            int i2 = cv1Var.a;
            if (i2 == 1) {
                ArrayList arrayList4 = new ArrayList(arrayList.subList(0, Math.min(4, arrayList.size())));
                arrayList.clear();
                arrayList.addAll(arrayList4);
            } else if (i2 == 2) {
                while (!arrayList.isEmpty() && arrayList.size() < 80) {
                    arrayList.add((TLRPC.Dialog) b00.g(1, arrayList));
                }
            }
        }
        f();
    }

    @Override // xa9
    public final int b() {
        int size = this.d.size();
        return size != 0 ? size + 1 : size;
    }

    @Override // xa9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        TLRPC.Dialog dialog;
        if (ub9Var.f != 0) {
            return;
        }
        gia giaVar = (gia) ub9Var.a;
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                dialog = (TLRPC.Dialog) arrayList.get(i2);
                if (dialog == null) {
                    dia diaVar = this.f;
                    giaVar.d((TLRPC.TL_forumTopic) diaVar.Q1.get(dialog), ef7.s1(diaVar.a).B2(dialog.id), false);
                    long j = dialog.id;
                    giaVar.c(j, diaVar.P1.h(j) >= 0, null);
                    return;
                }
                return;
            }
        }
        dialog = null;
        if (dialog == null) {
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        dia diaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            view.setLayoutParams(new gb9(-1, hl.M((!diaVar.c2 || diaVar.j2[1] == null) ? 56.0f : 109.0f)));
        } else {
            uha uhaVar = new uha(this, context, diaVar.J0);
            uhaVar.setLayoutParams(new gb9(-1, hl.M(100.0f)));
            view = uhaVar;
        }
        return new ba9(view);
    }
}
