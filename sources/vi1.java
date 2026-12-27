// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vi1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ bqd d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ vi1(int i, d01 d01Var, bqd bqdVar, LinearLayout linearLayout, long j, Context context, c1c c1cVar) {
        this.b = i;
        this.c = d01Var;
        this.d = bqdVar;
        this.n = linearLayout;
        this.e = j;
        this.f = context;
        this.h = c1cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        long j;
        byte b = this.a;
        Object obj = this.n;
        Object obj2 = this.c;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                c1c c1cVar = (c1c) obj3;
                d01 d01Var = (d01) obj2;
                ol7 ol7Var = (ol7) obj;
                if (!c1cVar.revoked) {
                    ol7Var.run();
                    break;
                } else {
                    int i = this.b;
                    TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(c1cVar.bot_id));
                    if (b2 != null) {
                        wp7.w1(i).k3(b2, 0, true, new xi1(d01Var, this.f, i, this.e, this.d, (byte) 0));
                        break;
                    }
                }
                break;
            case 1:
                d01 d01Var2 = (d01) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                c1c c1cVar2 = (c1c) obj3;
                int i2 = this.b;
                bw0 g = bw0.g(i2);
                g.n();
                g.o();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = g.j;
                if (arrayList2 != null) {
                    arrayList.addAll(arrayList2);
                }
                ArrayList arrayList3 = g.l;
                if (arrayList3 != null) {
                    arrayList.addAll(arrayList3);
                }
                arrayList.add(0, aee.h(i2).f());
                ViewGroup viewGroup = d01Var2.b;
                bqd bqdVar = this.d;
                w66 w66Var = new w66(viewGroup, bqdVar, linearLayout, false, false, true);
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    TLObject tLObject = (TLObject) arrayList.get(i3);
                    if (tLObject instanceof TLRPC.User) {
                        j = ((TLRPC.User) tLObject).id;
                    } else {
                        if (tLObject instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                            if (xg2.V(chat)) {
                                j = -chat.id;
                            }
                        }
                        i3 = i4;
                    }
                    bqd bqdVar2 = bqdVar;
                    c1c c1cVar3 = c1cVar2;
                    bqdVar = bqdVar2;
                    w66Var.f(tLObject, j == this.e, new cg(i2, j, d01Var2, c1cVar3, bqdVar2, this.f));
                    c1cVar2 = c1cVar3;
                    i3 = i4;
                }
                w66Var.t = false;
                w66Var.s = (short) 0;
                w66Var.Y(5);
                w66Var.d0(an.M(24.0f), 0.0f);
                w66Var.c0();
                break;
            default:
                vj7 vj7Var = (vj7) obj3;
                ege egeVar = (ege) obj;
                if (((qx1) obj2) != null && vj7Var.q1.h0) {
                    int i5 = this.b;
                    if (!wp7.w1(i5).B2()) {
                        tfb v = tfb.v(i5, false);
                        hl m = v.e ? hl.m(v.m()) : null;
                        if (!vj7Var.l1 && (m == null || m.b < vj7Var.u1.b)) {
                            long a = vj7Var.u1.a();
                            long j2 = this.e;
                            new mhb(this.f, this.d, a, 13, ix4.h(i5, j2), null, j2).show();
                            break;
                        } else {
                            egeVar.a(new wj7(vj7Var.u1, vj7Var.v1));
                            vj7Var.dismiss();
                            break;
                        }
                    } else {
                        i5.b(i5);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ vi1(vj7 vj7Var, qx1 qx1Var, int i, Context context, bqd bqdVar, long j, ege egeVar) {
        this.h = vj7Var;
        this.c = qx1Var;
        this.b = i;
        this.f = context;
        this.d = bqdVar;
        this.e = j;
        this.n = egeVar;
    }

    public /* synthetic */ vi1(c1c c1cVar, int i, d01 d01Var, Context context, long j, bqd bqdVar, ol7 ol7Var) {
        this.h = c1cVar;
        this.b = i;
        this.c = d01Var;
        this.f = context;
        this.e = j;
        this.d = bqdVar;
        this.n = ol7Var;
    }
}
