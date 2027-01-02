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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh implements et7, uj0, rjf, te, OnFailureListener, rt6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zh(int i, gt7 gt7Var, xj xjVar, yj yjVar, TextView textView) {
        this.a = i;
        this.b = gt7Var;
        this.c = xjVar;
        this.d = yjVar;
        this.e = textView;
    }

    @Override // rt6
    public final void c(String str, ArrayList arrayList) {
        tcb tcbVar = (tcb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == tcbVar.O) {
            tcbVar.M = (byte) 1;
            tcbVar.N = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                qt6 qt6Var = (qt6) obj;
                if (!hashSet.contains(qt6Var.a)) {
                    hashSet.add(qt6Var.a);
                    arrayList2.add(qt6Var);
                }
            }
            if (arrayList2.isEmpty()) {
                tcbVar.x = null;
                tcbVar.y = true;
                tcbVar.f();
                return;
            }
            tcbVar.y = false;
            tcbVar.w = false;
            tcbVar.b();
            nia niaVar = tcbVar.d;
            if (niaVar != null) {
                niaVar.setVisibility(0);
            }
            tcbVar.d0 = pm.M(10.0f);
            tcbVar.x = arrayList;
            tcbVar.e0 = 0;
            tcbVar.f0 = Integer.valueOf(str2.length());
            nia niaVar2 = tcbVar.d;
            if (niaVar2 != null) {
                niaVar2.invalidate();
            }
            aaa aaaVar = tcbVar.f;
            if (aaaVar != null) {
                aaaVar.f();
            }
        }
    }

    @Override // uj0
    public final void d(yj0 yj0Var, List list) {
        pm.h3(new cv((zi6) this.b, (String) this.c, yj0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override // et7
    public final void f(gt7 gt7Var, int i) {
        gt7 gt7Var2 = (gt7) this.b;
        xj xjVar = (xj) this.c;
        yj yjVar = (yj) this.d;
        TextView textView = (TextView) this.e;
        sk.g(null, null, 0L, this.a, 3, gt7Var2, xjVar, yjVar);
        sk.e(textView, gt7Var2, xjVar, yjVar);
    }

    @Override // rjf
    public final Object h(Integer num, Object obj) {
        int i;
        hxc hxcVar;
        cfa cfaVar = (cfa) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        ave aveVar = (ave) this.e;
        View view = (View) obj;
        dva dvaVar = cfaVar.e;
        if (num.intValue() == -1 || num.intValue() == -2 || num.intValue() == 0 || cfaVar.T) {
            return Boolean.FALSE;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= dvaVar.d().size()) {
                i = -1;
                hxcVar = null;
                break;
            }
            if (((hxc) dvaVar.d().get(i2)).collection_id == num.intValue()) {
                i = i2;
                hxcVar = (hxc) dvaVar.d().get(i2);
                break;
            }
            i2++;
        }
        int i3 = this.a;
        String q = pth.q(rd7.w1(i3).f2(cfaVar.c));
        boolean h = dvaVar.h();
        if (TextUtils.isEmpty(q) && !h) {
            return Boolean.FALSE;
        }
        uv5 K = uv5.K(eVar, view);
        K.Z(new jv8(cfaVar));
        K.l(R.drawable.menu_gift_add, md6.M0(2131750116, null), new bv8(cfaVar, (byte) 2), h);
        byte b = 1;
        K.l(R.drawable.msg_share, md6.M0(2131750112, null), new cv(cfaVar, i3, q, hxcVar, context, aveVar, eVar), !TextUtils.isEmpty(q));
        K.l(R.drawable.msg_edit, md6.M0(2131750114, null), new xo8(cfaVar, hxcVar, (byte) 25), h);
        K.l(R.drawable.tabs_reorder, md6.M0(2131750113, null), new bv8(cfaVar, b), h);
        K.m(R.drawable.msg_delete, new ft8(cfaVar, i, hxcVar, b), md6.M0(2131750115, null), h, true);
        cfaVar.N = K;
        K.c0();
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        e1b e1bVar = (e1b) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        rc8 rc8Var = (rc8) this.d;
        j71 j71Var = (j71) this.e;
        e1bVar.y = false;
        xc4.g(exc, true);
        if ((exc instanceof jh7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && e1bVar.isAttachedToWindow()) {
            pm.i3(new yba((Object) e1bVar, (Object) bitmap, i, (Object) rc8Var, (byte) 8), 2000L);
        } else {
            j71Var.a(new ArrayList());
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        hsa hsaVar = (hsa) this.b;
        Context context = (Context) this.c;
        ave aveVar = (ave) this.d;
        qjf qjfVar = (qjf) this.e;
        yt0 yt0Var = hsaVar.k;
        xk xkVar = xk.b;
        if (yt0Var != null && hsaVar.t == xkVar) {
            bfVar.dismiss();
            hsaVar.k.run();
            return;
        }
        gsa gsaVar = (gsa) hsaVar.r.get(hsaVar.t);
        if (gsaVar != null) {
            wk wkVar = gsaVar.c;
            nva u = nva.u(this.a, hsaVar.t);
            wk m = u.e ? wk.m(u.m()) : null;
            if (m == null || wkVar.b <= m.b) {
                o11 o11Var = hsaVar.o;
                if (o11Var != null) {
                    o11Var.a(false);
                    hsaVar.o = null;
                }
                qjfVar.a(gsaVar, bfVar.h(i, true, true));
                return;
            }
            xk xkVar2 = hsaVar.t;
            if (xkVar2 == xk.a) {
                new dxa(context, aveVar, wkVar.a(), 14, null, null, 0L).show();
            } else if (xkVar2 == xkVar) {
                new dpe(context, aveVar, wkVar, null).show();
            }
        }
    }

    public /* synthetic */ zh(zi6 zi6Var, String str, String str2, String str3, int i) {
        this.b = zi6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public /* synthetic */ zh(e1b e1bVar, Bitmap bitmap, int i, rc8 rc8Var, j71 j71Var) {
        this.b = e1bVar;
        this.c = bitmap;
        this.a = i;
        this.d = rc8Var;
        this.e = j71Var;
    }

    public /* synthetic */ zh(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
