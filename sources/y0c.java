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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class y0c extends e implements kv7 {
    public String E;
    public zrb F;
    public boolean G;
    public SpannableStringBuilder H;
    public final boolean I;
    public final uxb J;
    public final txb K;
    public final TLRPC.TL_theme L;
    public EditTextBoldCursor a;
    public EditTextBoldCursor b;
    public t7 c;
    public fvb d;
    public fvb e;
    public u0c f;
    public nwb h;
    public fvb n;
    public de r;
    public tl5 s;
    public EditTextBoldCursor w;
    public LinearLayout x;
    public int y;

    public y0c(uxb uxbVar, txb txbVar, boolean z) {
        super(null);
        this.J = uxbVar;
        this.K = txbVar;
        this.L = txbVar != null ? txbVar.r : uxbVar.G;
        this.currentAccount = txbVar != null ? txbVar.t : uxbVar.F;
        this.I = z;
    }

    public final boolean a0(String str, boolean z) {
        String str2;
        zrb zrbVar = this.F;
        if (zrbVar != null) {
            bm.r(zrbVar);
            this.F = null;
            this.E = null;
            if (this.y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            }
        }
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                g0(vxb.j7, fi6.M0(2131745139, null));
                return false;
            }
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (i == 0 && charAt >= '0' && charAt <= '9') {
                    if (z) {
                        dk.r0(this, fi6.M0(2131743746, null), fi6.M0(2131745136, null), null);
                        return false;
                    }
                    g0(vxb.j7, fi6.M0(2131745136, null));
                    return false;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    if (z) {
                        dk.r0(this, fi6.M0(2131743746, null), fi6.M0(2131745139, null), null);
                        return false;
                    }
                    g0(vxb.j7, fi6.M0(2131745139, null));
                    return false;
                }
            }
        }
        if (str == null || str.length() < 5) {
            if (z) {
                dk.r0(this, fi6.M0(2131743746, null), fi6.M0(2131745137, null), null);
                return false;
            }
            g0(vxb.j7, fi6.M0(2131745137, null));
            return false;
        }
        if (str.length() > 64) {
            if (z) {
                dk.r0(this, fi6.M0(2131743746, null), fi6.M0(2131745138, null), null);
                return false;
            }
            g0(vxb.j7, fi6.M0(2131745138, null));
            return false;
        }
        if (!z) {
            TLRPC.TL_theme tL_theme = this.L;
            if (tL_theme == null || (str2 = tL_theme.slug) == null) {
                str2 = "";
            }
            if (str.equals(str2)) {
                g0(vxb.q6, fi6.a0("SetUrlAvailable", null, 2131745142, str));
                return true;
            }
            g0(vxb.z6, fi6.M0(2131745141, null));
            this.E = str;
            zrb zrbVar2 = new zrb(this, str, (byte) 6);
            this.F = zrbVar2;
            bm.g3(zrbVar2, 300L);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.dd));
        hashSet.add(Integer.valueOf(vxb.xb));
        hashSet.add(Integer.valueOf(vxb.wb));
        hashSet.add(Integer.valueOf(vxb.vb));
        hashSet.add(Integer.valueOf(vxb.ub));
        hashSet.add(Integer.valueOf(vxb.nb));
        hashSet.add(Integer.valueOf(vxb.mb));
        hashSet.add(Integer.valueOf(vxb.qb));
        hashSet.add(Integer.valueOf(vxb.pb));
        hashSet.add(Integer.valueOf(vxb.ob));
        hashSet.add(Integer.valueOf(vxb.lb));
        hashSet.add(Integer.valueOf(vxb.na));
        hashSet.add(Integer.valueOf(vxb.Oc));
        hashSet.add(Integer.valueOf(vxb.la));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.q6));
        hashSet.add(Integer.valueOf(vxb.z6));
        hashSet.add(Integer.valueOf(vxb.j7));
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.F6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
    }

    public final /* synthetic */ void b0(String str) {
        TL_account.createTheme createtheme = new TL_account.createTheme();
        createtheme.slug = str;
        createtheme.title = "";
        createtheme.document = new TLRPC.TL_inputDocumentEmpty();
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(createtheme, new q2b(this, str, (byte) 13), 2);
    }

    public final void c0(TLRPC.TL_theme tL_theme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            zf4.g(e, true);
        }
        vxb.H1(this.J, this.K, tL_theme, this.currentAccount, false);
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 1;
        this.actionBar.setAllowOverlayTitle(true);
        a aVar = this.actionBar;
        boolean z = this.I;
        if (z) {
            aVar.setTitle(fi6.M0(2131747963, null));
        } else {
            aVar.setTitle(fi6.M0(2131751177, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new lw8(this, (byte) 19));
        this.c = this.actionBar.x().d(1, fi6.M0(2131751313, null).toUpperCase());
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        xyb.h(vxb.U6, null, linearLayout);
        LinearLayout linearLayout2 = (LinearLayout) this.fragmentView;
        linearLayout2.setOrientation(1);
        this.fragmentView.setOnTouchListener(new y52((byte) 25));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.x = linearLayout3;
        linearLayout3.setOrientation(1);
        LinearLayout linearLayout4 = this.x;
        int i = vxb.X5;
        xyb.h(i, null, linearLayout4);
        linearLayout2.addView(this.x, x2f.o(-1, -2));
        tl5 tl5Var = new tl5(context, 23);
        this.s = tl5Var;
        tl5Var.setText(fi6.M0(2131748918, null));
        this.x.addView(this.s);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.b;
        int i2 = vxb.B6;
        xyb.D(editTextBoldCursor2, i2, null);
        EditTextBoldCursor editTextBoldCursor3 = this.b;
        int i3 = vxb.A6;
        xyb.X(editTextBoldCursor3, i3, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setGravity((fi6.a0 ? 5 : 3) | 16);
        this.b.setBackgroundDrawable(null);
        final byte b2 = 0;
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(128)});
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(fi6.M0(2131743732, null));
        xyb.v(this.b, i3, null);
        this.b.setCursorSize(bm.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.x.addView(this.b, x2f.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: w0c
            public final /* synthetic */ y0c b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i4, KeyEvent keyEvent) {
                t7 t7Var;
                byte b3 = b2;
                y0c y0cVar = this.b;
                switch (b3) {
                    case 0:
                        if (i4 == 6) {
                            bm.w1(y0cVar.b);
                            break;
                        }
                        break;
                    default:
                        if (i4 == 6 && (t7Var = y0cVar.c) != null) {
                            t7Var.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.x.addView(new odc(context, (byte) 1), new LinearLayout.LayoutParams(-1, 1));
        LinearLayout linearLayout5 = new LinearLayout(context);
        linearLayout5.setOrientation(0);
        this.x.addView(linearLayout5, x2f.k(23.0f, 0.0f, 23.0f, 0.0f, -1, 50));
        EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
        this.w = editTextBoldCursor4;
        editTextBoldCursor4.setText(getMessagesController().P2 + "/addtheme/");
        this.w.setTextSize(1, 18.0f);
        xyb.D(this.w, i2, null);
        xyb.X(this.w, i3, null);
        this.w.setMaxLines(1);
        this.w.setLines(1);
        this.w.setEnabled(false);
        this.w.setBackgroundDrawable(null);
        this.w.setPadding(0, 0, 0, 0);
        this.w.setSingleLine(true);
        this.w.setInputType(163840);
        this.w.setImeOptions(6);
        linearLayout5.addView(this.w, x2f.o(-2, 50));
        EditTextBoldCursor editTextBoldCursor5 = new EditTextBoldCursor(context);
        this.a = editTextBoldCursor5;
        editTextBoldCursor5.setTextSize(1, 18.0f);
        xyb.D(this.a, i2, null);
        xyb.X(this.a, i3, null);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setBackgroundDrawable(null);
        this.a.setPadding(0, 0, 0, 0);
        this.a.setSingleLine(true);
        this.a.setInputType(163872);
        this.a.setImeOptions(6);
        this.a.setHint(fi6.M0(2131745135, null));
        xyb.v(this.a, i3, null);
        this.a.setCursorSize(bm.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout5.addView(this.a, x2f.o(-1, 50));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: w0c
            public final /* synthetic */ y0c b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i4, KeyEvent keyEvent) {
                t7 t7Var;
                byte b3 = b;
                y0c y0cVar = this.b;
                switch (b3) {
                    case 0:
                        if (i4 == 6) {
                            bm.w1(y0cVar.b);
                            break;
                        }
                        break;
                    default:
                        if (i4 == 6 && (t7Var = y0cVar.c) != null) {
                            t7Var.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.a.addTextChangedListener(new nm6(this, (byte) 20));
        if (z) {
            this.a.setOnFocusChangeListener(new cu0(this, (byte) 19));
        }
        fvb fvbVar = new fvb(context);
        this.e = fvbVar;
        int i4 = vxb.V6;
        xyb.Z(fvbVar, context, R.drawable.greydivider_bottom, i4);
        this.e.setVisibility(8);
        this.e.setBottomPadding(0);
        linearLayout2.addView(this.e, x2f.o(-1, -2));
        fvb fvbVar2 = new fvb(context);
        this.d = fvbVar2;
        fvbVar2.getTextView().setMovementMethod(new xl((byte) 3));
        xyb.C(this.d.getTextView(), vxb.E6, null);
        fvb fvbVar3 = this.d;
        if (z) {
            fvbVar3.setText(bm.V2(fi6.M0(2131743741, null)));
        } else {
            SpannableStringBuilder V2 = bm.V2(fi6.M0(2131743700, null));
            this.H = V2;
            fvbVar3.setText(V2);
        }
        linearLayout2.addView(this.d, x2f.o(-1, -2));
        fvb fvbVar4 = this.d;
        if (z) {
            xyb.Z(fvbVar4, context, R.drawable.greydivider, i4);
            u0c u0cVar = new u0c(context, this.parentLayout, 1);
            this.f = u0cVar;
            linearLayout2.addView(u0cVar, x2f.o(-1, -2));
            nwb nwbVar = new nwb(context);
            this.h = nwbVar;
            tv9 K0 = vxb.K0(true);
            tyb M = xyb.M(i);
            tyb M2 = xyb.M(vxb.c6);
            nwbVar.setBackground(K0);
            xyb.j(nwbVar, K0, M, M2, null);
            this.h.b(fi6.M0(2131743357, null), false);
            linearLayout2.addView(this.h, x2f.o(-1, -2));
            this.h.setOnClickListener(new yrb(this, context, (byte) 4));
            fvb fvbVar5 = new fvb(context);
            this.n = fvbVar5;
            fvbVar5.setText(bm.V2(fi6.M0(2131743356, null)));
            xyb.Z(this.n, context, R.drawable.greydivider_bottom, i4);
            linearLayout2.addView(this.n, x2f.o(-1, -2));
        } else {
            xyb.Z(fvbVar4, context, R.drawable.greydivider_bottom, i4);
        }
        TLRPC.TL_theme tL_theme = this.L;
        if (tL_theme != null) {
            this.G = true;
            this.b.setText(tL_theme.title);
            EditTextBoldCursor editTextBoldCursor6 = this.b;
            editTextBoldCursor6.setSelection(editTextBoldCursor6.length());
            this.a.setText(tL_theme.slug);
            EditTextBoldCursor editTextBoldCursor7 = this.a;
            editTextBoldCursor7.setSelection(editTextBoldCursor7.length());
            this.G = false;
        }
        return this.fragmentView;
    }

    public final void d0(TLRPC.TL_error tL_error, TL_account.updateTheme updatetheme) {
        try {
            this.r.dismiss();
            this.r = null;
        } catch (Exception e) {
            zf4.g(e, true);
        }
        dk.c0(this.currentAccount, tL_error, this, updatetheme, new Object[0]);
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        de deVar;
        de deVar2;
        int i3 = ov7.N2;
        txb txbVar = this.K;
        uxb uxbVar = this.J;
        if (i == i3) {
            uxb uxbVar2 = (uxb) objArr[0];
            txb txbVar2 = (txb) objArr[1];
            if (uxbVar2 == uxbVar && txbVar2 == txbVar && (deVar2 = this.r) != null) {
                try {
                    deVar2.dismiss();
                    this.r = null;
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                vxb.q(uxbVar, true, false);
                finishFragment();
                return;
            }
            return;
        }
        if (i == ov7.O2) {
            uxb uxbVar3 = (uxb) objArr[0];
            txb txbVar3 = (txb) objArr[1];
            if (uxbVar3 == uxbVar && txbVar3 == txbVar && (deVar = this.r) != null) {
                try {
                    deVar.dismiss();
                    this.r = null;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
            }
        }
    }

    public final /* synthetic */ void e0(int i) {
        ConnectionsManager.getInstance(this.currentAccount).cancelRequest(i, true);
    }

    public final void f0() {
        if (!a0(this.a.getText().toString(), true) || getParentActivity() == null) {
            return;
        }
        if (this.b.length() == 0) {
            dk.r0(this, fi6.M0(2131743746, null), fi6.M0(2131743733, null), null);
            return;
        }
        boolean z = this.I;
        TLRPC.TL_theme tL_theme = this.L;
        if (z) {
            String str = tL_theme.title;
            de deVar = new de(3, null, getParentActivity());
            this.r = deVar;
            deVar.setOnCancelListener(new x0c());
            this.r.show();
            String obj = this.b.getText().toString();
            tL_theme.title = obj;
            uxb uxbVar = this.J;
            uxbVar.a = obj;
            uxbVar.G.slug = this.a.getText().toString();
            vxb.v1(uxbVar, true, true, true);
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
        this.r = new de(3, null, getParentActivity());
        TL_account.updateTheme updatetheme = new TL_account.updateTheme();
        TLRPC.TL_inputTheme tL_inputTheme = new TLRPC.TL_inputTheme();
        tL_inputTheme.id = tL_theme.id;
        tL_inputTheme.access_hash = tL_theme.access_hash;
        updatetheme.theme = tL_inputTheme;
        updatetheme.format = "android";
        updatetheme.slug = obj2;
        int i = updatetheme.flags;
        updatetheme.title = obj3;
        updatetheme.flags = i | 3;
        int sendRequest = ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatetheme, new q2b(this, updatetheme, (byte) 14), 2);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(sendRequest, this.classGuid);
        this.r.setOnCancelListener(new pu0(this, sendRequest, (byte) 9));
        this.r.show();
    }

    public final void g0(int i, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        fvb fvbVar = this.e;
        boolean z = this.I;
        if (isEmpty) {
            fvbVar.setVisibility(8);
            fvb fvbVar2 = this.d;
            if (z) {
                xyb.Z(fvbVar2, getParentActivity(), R.drawable.greydivider, vxb.V6);
                return;
            } else {
                xyb.Z(fvbVar2, getParentActivity(), R.drawable.greydivider_bottom, vxb.V6);
                return;
            }
        }
        fvbVar.setVisibility(0);
        this.e.setText(str);
        this.e.setTag(Integer.valueOf(i));
        this.e.setTextColorByKey(i);
        fvb fvbVar3 = this.d;
        if (z) {
            xyb.Z(fvbVar3, getParentActivity(), R.drawable.greydivider_top, vxb.V6);
        } else {
            fvbVar3.setBackgroundDrawable(null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.a, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.e6));
        arrayList.add(new zyb(this.a, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.f6));
        arrayList.add(new zyb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Pc));
        arrayList.add(new zyb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Qc));
        arrayList.add(new zyb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Fd));
        arrayList.add(new zyb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Lb));
        arrayList.add(new zyb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Hd));
        arrayList.add(new zyb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Nb));
        arrayList.add(new zyb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Jd));
        arrayList.add(new zyb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Ob));
        arrayList.add(new zyb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Ld));
        arrayList.add(new zyb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Qb));
        arrayList.add(new zyb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Yd));
        arrayList.add(new zyb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.dc));
        arrayList.add(new zyb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Zd));
        arrayList.add(new zyb(this.f, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.Yb));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ov7.N2);
        getNotificationCenter().b(this, ov7.O2);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ov7.N2);
        getNotificationCenter().n(this, ov7.O2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (!ij7.e1().getBoolean("view_animations", true) && this.I) {
            this.a.requestFocus();
            bm.H3(this.a);
        }
        bm.Y2(getParentActivity(), this.classGuid);
        bm.B2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            EditTextBoldCursor editTextBoldCursor = this.b;
            if (editTextBoldCursor != null) {
                xyb.l(editTextBoldCursor, 30, vxb.A6, null);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a;
            if (editTextBoldCursor2 != null) {
                xyb.l(editTextBoldCursor2, 30, vxb.A6, null);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || this.I) {
            return;
        }
        this.a.requestFocus();
        bm.H3(this.a);
    }
}
