// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yka extends sd9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final lm6 e = new lm6();
    public final /* synthetic */ fla f;

    public yka(fla flaVar, Context context) {
        this.f = flaVar;
        this.c = context;
        E();
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ue9Var.f != 1;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        lm6 lm6Var = this.e;
        lm6Var.b();
        fla flaVar = this.f;
        long j = nic.h(flaVar.a).n;
        if (flaVar.Q1) {
            xka xkaVar = new xka();
            xkaVar.id = Long.MAX_VALUE;
            arrayList.add(xkaVar);
            lm6Var.k(xkaVar.id, xkaVar);
        }
        if (!kh7.s1(flaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) kh7.s1(flaVar.a).E.get(0);
            arrayList.add(dialog);
            lm6Var.k(dialog.id, dialog);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = kh7.s1(flaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog2 instanceof TLRPC.TL_dialog) {
                long j2 = dialog2.id;
                if (j2 != j && !uh3.B(j2)) {
                    if (uh3.D(dialog2.id)) {
                        if (dialog2.folder_id == 1) {
                            arrayList2.add(dialog2);
                        } else {
                            arrayList.add(dialog2);
                        }
                        lm6Var.k(dialog2.id, dialog2);
                    } else {
                        TLRPC.Chat M0 = kh7.s1(flaVar.a).M0(Long.valueOf(-dialog2.id));
                        if (M0 != null && !ne2.r0(M0) && ((!M0.gigagroup || ne2.N(M0)) && (!ne2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog2.folder_id == 1) {
                                arrayList2.add(dialog2);
                            } else {
                                arrayList.add(dialog2);
                            }
                            lm6Var.k(dialog2.id, dialog2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        bw1 bw1Var = flaVar.W1;
        if (bw1Var != null) {
            int i2 = bw1Var.a;
            if (i2 == 1) {
                ArrayList arrayList4 = new ArrayList(arrayList.subList(0, Math.min(4, arrayList.size())));
                arrayList.clear();
                arrayList.addAll(arrayList4);
            } else if (i2 == 2) {
                while (!arrayList.isEmpty() && arrayList.size() < 80) {
                    arrayList.add((TLRPC.Dialog) a10.g(1, arrayList));
                }
            }
        }
        f();
    }

    @Override // yd9
    public final int b() {
        int size = this.d.size();
        return size != 0 ? size + 1 : size;
    }

    @Override // yd9
    public final int d(int i) {
        return i == 0 ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
        TLRPC.Dialog dialog;
        if (ue9Var.f != 0) {
            return;
        }
        ila ilaVar = (ila) ue9Var.a;
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                dialog = (TLRPC.Dialog) arrayList.get(i2);
                if (dialog == null) {
                    fla flaVar = this.f;
                    ilaVar.d((TLRPC.TL_forumTopic) flaVar.M1.get(dialog), kh7.s1(flaVar.a).B2(dialog.id), false);
                    long j = dialog.id;
                    ilaVar.c(j, flaVar.L1.h(j) >= 0, null);
                    return;
                }
                return;
            }
        }
        dialog = null;
        if (dialog == null) {
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        fla flaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            view.setLayoutParams(new ge9(-1, pl.M((!flaVar.Y1 || flaVar.f2[1] == null) ? 56.0f : 109.0f)));
        } else {
            wka wkaVar = new wka(this, context, flaVar.H0);
            wkaVar.setLayoutParams(new ge9(-1, pl.M(100.0f)));
            view = wkaVar;
        }
        return new dd9(view);
    }
}
