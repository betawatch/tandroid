// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yg implements my7, lj0, rmc, vd, OnFailureListener, my6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yg(int i, oy7 oy7Var, fj fjVar, gj gjVar, TextView textView) {
        this.a = i;
        this.b = oy7Var;
        this.c = fjVar;
        this.d = gjVar;
        this.e = textView;
    }

    @Override // lj0
    public final void b(qj0 qj0Var, List list) {
        bm.f3(new pu((un6) this.b, (String) this.c, qj0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override // rmc
    public final Object f(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        lpa lpaVar = (lpa) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        yxb yxbVar = (yxb) this.e;
        View view = (View) obj;
        t6b t6bVar = lpaVar.e;
        if (num.intValue() == -1 || num.intValue() == -2 || num.intValue() == 0 || lpaVar.Q) {
            return Boolean.FALSE;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= t6bVar.d().size()) {
                i = -1;
                tL_starGiftCollection = null;
                break;
            }
            if (((TL_stars.TL_starGiftCollection) t6bVar.d().get(i2)).collection_id == num.intValue()) {
                i = i2;
                tL_starGiftCollection = (TL_stars.TL_starGiftCollection) t6bVar.d().get(i2);
                break;
            }
            i2++;
        }
        int i3 = this.a;
        String q = si3.q(lj7.s1(i3).b2(lpaVar.c));
        boolean h = t6bVar.h();
        if (TextUtils.isEmpty(q) && !h) {
            return Boolean.FALSE;
        }
        s06 K = s06.K(eVar, view);
        K.Z(new t29(lpaVar));
        byte b = 2;
        K.l(R.drawable.menu_gift_add, hi6.M0(2131750187, null), new l29(lpaVar, b), h);
        K.l(R.drawable.msg_share, hi6.M0(2131750183, null), new pu(lpaVar, i3, q, tL_starGiftCollection, context, yxbVar, eVar), !TextUtils.isEmpty(q));
        K.l(R.drawable.msg_edit, hi6.M0(2131750185, null), new wz8((Object) lpaVar, (Object) tL_starGiftCollection, (byte) 6), h);
        K.l(R.drawable.tabs_reorder, hi6.M0(2131750184, null), new l29(lpaVar, (byte) 1), h);
        K.m(R.drawable.msg_delete, new iy8(lpaVar, i, tL_starGiftCollection, b), hi6.M0(2131750186, null), h, true);
        lpaVar.K = K;
        K.c0();
        return Boolean.TRUE;
    }

    @Override // my6
    public final void i(String str, ArrayList arrayList) {
        bpb bpbVar = (bpb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == bpbVar.L) {
            bpbVar.J = (byte) 1;
            bpbVar.K = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ly6 ly6Var = (ly6) obj;
                if (!hashSet.contains(ly6Var.a)) {
                    hashSet.add(ly6Var.a);
                    arrayList2.add(ly6Var);
                }
            }
            if (arrayList2.isEmpty()) {
                bpbVar.x = null;
                bpbVar.y = true;
                bpbVar.f();
                return;
            }
            bpbVar.y = false;
            bpbVar.w = false;
            bpbVar.b();
            iib iibVar = bpbVar.d;
            if (iibVar != null) {
                iibVar.setVisibility(0);
            }
            bpbVar.a0 = bm.M(10.0f);
            bpbVar.x = arrayList;
            bpbVar.b0 = 0;
            bpbVar.c0 = Integer.valueOf(str2.length());
            iib iibVar2 = bpbVar.d;
            if (iibVar2 != null) {
                iibVar2.invalidate();
            }
            t82 t82Var = bpbVar.f;
            if (t82Var != null) {
                t82Var.f();
            }
        }
    }

    @Override // my7
    public final void k(oy7 oy7Var, int i) {
        oy7 oy7Var2 = (oy7) this.b;
        fj fjVar = (fj) this.c;
        gj gjVar = (gj) this.d;
        TextView textView = (TextView) this.e;
        dk.g(null, null, 0L, this.a, 3, oy7Var2, fjVar, gjVar);
        dk.e(textView, oy7Var2, fjVar, gjVar);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        w3b w3bVar = (w3b) this.b;
        Context context = (Context) this.c;
        yxb yxbVar = (yxb) this.d;
        qmc qmcVar = (qmc) this.e;
        du0 du0Var = w3bVar.k;
        jk jkVar = jk.b;
        if (du0Var != null && w3bVar.t == jkVar) {
            deVar.dismiss();
            w3bVar.k.run();
            return;
        }
        u3b u3bVar = (u3b) w3bVar.r.get(w3bVar.t);
        if (u3bVar != null) {
            ik ikVar = u3bVar.c;
            d7b u = d7b.u(this.a, w3bVar.t);
            ik m = u.e ? ik.m(u.m()) : null;
            if (m == null || ikVar.b <= m.b) {
                u11 u11Var = w3bVar.o;
                if (u11Var != null) {
                    u11Var.a(false);
                    w3bVar.o = null;
                }
                qmcVar.a(u3bVar, deVar.h(i, true, true));
                return;
            }
            jk jkVar2 = w3bVar.t;
            if (jkVar2 == jk.a) {
                new y8b(context, yxbVar, ikVar.a(), 14, null, null, 0L).show();
            } else if (jkVar2 == jkVar) {
                new trb(context, yxbVar, ikVar, null).show();
            }
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        idb idbVar = (idb) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        ui8 ui8Var = (ui8) this.d;
        u71 u71Var = (u71) this.e;
        idbVar.y = false;
        bg4.g(exc, true);
        if ((exc instanceof an7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && idbVar.isAttachedToWindow()) {
            bm.g3(new pla((Object) idbVar, (Object) bitmap, i, (Object) ui8Var, (byte) 8), 2000L);
        } else {
            u71Var.a(new ArrayList());
        }
    }

    public /* synthetic */ yg(un6 un6Var, String str, String str2, String str3, int i) {
        this.b = un6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public /* synthetic */ yg(idb idbVar, Bitmap bitmap, int i, ui8 ui8Var, u71 u71Var) {
        this.b = idbVar;
        this.c = bitmap;
        this.a = i;
        this.d = ui8Var;
        this.e = u71Var;
    }

    public /* synthetic */ yg(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
