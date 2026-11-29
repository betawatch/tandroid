// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wga extends t99 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final zj6 e = new zj6();
    public final /* synthetic */ dha f;

    public wga(dha dhaVar, Context context) {
        this.f = dhaVar;
        this.c = context;
        E();
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.f != 1;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        zj6 zj6Var = this.e;
        zj6Var.b();
        dha dhaVar = this.f;
        long j = aec.h(dhaVar.a).n;
        if (dhaVar.U1) {
            vga vgaVar = new vga();
            vgaVar.id = Long.MAX_VALUE;
            arrayList.add(vgaVar);
            zj6Var.k(vgaVar.id, vgaVar);
        }
        if (!ye7.t1(dhaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) ye7.t1(dhaVar.a).E.get(0);
            arrayList.add(dialog);
            zj6Var.k(dialog.id, dialog);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = ye7.t1(dhaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog2 instanceof TLRPC.TL_dialog) {
                long j2 = dialog2.id;
                if (j2 != j && !fh3.B(j2)) {
                    if (fh3.D(dialog2.id)) {
                        if (dialog2.folder_id == 1) {
                            arrayList2.add(dialog2);
                        } else {
                            arrayList.add(dialog2);
                        }
                        zj6Var.k(dialog2.id, dialog2);
                    } else {
                        TLRPC.Chat N0 = ye7.t1(dhaVar.a).N0(Long.valueOf(-dialog2.id));
                        if (N0 != null && !de2.r0(N0) && ((!N0.gigagroup || de2.N(N0)) && (!de2.T(N0) || N0.creator || (((tL_chatAdminRights = N0.admin_rights) != null && tL_chatAdminRights.post_messages) || N0.megagroup)))) {
                            if (dialog2.folder_id == 1) {
                                arrayList2.add(dialog2);
                            } else {
                                arrayList.add(dialog2);
                            }
                            zj6Var.k(dialog2.id, dialog2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        zv1 zv1Var = dhaVar.a2;
        if (zv1Var != null) {
            int i2 = zv1Var.a;
            if (i2 == 1) {
                ArrayList arrayList4 = new ArrayList(arrayList.subList(0, Math.min(4, arrayList.size())));
                arrayList.clear();
                arrayList.addAll(arrayList4);
            } else if (i2 == 2) {
                while (!arrayList.isEmpty() && arrayList.size() < 80) {
                    arrayList.add((TLRPC.Dialog) b10.g(1, arrayList));
                }
            }
        }
        f();
    }

    @Override // aa9
    public final int b() {
        int size = this.d.size();
        return size != 0 ? size + 1 : size;
    }

    @Override // aa9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        TLRPC.Dialog dialog;
        if (xa9Var.f != 0) {
            return;
        }
        hha hhaVar = (hha) xa9Var.a;
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                dialog = (TLRPC.Dialog) arrayList.get(i2);
                if (dialog == null) {
                    dha dhaVar = this.f;
                    hhaVar.d((TLRPC.TL_forumTopic) dhaVar.Q1.get(dialog), ye7.t1(dhaVar.a).C2(dialog.id), false);
                    long j = dialog.id;
                    hhaVar.c(j, dhaVar.P1.h(j) >= 0, null);
                    return;
                }
                return;
            }
        }
        dialog = null;
        if (dialog == null) {
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        dha dhaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            view.setLayoutParams(new ja9(-1, hm.L((!dhaVar.c2 || dhaVar.j2[1] == null) ? 56.0f : 109.0f)));
        } else {
            uga ugaVar = new uga(this, context, dhaVar.J0);
            ugaVar.setLayoutParams(new ja9(-1, hm.L(100.0f)));
            view = ugaVar;
        }
        return new e99(view);
    }
}
