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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh implements a08, bk0, obf, re, OnFailureListener, wz6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wh(int i, c08 c08Var, vj vjVar, wj wjVar, TextView textView) {
        this.a = i;
        this.b = c08Var;
        this.c = vjVar;
        this.d = wjVar;
        this.e = textView;
    }

    @Override // wz6
    public final void c(String str, ArrayList arrayList) {
        mpb mpbVar = (mpb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == mpbVar.O) {
            mpbVar.M = (byte) 1;
            mpbVar.N = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                vz6 vz6Var = (vz6) obj;
                if (!hashSet.contains(vz6Var.a)) {
                    hashSet.add(vz6Var.a);
                    arrayList2.add(vz6Var);
                }
            }
            if (arrayList2.isEmpty()) {
                mpbVar.x = null;
                mpbVar.y = true;
                mpbVar.f();
                return;
            }
            mpbVar.y = false;
            mpbVar.w = false;
            mpbVar.b();
            c3b c3bVar = mpbVar.d;
            if (c3bVar != null) {
                c3bVar.setVisibility(0);
            }
            mpbVar.d0 = nm.M(10.0f);
            mpbVar.x = arrayList;
            mpbVar.e0 = 0;
            mpbVar.f0 = Integer.valueOf(str2.length());
            c3b c3bVar2 = mpbVar.d;
            if (c3bVar2 != null) {
                c3bVar2.invalidate();
            }
            n82 n82Var = mpbVar.f;
            if (n82Var != null) {
                n82Var.f();
            }
        }
    }

    @Override // bk0
    public final void e(fk0 fk0Var, List list) {
        nm.h3(new bv((uo6) this.b, (String) this.c, fk0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override // a08
    public final void f(c08 c08Var, int i) {
        c08 c08Var2 = (c08) this.b;
        vj vjVar = (vj) this.c;
        wj wjVar = (wj) this.d;
        TextView textView = (TextView) this.e;
        qk.g(null, null, 0L, this.a, 3, c08Var2, vjVar, wjVar);
        qk.e(textView, c08Var2, vjVar, wjVar);
    }

    @Override // obf
    public final Object h(Integer num, Object obj) {
        int i;
        atc atcVar;
        eqa eqaVar = (eqa) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        ule uleVar = (ule) this.e;
        View view = (View) obj;
        x6b x6bVar = eqaVar.e;
        if (num.intValue() == -1 || num.intValue() == -2 || num.intValue() == 0 || eqaVar.T) {
            return Boolean.FALSE;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= x6bVar.d().size()) {
                i = -1;
                atcVar = null;
                break;
            }
            if (((atc) x6bVar.d().get(i2)).collection_id == num.intValue()) {
                i = i2;
                atcVar = (atc) x6bVar.d().get(i2);
                break;
            }
            i2++;
        }
        int i3 = this.a;
        String q = gj3.q(mk7.w1(i3).f2(eqaVar.c));
        boolean h = x6bVar.h();
        if (TextUtils.isEmpty(q) && !h) {
            return Boolean.FALSE;
        }
        h16 K = h16.K(eVar, view);
        K.Z(new w39(eqaVar));
        K.l(R.drawable.menu_gift_add, fj6.M0(2131750116, null), new o39(eqaVar, (byte) 2), h);
        byte b = 1;
        K.l(R.drawable.msg_share, fj6.M0(2131750112, null), new bv(eqaVar, i3, q, atcVar, context, uleVar, eVar), !TextUtils.isEmpty(q));
        K.l(R.drawable.msg_edit, fj6.M0(2131750114, null), new zw8(eqaVar, atcVar, (byte) 25), h);
        K.l(R.drawable.tabs_reorder, fj6.M0(2131750113, null), new o39(eqaVar, b), h);
        K.m(R.drawable.msg_delete, new n19(eqaVar, i, atcVar, b), fj6.M0(2131750115, null), h, true);
        eqaVar.N = K;
        K.c0();
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        fdb fdbVar = (fdb) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        fk8 fk8Var = (fk8) this.d;
        b81 b81Var = (b81) this.e;
        fdbVar.y = false;
        ug4.g(exc, true);
        if ((exc instanceof eo7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && fdbVar.isAttachedToWindow()) {
            nm.i3(new xma((Object) fdbVar, (Object) bitmap, i, (Object) fk8Var, (byte) 8), 2000L);
        } else {
            b81Var.a(new ArrayList());
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        a4b a4bVar = (a4b) this.b;
        Context context = (Context) this.c;
        ule uleVar = (ule) this.d;
        nbf nbfVar = (nbf) this.e;
        mu0 mu0Var = a4bVar.k;
        vk vkVar = vk.b;
        if (mu0Var != null && a4bVar.t == vkVar) {
            zeVar.dismiss();
            a4bVar.k.run();
            return;
        }
        y3b y3bVar = (y3b) a4bVar.r.get(a4bVar.t);
        if (y3bVar != null) {
            uk ukVar = y3bVar.c;
            h7b u = h7b.u(this.a, a4bVar.t);
            uk m = u.e ? uk.m(u.m()) : null;
            if (m == null || ukVar.b <= m.b) {
                e21 e21Var = a4bVar.o;
                if (e21Var != null) {
                    e21Var.a(false);
                    a4bVar.o = null;
                }
                nbfVar.a(y3bVar, zeVar.h(i, true, true));
                return;
            }
            vk vkVar2 = a4bVar.t;
            if (vkVar2 == vk.a) {
                new a9b(context, uleVar, ukVar.a(), 14, null, null, 0L).show();
            } else if (vkVar2 == vkVar) {
                new vfe(context, uleVar, ukVar, null).show();
            }
        }
    }

    public /* synthetic */ wh(uo6 uo6Var, String str, String str2, String str3, int i) {
        this.b = uo6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public /* synthetic */ wh(fdb fdbVar, Bitmap bitmap, int i, fk8 fk8Var, b81 b81Var) {
        this.b = fdbVar;
        this.c = bitmap;
        this.a = i;
        this.d = fk8Var;
        this.e = b81Var;
    }

    public /* synthetic */ wh(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
