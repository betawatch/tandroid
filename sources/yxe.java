// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yxe extends e implements fq7 {
    public String H;
    public qwe I;
    public boolean J;
    public SpannableStringBuilder K;
    public final boolean L;
    public final dve M;
    public final cve N;
    public final i1d O;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public t7 c;
    public mse d;
    public mse e;
    public txe f;
    public tte h;
    public mse n;
    public bf r;
    public bh5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public yxe(dve dveVar, cve cveVar, boolean z) {
        super(null);
        this.M = dveVar;
        this.N = cveVar;
        this.O = cveVar != null ? cveVar.r : dveVar.J;
        this.currentAccount = cveVar != null ? cveVar.t : dveVar.I;
        this.L = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.dd));
        hashSet.add(Integer.valueOf(eve.xb));
        hashSet.add(Integer.valueOf(eve.wb));
        hashSet.add(Integer.valueOf(eve.vb));
        hashSet.add(Integer.valueOf(eve.ub));
        hashSet.add(Integer.valueOf(eve.nb));
        hashSet.add(Integer.valueOf(eve.mb));
        hashSet.add(Integer.valueOf(eve.qb));
        hashSet.add(Integer.valueOf(eve.pb));
        hashSet.add(Integer.valueOf(eve.ob));
        hashSet.add(Integer.valueOf(eve.lb));
        hashSet.add(Integer.valueOf(eve.na));
        hashSet.add(Integer.valueOf(eve.Oc));
        hashSet.add(Integer.valueOf(eve.la));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.q6));
        hashSet.add(Integer.valueOf(eve.z6));
        hashSet.add(Integer.valueOf(eve.j7));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 1;
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.L;
        if (z) {
            aVar.setTitle(md6.M0(2131747853, null));
        } else {
            aVar.setTitle(md6.M0(2131751141, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new yk8(this, (byte) 29));
        this.c = this.actionBar.y().d(1, md6.M0(2131751277, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        fwe.h(eve.U6, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new a42((byte) 25));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i = eve.X5;
        fwe.h(i, null, linearLayout4);
        linearLayout2.addView(this.x, f2i.o(-1, -2));
        bh5 bh5Var = new bh5(context, 23);
        this.s = bh5Var;
        bh5Var.setText(md6.M0(2131748839, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i2 = eve.B6;
        fwe.D(editTextBoldCursor2, i2, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i3 = eve.A6;
        fwe.X(editTextBoldCursor3, i3, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setGravity((md6.a0 ? 5 : 3) | 16);
        this.b.setBackgroundDrawable(null);
        final byte b2 = 0;
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(128)});
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(md6.M0(2131743527, null));
        fwe.v(this.b, i3, null);
        this.b.setCursorSize(pm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, f2i.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: vxe
            public final /* synthetic */ yxe b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i4, KeyEvent keyEvent) {
                t7 t7Var;
                byte b3 = b2;
                yxe yxeVar = this.b;
                switch (b3) {
                    case 0:
                        if (i4 == 6) {
                            pm.x1(yxeVar.b);
                            break;
                        }
                        break;
                    default:
                        if (i4 == 6 && (t7Var = yxeVar.c) != null) {
                            t7Var.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.x.addView(new xxe(context, (byte) 0), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, f2i.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor4;
        editTextBoldCursor4.setText(getMessagesController().S2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        fwe.D(this.w, i2, null);
        fwe.X(this.w, i3, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, f2i.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor5;
        editTextBoldCursor5.setTextSize(1, 18.0f);
        fwe.D(this.a, i2, null);
        fwe.X(this.a, i3, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(md6.M0(2131745024, null));
        fwe.v(this.a, i3, null);
        this.a.setCursorSize(pm.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, f2i.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: vxe
            public final /* synthetic */ yxe b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i4, KeyEvent keyEvent) {
                t7 t7Var;
                byte b3 = b;
                yxe yxeVar = this.b;
                switch (b3) {
                    case 0:
                        if (i4 == 6) {
                            pm.x1(yxeVar.b);
                            break;
                        }
                        break;
                    default:
                        if (i4 == 6 && (t7Var = yxeVar.c) != null) {
                            t7Var.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.a.addTextChangedListener(new qcb(this, (byte) 2));
        if (z) {
            this.a.setOnFocusChangeListener(new xt0(this, (byte) 19));
        }
        mse mseVar = new mse(context);
        this.e = mseVar;
        int i4 = eve.V6;
        fwe.Z(mseVar, context, R.drawable.greydivider_bottom, i4);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, f2i.o(-1, -2));
        mse mseVar2 = new mse(context);
        this.d = mseVar2;
        mseVar2.getTextView().setMovementMethod(new lm((byte) 3));
        fwe.C(this.d.getTextView(), eve.E6, null);
        mse mseVar3 = this.d;
        if (z) {
            mseVar3.setText(pm.X2(md6.M0(2131743536, null)));
        } else {
            SpannableStringBuilder X2 = pm.X2(md6.M0(2131743495, null));
            this.K = X2;
            mseVar3.setText(X2);
        }
        linearLayout2.addView(this.d, f2i.o(-1, -2));
        mse mseVar4 = this.d;
        if (z) {
            fwe.Z(mseVar4, context, R.drawable.greydivider, i4);
            txe txeVar = new txe(context, this.parentLayout, 1);
            this.f = txeVar;
            linearLayout2.addView(txeVar, f2i.o(-1, -2));
            tte tteVar = new tte(context);
            this.h = tteVar;
            km9 L0 = eve.L0(true);
            bwe M = fwe.M(i);
            bwe M2 = fwe.M(eve.c6);
            tteVar.setBackground(L0);
            fwe.j(tteVar, L0, M, M2, null);
            this.h.b(md6.M0(2131743150, null), false);
            linearLayout2.addView(this.h, f2i.o(-1, -2));
            this.h.setOnClickListener(new ppe(this, context, (byte) 3));
            mse mseVar5 = new mse(context);
            this.n = mseVar5;
            mseVar5.setText(pm.X2(md6.M0(2131743149, null)));
            fwe.Z(this.n, context, R.drawable.greydivider_bottom, i4);
            linearLayout2.addView(this.n, f2i.o(-1, -2));
        } else {
            fwe.Z(mseVar4, context, R.drawable.greydivider_bottom, i4);
        }
        i1d i1dVar = this.O;
        if (i1dVar != null) {
            this.J = true;
            this.b.setText(i1dVar.title);
            EditTextBoldCursor editTextBoldCursor6 = this.b;
            editTextBoldCursor6.setSelection(editTextBoldCursor6.length());
            this.a.setText(i1dVar.slug);
            EditTextBoldCursor editTextBoldCursor7 = this.a;
            editTextBoldCursor7.setSelection(editTextBoldCursor7.length());
            this.J = false;
        }
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bf bfVar;
        bf bfVar2;
        int i3 = jq7.N2;
        cve cveVar = this.N;
        dve dveVar = this.M;
        if (i == i3) {
            dve dveVar2 = (dve) objArr[0];
            cve cveVar2 = (cve) objArr[1];
            if (dveVar2 == dveVar && cveVar2 == cveVar && (bfVar2 = this.r) != null) {
                try {
                    bfVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                eve.q(dveVar, true, false);
                finishFragment();
                return;
            }
            return;
        }
        if (i == jq7.O2) {
            dve dveVar3 = (dve) objArr[0];
            cve cveVar3 = (cve) objArr[1];
            if (dveVar3 == dveVar && cveVar3 == cveVar && (bfVar = this.r) != null) {
                try {
                    bfVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                }
            }
        }
    }

    public final boolean e0(String str, boolean z) {
        String str2;
        qwe qweVar = this.I;
        if (qweVar != null) {
            pm.r(qweVar);
            this.I = null;
            this.H = null;
            if (this.y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            }
        }
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                l0(eve.j7, md6.M0(2131745028, null));
                return false;
            }
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (i == 0 && charAt >= '0' && charAt <= '9') {
                    if (z) {
                        sk.r0(this, md6.M0(2131743541, null), md6.M0(2131745025, null), null);
                        return false;
                    }
                    l0(eve.j7, md6.M0(2131745025, null));
                    return false;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    if (z) {
                        sk.r0(this, md6.M0(2131743541, null), md6.M0(2131745028, null), null);
                        return false;
                    }
                    l0(eve.j7, md6.M0(2131745028, null));
                    return false;
                }
            }
        }
        if (str == null || str.length() < 5) {
            if (z) {
                sk.r0(this, md6.M0(2131743541, null), md6.M0(2131745026, null), null);
                return false;
            }
            l0(eve.j7, md6.M0(2131745026, null));
            return false;
        }
        if (str.length() > 64) {
            if (z) {
                sk.r0(this, md6.M0(2131743541, null), md6.M0(2131745027, null), null);
                return false;
            }
            l0(eve.j7, md6.M0(2131745027, null));
            return false;
        }
        if (!z) {
            i1d i1dVar = this.O;
            if (i1dVar == null || (str2 = i1dVar.slug) == null) {
                str2 = "";
            }
            if (str.equals(str2)) {
                l0(eve.q6, md6.a0("SetUrlAvailable", null, 2131745031, str));
                return true;
            }
            l0(eve.z6, md6.M0(2131745030, null));
            this.H = str;
            qwe qweVar2 = new qwe((Object) this, (Object) str, (byte) 2);
            this.I = qweVar2;
            pm.i3(qweVar2, 300L);
        }
        return true;
    }

    public final void g0(String str) {
        dwd dwdVar = new dwd();
        dwdVar.slug = str;
        dwdVar.title = "";
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(dwdVar, new fja(this, str, (byte) 18), 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.e6));
        arrayList.add(new hwe(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.f6));
        arrayList.add(new hwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Pc));
        arrayList.add(new hwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Qc));
        arrayList.add(new hwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Fd));
        arrayList.add(new hwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Lb));
        arrayList.add(new hwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Hd));
        arrayList.add(new hwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Nb));
        arrayList.add(new hwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Jd));
        arrayList.add(new hwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Ob));
        arrayList.add(new hwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Ld));
        arrayList.add(new hwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Qb));
        arrayList.add(new hwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Yd));
        arrayList.add(new hwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.dc));
        arrayList.add(new hwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Zd));
        arrayList.add(new hwe(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.Yb));
        return arrayList;
    }

    public final void h0(i1d i1dVar) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            xc4.g(e, true);
        }
        eve.I1(this.M, this.N, i1dVar, this.currentAccount, false);
        finishFragment();
    }

    public final void i0(bvb bvbVar, ozd ozdVar) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            xc4.g(e, true);
        }
        sk.c0(this.currentAccount, bvbVar, this, ozdVar, new Object[0]);
    }

    public final /* synthetic */ void j0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void k0() {
        if (!e0(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            sk.r0(this, md6.M0(2131743541, null), md6.M0(2131743528, null), null);
            return;
        }
        boolean z = this.L;
        i1d i1dVar = this.O;
        if (z) {
            String str = i1dVar.title;
            bf bfVar = new bf(3, null, getParentActivity());
            this.r = bfVar;
            bfVar.setOnCancelListener(new wxe());
            this.r.show();
            String obj = this.b.getText().toString();
            i1dVar.title = obj;
            dve dveVar = this.M;
            dveVar.a = obj;
            dveVar.J.slug = this.a.getText().toString();
            eve.w1(dveVar, true, true, true);
            return;
        }
        String str2 = i1dVar.slug;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = i1dVar.title;
        String str4 = str3 != null ? str3 : "";
        String obj2 = this.a.getText().toString();
        String obj3 = this.b.getText().toString();
        if (str2.equals(obj2) && str4.equals(obj3)) {
            finishFragment();
            return;
        }
        this.r = new bf(3, null, getParentActivity());
        ozd ozdVar = new ozd();
        d6c d6cVar = new d6c();
        d6cVar.id = i1dVar.id;
        d6cVar.access_hash = i1dVar.access_hash;
        ozdVar.theme = d6cVar;
        ozdVar.format = "android";
        ozdVar.slug = obj2;
        ozdVar.title = obj3;
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(ozdVar, new fja(this, ozdVar, (byte) 19), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new ju0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void l0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        mse mseVar = this.e;
        boolean z = this.L;
        if (isEmpty) {
            mseVar.setVisibility(8);
            mse mseVar2 = this.d;
            if (z) {
                fwe.Z(mseVar2, getParentActivity(), R.drawable.greydivider, eve.V6);
                return;
            } else {
                fwe.Z(mseVar2, getParentActivity(), R.drawable.greydivider_bottom, eve.V6);
                return;
            }
        }
        mseVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        mse mseVar3 = this.d;
        if (z) {
            fwe.Z(mseVar3, getParentActivity(), R.drawable.greydivider_top, eve.V6);
        } else {
            mseVar3.setBackgroundDrawable(null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, jq7.N2);
        getNotificationCenter().b(this, jq7.O2);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, jq7.N2);
        getNotificationCenter().n(this, jq7.O2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (!rd7.g1().getBoolean("view_animations", true) && this.L) {
            this.a.requestFocus();
            pm.J3(this.a);
        }
        pm.a3(getParentActivity(), this.classGuid);
        pm.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                fwe.l(editTextBoldCursor, 30, eve.A6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                fwe.l(editTextBoldCursor2, 30, eve.A6, null);
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.L) {
            return;
        }
        this.a.requestFocus();
        pm.J3(this.a);
    }
}
