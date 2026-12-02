// default package

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ze1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ TLObject h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ ze1(af1 af1Var, String str, TLObject tLObject, int i, boolean z, TLRPC.TL_error tL_error, TLRPC.TL_username tL_username, boolean z2) {
        this.e = af1Var;
        this.f = str;
        this.h = tLObject;
        this.d = i;
        this.b = z;
        this.n = tL_error;
        this.r = tL_username;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        Object obj = this.r;
        Object obj2 = this.n;
        TLObject tLObject = this.h;
        Serializable serializable = this.f;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                af1 af1Var = (af1) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) obj;
                jf1 jf1Var = af1Var.a;
                ArrayList arrayList = jf1Var.x;
                ArrayList arrayList2 = jf1Var.w;
                arrayList.remove((String) serializable);
                boolean z = tLObject instanceof TLRPC.TL_boolTrue;
                int i2 = this.d;
                boolean z2 = this.b;
                TLRPC.TL_username tL_username2 = null;
                if (z) {
                    jf1Var.n0(i2, z2, false);
                } else {
                    boolean z3 = this.c;
                    if (tL_error == null || !"USERNAMES_ACTIVE_TOO_MUCH".equals(tL_error.text)) {
                        jf1Var.o0(tL_username, z3, true);
                    } else {
                        tL_username.active = z2;
                        jf1Var.n0(i2, z2, false);
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, jf1Var.getResourceProvider(), jf1Var.getParentActivity());
                        String M0 = ue6.M0(2131743314, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = ue6.M0(2131743315, null);
                        alertDialog$Builder.j(ue6.M0(2131747545, null), new ah(af1Var, tL_username, z3, (byte) 4));
                        alertDialog$Builder.o();
                    }
                }
                i = ((e) jf1Var).currentAccount;
                TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(jf1Var.f0()));
                jf1Var.getMessagesController().H5(X1, tL_username.username, tL_username.active);
                if (jf1Var.y != 0 && arrayList2 != null) {
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        if (((TLRPC.TL_username) obj4).active) {
                            break;
                        }
                    }
                    int size2 = arrayList2.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 < size2) {
                            Object obj5 = arrayList2.get(i4);
                            i4++;
                            TLRPC.TL_username tL_username3 = (TLRPC.TL_username) obj5;
                            if (tL_username3.editable) {
                                tL_username2 = tL_username3;
                            }
                        }
                    }
                    if (tL_username2 != null) {
                        jf1Var.o0(tL_username2, true, false);
                        jf1Var.getMessagesController().H5(X1, tL_username2.username, tL_username2.active);
                        break;
                    }
                }
                break;
            default:
                oca ocaVar = (oca) obj3;
                vi7 messagesStorage = ocaVar.getMessagesStorage();
                boolean z4 = this.b;
                messagesStorage.k1((ArrayList) serializable, true, false, false, 0, false, !z4 ? 1 : 0, 0L);
                gl.d3(new pt9(ocaVar, this.c, (TLRPC.Message) tLObject, (ArrayList) obj2, z4, (ArrayList) obj, this.d));
                break;
        }
    }

    public /* synthetic */ ze1(oca ocaVar, ArrayList arrayList, boolean z, boolean z2, TLRPC.Message message, ArrayList arrayList2, ArrayList arrayList3, int i) {
        this.e = ocaVar;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = message;
        this.n = arrayList2;
        this.r = arrayList3;
        this.d = i;
    }
}
