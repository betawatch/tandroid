// default package

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class z29 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public lka K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public x29 b;
    public n96 c;
    public LinearLayout d;
    public fia[] e;
    public grb[] f;
    public osb h;
    public osb n;
    public era r;
    public s79[] s;
    public int w;
    public t29 x;
    public String y;

    public z29() {
        super(null);
        this.e = new fia[3];
        this.f = new grb[2];
        this.s = new s79[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new u29(this, (byte) 0);
        this.K = new lka(t29.i);
        this.J = true;
    }

    public final void Z(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        if (this.h == null || this.r == null || (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) == null || editTextBoldCursorArr[1] == null) {
            return;
        }
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(h5d.l(editTextBoldCursor.getText().toString())) || h5d.f(this.a[4].getText().toString()) == null);
        if (this.G != z2) {
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H = ofFloat;
                ofFloat.setDuration(200L);
                this.H.addUpdateListener(new mt7(this, (byte) 26));
            }
            if (z) {
                float[] fArr = this.F;
                fArr[0] = this.E;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.H.start();
            } else {
                this.E = z2 ? 1.0f : 0.0f;
                vub.X(this.h.getTextView(), z2 ? xtb.q6 : xtb.z6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.G = z2;
        }
    }

    public final void a0(int i, boolean z, ni7 ni7Var) {
        s79[] s79VarArr = this.s;
        grb[] grbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) j63.f).setDuration(250L);
                if (ni7Var != null) {
                    duration.addListener((Transition.TransitionListener) new i7(ni7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                grbVarArr[0].setVisibility(0);
                grbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                grbVarArr[0].setVisibility(8);
                grbVarArr[1].setVisibility(0);
                grbVarArr[1].setText(pf6.M0(2131743418, null) + "\n\n" + pf6.M0(2131743417, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                grbVarArr[0].setVisibility(8);
                grbVarArr[1].setVisibility(0);
                grbVarArr[1].setText(pf6.M0(2131743413, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            s79VarArr[0].a(this.w == 1, z);
            s79VarArr[1].a(this.w == 2, z);
            s79VarArr[2].a(this.w == 3, z);
            Z(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.J6));
        hashSet.add(Integer.valueOf(xtb.B6));
        hashSet.add(Integer.valueOf(xtb.b7));
        hashSet.add(Integer.valueOf(xtb.h7));
        hashSet.add(Integer.valueOf(xtb.g7));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.v8));
        hashSet.add(Integer.valueOf(xtb.s8));
    }

    public final void b0(Context context, String str) {
        u39 u39Var = new u39(context, pf6.M0(2131745163, null), str, pf6.M0(2131746218, null), true);
        u39Var.m1.setImageBitmap(dmb.e(ol.M(60.0f), ol.M(60.0f), ol.w2(null, R.raw.qr_dog)));
        showDialog(u39Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0() {
        String str;
        fia[] fiaVarArr = this.e;
        ClipData primaryClip = this.I.getPrimaryClip();
        t29 t29Var = null;
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            try {
                str = primaryClip.getItemAt(0).coerceToText(this.fragmentView.getContext()).toString();
            } catch (Exception unused) {
            }
            if (TextUtils.equals(str, this.y)) {
                this.x = null;
                this.y = str;
                if (str != null) {
                    try {
                        t29Var = t29.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (t29Var != null && t29Var.g()) {
                        this.x = t29Var;
                    }
                }
                t29 t29Var2 = this.x;
                osb osbVar = this.n;
                if (t29Var2 != null) {
                    if (osbVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        fiaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (osbVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    fiaVarArr[2].setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        str = null;
        if (TextUtils.equals(str, this.y)) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        grb[] grbVarArr = this.f;
        lka lkaVar = this.K;
        fia[] fiaVarArr = this.e;
        s79[] s79VarArr = this.s;
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(pf6.M0(2131746318, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        ro5 ro5Var = this.parentLayout;
        final byte b2 = 0;
        if (ro5Var != null && ((ActionBarLayout) ro5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 5));
        this.r = this.simpleActionBar.B(1, pf6.M0(2131745661, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new n96(context);
        x29 x29Var = new x29(context, this.c, this.resourceProvider, true);
        this.b = x29Var;
        x29Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        ol.v3(this.b, xtb.w0(null, xtb.s8, false));
        int i = -1;
        frameLayout.addView(this.b, tye.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: v29
            public final /* synthetic */ z29 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b2;
                z29 z29Var = this.b;
                switch (b3) {
                    case 0:
                        z29Var.a0(t29.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        t29 t29Var = z29Var.x;
                        if (t29Var != null) {
                            int i2 = t29Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = z29Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    z29Var.a0(i2, true, new ni7(z29Var, i2, (byte) 11));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = z29Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = z29Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = z29Var.x.d;
                                        } else if (i3 == 3) {
                                            str = z29Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = z29Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            z29Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                z29Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                z29Var.a[i3].setText(str);
                                            }
                                        }
                                    }
                                    i3++;
                                }
                            }
                        }
                        break;
                }
            }
        };
        int i2 = 0;
        while (i2 < 3) {
            int f = t29.f(i2);
            s79 s79Var = new s79(context, null);
            s79VarArr[i2] = s79Var;
            vub.R(s79Var, xtb.L0(true), vub.M(xtb.d6), vub.M(xtb.i6), null);
            s79VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                s79VarArr[i2].c(pf6.M0(2131743423, null), f == this.w, true);
            } else if (i2 == 1) {
                s79VarArr[i2].c(pf6.M0(2131743420, null), f == this.w, true);
            } else {
                s79VarArr[i2].c(pf6.M0(2131743414, null), f == this.w, false);
            }
            this.c.addView(s79VarArr[i2], tye.o(-1, 50));
            s79VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        fia fiaVar = new fia(context, (dn9) null);
        fiaVarArr[0] = fiaVar;
        this.c.addView(fiaVar, tye.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(ol.M(1.0f));
        this.d.setOutlineProvider(null);
        int i3 = -1;
        this.c.addView(this.d, tye.o(-1, -2));
        int i4 = 5;
        this.a = new EditTextBoldCursor[5];
        int i5 = 0;
        while (i5 < i4) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, tye.o(i3, 64));
            this.a[i5] = new EditTextBoldCursor(context);
            this.a[i5].setTag(Integer.valueOf(i5));
            this.a[i5].setTextSize(1, 16.0f);
            vub.A(this.a[i5], xtb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i5];
            int i6 = xtb.G6;
            vub.X(editTextBoldCursor, i6, null);
            this.a[i5].setBackground(null);
            vub.v(this.a[i5], i6, null);
            this.a[i5].setCursorSize(ol.M(20.0f));
            this.a[i5].setCursorWidth(1.5f);
            this.a[i5].setSingleLine(true);
            this.a[i5].setGravity((pf6.a0 ? 5 : 3) | 16);
            vub.z(this.a[i5], xtb.L6, null);
            this.a[i5].setTransformHintToHeader(true);
            vub.F(this.a[i5], xtb.k6, xtb.l6, xtb.p7, null);
            if (i5 == 0) {
                this.a[i5].setInputType(524305);
                this.a[i5].addTextChangedListener(new y29(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i5 == 1) {
                    editTextBoldCursorArr[i5].setInputType(2);
                    this.a[i5].addTextChangedListener(new y29(this, (byte) 1));
                } else if (i5 == 3) {
                    editTextBoldCursorArr[i5].setInputType(es7.M1);
                    this.a[i5].setTypeface(Typeface.DEFAULT);
                    this.a[i5].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i5].setInputType(524289);
                }
            }
            if (i5 == 4) {
                this.a[i5].addTextChangedListener(new y29(this, (byte) 2));
            }
            this.a[i5].setImeOptions(268435461);
            if (i5 == 0) {
                this.a[i5].setHintText(pf6.M0(2131743432, null));
                this.a[i5].setText(lkaVar.a.b);
            } else if (i5 == 1) {
                this.a[i5].setHintText(pf6.M0(2131743427, null));
                this.a[i5].setText(Integer.toString(lkaVar.a.c));
            } else if (i5 == 2) {
                this.a[i5].setHintText(pf6.M0(2131743415, null));
                this.a[i5].setText(lkaVar.a.d);
            } else if (i5 == 3) {
                this.a[i5].setHintText(pf6.M0(2131743428, null));
                this.a[i5].setText(lkaVar.a.e);
            } else if (i5 == 4) {
                this.a[i5].setHintText(pf6.M0(2131743425, null));
                this.a[i5].setText(lkaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i5];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i5].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i5], tye.d(-1, -1.0f, 51, 17.0f, i5 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i5].setOnEditorActionListener(new j(this, (byte) 19));
            i5++;
            i4 = 5;
            i3 = -1;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            grb grbVar = new grb(context);
            grbVarArr[i7] = grbVar;
            if (i7 == 0) {
                grbVar.setText(pf6.M0(2131743429, null));
            } else {
                grbVar.setText(pf6.M0(2131743418, null) + "\n\n" + pf6.M0(2131743417, null));
                grbVarArr[i7].setVisibility(8);
            }
            this.c.addView(grbVarArr[i7], tye.o(-1, -2));
        }
        osb osbVar = new osb(this.fragmentView.getContext());
        this.n = osbVar;
        eg0 L0 = xtb.L0(true);
        int i8 = xtb.d6;
        rub M = vub.M(i8);
        int i9 = xtb.i6;
        rub M2 = vub.M(i9);
        osbVar.setBackground(L0);
        vub.j(osbVar, L0, M, M2, null);
        this.n.b(pf6.M0(2131747148, null), false);
        TextView textView = this.n.getTextView();
        int i10 = xtb.q6;
        vub.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: v29
            public final /* synthetic */ z29 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b;
                z29 z29Var = this.b;
                switch (b3) {
                    case 0:
                        z29Var.a0(t29.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        t29 t29Var = z29Var.x;
                        if (t29Var != null) {
                            int i22 = t29Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = z29Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    z29Var.a0(i22, true, new ni7(z29Var, i22, (byte) 11));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = z29Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = z29Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = z29Var.x.d;
                                        } else if (i32 == 3) {
                                            str = z29Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = z29Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            z29Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                z29Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                z29Var.a[i32].setText(str);
                                            }
                                        }
                                    }
                                    i32++;
                                }
                            }
                        }
                        break;
                }
            }
        });
        this.c.addView(this.n, 0, tye.o(-1, -2));
        this.n.setVisibility(8);
        fia fiaVar2 = new fia(this.fragmentView.getContext(), (dn9) null);
        fiaVarArr[2] = fiaVar2;
        this.c.addView(fiaVar2, 1, tye.o(-1, -2));
        fiaVarArr[2].setVisibility(8);
        osb osbVar2 = new osb(context);
        this.h = osbVar2;
        eg0 L02 = xtb.L0(true);
        rub M3 = vub.M(i8);
        rub M4 = vub.M(i9);
        osbVar2.setBackground(L02);
        vub.j(osbVar2, L02, M3, M4, null);
        this.h.b(pf6.M0(2131745174, null), false);
        vub.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, tye.o(-1, -2));
        this.h.setOnClickListener(new w29(this, context, b2));
        fia fiaVar3 = new fia(context, (dn9) null);
        fiaVarArr[1] = fiaVar3;
        this.c.addView(fiaVar3, tye.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        Z(false);
        this.w = 0;
        a0(lkaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        c0();
        return this.fragmentView;
    }

    public final void d0() {
        int w0;
        try {
            int i = 0;
            if (this.b != null && (w0 = xtb.w0(null, xtb.s8, false)) != this.N) {
                this.N = w0;
                ol.v3(this.b, w0);
            }
            if (this.a == null) {
                return;
            }
            xtb.u0(xtb.H6);
            xtb.u0(xtb.G6);
            xtb.u0(xtb.L6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    vub.l(editTextBoldCursor, 34, xtb.H6, null);
                    vub.v(this.a[i], xtb.G6, null);
                    vub.z(this.a[i], xtb.L6, null);
                }
                i++;
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final y3a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xub(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.s8));
        arrayList.add(new xub(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.d6));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new xub(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.H6));
                arrayList.add(new xub(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.L6));
                i2++;
            }
        } else {
            arrayList.add(new xub((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.G6));
            arrayList.add(new xub((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.H6));
        }
        arrayList.add(new xub((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.d6));
        int i3 = 0;
        while (true) {
            fia[] fiaVarArr = this.e;
            if (i3 >= fiaVarArr.length) {
                break;
            }
            fia fiaVar = fiaVarArr[i3];
            i3++;
        }
        for (int i4 = 0; i4 < this.f.length; i4++) {
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.I.removePrimaryClipChangedListener(this.M);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ol.W2(getParentActivity(), this.classGuid);
        this.I.addPrimaryClipChangedListener(this.M);
        c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.H) == null || !valueAnimator.isRunning())) {
                vub.X(this.h.getTextView(), this.G ? xtb.q6 : xtb.z6, null);
            }
            d0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.J) {
            this.a[0].requestFocus();
            ol.F3(this.a[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
