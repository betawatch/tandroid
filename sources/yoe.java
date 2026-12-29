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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yoe extends e implements ax7 {
    public String H;
    public lne I;
    public boolean J;
    public SpannableStringBuilder K;
    public final boolean L;
    public final xle M;
    public final wle N;
    public final TLRPC.TL_theme O;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public r7 c;
    public fje d;
    public fje e;
    public toe f;
    public nke h;
    public fje n;
    public ze r;
    public bm5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public yoe(xle xleVar, wle wleVar, boolean z) {
        super(null);
        this.M = xleVar;
        this.N = wleVar;
        this.O = wleVar != null ? wleVar.r : xleVar.J;
        this.currentAccount = wleVar != null ? wleVar.t : xleVar.I;
        this.L = z;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.dd));
        hashSet.add(Integer.valueOf(yle.xb));
        hashSet.add(Integer.valueOf(yle.wb));
        hashSet.add(Integer.valueOf(yle.vb));
        hashSet.add(Integer.valueOf(yle.ub));
        hashSet.add(Integer.valueOf(yle.nb));
        hashSet.add(Integer.valueOf(yle.mb));
        hashSet.add(Integer.valueOf(yle.qb));
        hashSet.add(Integer.valueOf(yle.pb));
        hashSet.add(Integer.valueOf(yle.ob));
        hashSet.add(Integer.valueOf(yle.lb));
        hashSet.add(Integer.valueOf(yle.na));
        hashSet.add(Integer.valueOf(yle.Oc));
        hashSet.add(Integer.valueOf(yle.la));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.q6));
        hashSet.add(Integer.valueOf(yle.z6));
        hashSet.add(Integer.valueOf(yle.j7));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 1;
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.L;
        if (z) {
            aVar.setTitle(fj6.M0(2131747853, null));
        } else {
            aVar.setTitle(fj6.M0(2131751141, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 24));
        this.c = this.actionBar.y().d(1, fj6.M0(2131751277, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        ane.h(yle.U6, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new r52((byte) 25));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i = yle.X5;
        ane.h(i, null, linearLayout4);
        linearLayout2.addView(this.x, euh.o(-1, -2));
        bm5 bm5Var = new bm5(context, 23);
        this.s = bm5Var;
        bm5Var.setText(fj6.M0(2131748839, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i2 = yle.B6;
        ane.D(editTextBoldCursor2, i2, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i3 = yle.A6;
        ane.X(editTextBoldCursor3, i3, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setGravity((fj6.a0 ? 5 : 3) | 16);
        this.b.setBackgroundDrawable(null);
        final byte b2 = 0;
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(128)});
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(fj6.M0(2131743591, null));
        ane.v(this.b, i3, null);
        this.b.setCursorSize(nm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, euh.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: voe
            public final /* synthetic */ yoe b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i4, KeyEvent keyEvent) {
                r7 r7Var;
                byte b3 = b2;
                yoe yoeVar = this.b;
                switch (b3) {
                    case 0:
                        if (i4 == 6) {
                            nm.x1(yoeVar.b);
                            break;
                        }
                        break;
                    default:
                        if (i4 == 6 && (r7Var = yoeVar.c) != null) {
                            r7Var.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.x.addView(new xoe(context, (byte) 0), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, euh.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor4;
        editTextBoldCursor4.setText(getMessagesController().S2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        ane.D(this.w, i2, null);
        ane.X(this.w, i3, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, euh.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor5;
        editTextBoldCursor5.setTextSize(1, 18.0f);
        ane.D(this.a, i2, null);
        ane.X(this.a, i3, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(fj6.M0(2131745024, null));
        ane.v(this.a, i3, null);
        this.a.setCursorSize(nm.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, euh.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: voe
            public final /* synthetic */ yoe b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i4, KeyEvent keyEvent) {
                r7 r7Var;
                byte b3 = b;
                yoe yoeVar = this.b;
                switch (b3) {
                    case 0:
                        if (i4 == 6) {
                            nm.x1(yoeVar.b);
                            break;
                        }
                        break;
                    default:
                        if (i4 == 6 && (r7Var = yoeVar.c) != null) {
                            r7Var.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.a.addTextChangedListener(new i25(this, (byte) 27));
        if (z) {
            this.a.setOnFocusChangeListener(new lu0(this, (byte) 19));
        }
        fje fjeVar = new fje(context);
        this.e = fjeVar;
        int i4 = yle.V6;
        ane.Z(fjeVar, context, R.drawable.greydivider_bottom, i4);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, euh.o(-1, -2));
        fje fjeVar2 = new fje(context);
        this.d = fjeVar2;
        fjeVar2.getTextView().setMovementMethod(new jm((byte) 3));
        ane.C(this.d.getTextView(), yle.E6, null);
        fje fjeVar3 = this.d;
        if (z) {
            fjeVar3.setText(nm.X2(fj6.M0(2131743600, null)));
        } else {
            SpannableStringBuilder X2 = nm.X2(fj6.M0(2131743559, null));
            this.K = X2;
            fjeVar3.setText(X2);
        }
        linearLayout2.addView(this.d, euh.o(-1, -2));
        fje fjeVar4 = this.d;
        if (z) {
            ane.Z(fjeVar4, context, R.drawable.greydivider, i4);
            toe toeVar = new toe(context, this.parentLayout, 1);
            this.f = toeVar;
            linearLayout2.addView(toeVar, euh.o(-1, -2));
            nke nkeVar = new nke(context);
            this.h = nkeVar;
            qw9 L0 = yle.L0(true);
            wme M = ane.M(i);
            wme M2 = ane.M(yle.c6);
            nkeVar.setBackground(L0);
            ane.j(nkeVar, L0, M, M2, null);
            this.h.b(fj6.M0(2131743214, null), false);
            linearLayout2.addView(this.h, euh.o(-1, -2));
            this.h.setOnClickListener(new hge(this, context, (byte) 4));
            fje fjeVar5 = new fje(context);
            this.n = fjeVar5;
            fjeVar5.setText(nm.X2(fj6.M0(2131743213, null)));
            ane.Z(this.n, context, R.drawable.greydivider_bottom, i4);
            linearLayout2.addView(this.n, euh.o(-1, -2));
        } else {
            ane.Z(fjeVar4, context, R.drawable.greydivider_bottom, i4);
        }
        TLRPC.TL_theme tL_theme = this.O;
        if (tL_theme != null) {
            this.J = true;
            this.b.setText(tL_theme.title);
            EditTextBoldCursor editTextBoldCursor6 = this.b;
            editTextBoldCursor6.setSelection(editTextBoldCursor6.length());
            this.a.setText(tL_theme.slug);
            EditTextBoldCursor editTextBoldCursor7 = this.a;
            editTextBoldCursor7.setSelection(editTextBoldCursor7.length());
            this.J = false;
        }
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ze zeVar;
        ze zeVar2;
        int i3 = ex7.N2;
        wle wleVar = this.N;
        xle xleVar = this.M;
        if (i == i3) {
            xle xleVar2 = (xle) objArr[0];
            wle wleVar2 = (wle) objArr[1];
            if (xleVar2 == xleVar && wleVar2 == wleVar && (zeVar2 = this.r) != null) {
                try {
                    zeVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                yle.q(xleVar, true, false);
                finishFragment();
                return;
            }
            return;
        }
        if (i == ex7.O2) {
            xle xleVar3 = (xle) objArr[0];
            wle wleVar3 = (wle) objArr[1];
            if (xleVar3 == xleVar && wleVar3 == wleVar && (zeVar = this.r) != null) {
                try {
                    zeVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.e6));
        arrayList.add(new cne(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f6));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Pc));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Qc));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Fd));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Lb));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Hd));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Nb));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Jd));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Ob));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Ld));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Qb));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Yd));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.dc));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Zd));
        arrayList.add(new cne(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.Yb));
        return arrayList;
    }

    public final boolean h0(String str, boolean z) {
        String str2;
        lne lneVar = this.I;
        if (lneVar != null) {
            nm.r(lneVar);
            this.I = null;
            this.H = null;
            if (this.y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            }
        }
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                n0(yle.j7, fj6.M0(2131745028, null));
                return false;
            }
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (i == 0 && charAt >= '0' && charAt <= '9') {
                    if (z) {
                        qk.r0(this, fj6.M0(2131743605, null), fj6.M0(2131745025, null), null);
                        return false;
                    }
                    n0(yle.j7, fj6.M0(2131745025, null));
                    return false;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    if (z) {
                        qk.r0(this, fj6.M0(2131743605, null), fj6.M0(2131745028, null), null);
                        return false;
                    }
                    n0(yle.j7, fj6.M0(2131745028, null));
                    return false;
                }
            }
        }
        if (str == null || str.length() < 5) {
            if (z) {
                qk.r0(this, fj6.M0(2131743605, null), fj6.M0(2131745026, null), null);
                return false;
            }
            n0(yle.j7, fj6.M0(2131745026, null));
            return false;
        }
        if (str.length() > 64) {
            if (z) {
                qk.r0(this, fj6.M0(2131743605, null), fj6.M0(2131745027, null), null);
                return false;
            }
            n0(yle.j7, fj6.M0(2131745027, null));
            return false;
        }
        if (!z) {
            TLRPC.TL_theme tL_theme = this.O;
            if (tL_theme == null || (str2 = tL_theme.slug) == null) {
                str2 = "";
            }
            if (str.equals(str2)) {
                n0(yle.q6, fj6.a0("SetUrlAvailable", null, 2131745031, str));
                return true;
            }
            n0(yle.z6, fj6.M0(2131745030, null));
            this.H = str;
            lne lneVar2 = new lne((Object) this, (Object) str, (byte) 2);
            this.I = lneVar2;
            nm.i3(lneVar2, 300L);
        }
        return true;
    }

    public final void i0(String str) {
        wmd wmdVar = new wmd();
        wmdVar.slug = str;
        wmdVar.title = "";
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(wmdVar, new sua(this, str, (byte) 18), 2);
    }

    public final void j0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            ug4.g(e, true);
        }
        yle.I1(this.M, this.N, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    public final void k0(TLRPC.TL_error tL_error, hqd hqdVar) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            ug4.g(e, true);
        }
        qk.c0(this.currentAccount, tL_error, this, hqdVar, new Object[0]);
    }

    public final /* synthetic */ void l0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void m0() {
        if (!h0(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            qk.r0(this, fj6.M0(2131743605, null), fj6.M0(2131743592, null), null);
            return;
        }
        boolean z = this.L;
        TLRPC.TL_theme tL_theme = this.O;
        if (z) {
            String str = tL_theme.title;
            ze zeVar = new ze(3, null, getParentActivity());
            this.r = zeVar;
            zeVar.setOnCancelListener(new woe());
            this.r.show();
            String obj = this.b.getText().toString();
            tL_theme.title = obj;
            xle xleVar = this.M;
            xleVar.a = obj;
            xleVar.J.slug = this.a.getText().toString();
            yle.w1(xleVar, true, true, true);
            return;
        }
        String str2 = tL_theme.slug;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = tL_theme.title;
        String str4 = str3 != null ? str3 : "";
        String obj2 = this.a.getText().toString();
        String obj3 = this.b.getText().toString();
        if (str2.equals(obj2) && str4.equals(obj3)) {
            finishFragment();
            return;
        }
        this.r = new ze(3, null, getParentActivity());
        hqd hqdVar = new hqd();
        pbc pbcVar = new pbc();
        pbcVar.id = tL_theme.id;
        pbcVar.access_hash = tL_theme.access_hash;
        hqdVar.theme = pbcVar;
        hqdVar.format = "android";
        hqdVar.slug = obj2;
        hqdVar.title = obj3;
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(hqdVar, new sua(this, hqdVar, (byte) 19), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new xu0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void n0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        fje fjeVar = this.e;
        boolean z = this.L;
        if (isEmpty) {
            fjeVar.setVisibility(8);
            fje fjeVar2 = this.d;
            if (z) {
                ane.Z(fjeVar2, getParentActivity(), R.drawable.greydivider, yle.V6);
                return;
            } else {
                ane.Z(fjeVar2, getParentActivity(), R.drawable.greydivider_bottom, yle.V6);
                return;
            }
        }
        fjeVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        fje fjeVar3 = this.d;
        if (z) {
            ane.Z(fjeVar3, getParentActivity(), R.drawable.greydivider_top, yle.V6);
        } else {
            fjeVar3.setBackgroundDrawable(null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ex7.N2);
        getNotificationCenter().b(this, ex7.O2);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ex7.N2);
        getNotificationCenter().n(this, ex7.O2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (!mk7.g1().getBoolean("view_animations", true) && this.L) {
            this.a.requestFocus();
            nm.J3(this.a);
        }
        nm.a3(getParentActivity(), this.classGuid);
        nm.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                ane.l(editTextBoldCursor, 30, yle.A6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                ane.l(editTextBoldCursor2, 30, yle.A6, null);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.L) {
            return;
        }
        this.a.requestFocus();
        nm.J3(this.a);
    }
}
