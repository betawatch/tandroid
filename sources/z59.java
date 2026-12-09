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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class z59 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public ana K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public x59 b;
    public jb6 c;
    public LinearLayout d;
    public ska[] e;
    public wtb[] f;
    public evb h;
    public evb n;
    public aua r;
    public pa9[] s;
    public int w;
    public u59 x;
    public String y;

    public z59() {
        super(null);
        this.e = new ska[3];
        this.f = new wtb[2];
        this.s = new pa9[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new v59(this, (byte) 0);
        this.K = new ana(u59.i);
        this.J = true;
    }

    public final void Z(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        if (this.h == null || this.r == null || (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) == null || editTextBoldCursorArr[1] == null) {
            return;
        }
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(x7d.l(editTextBoldCursor.getText().toString())) || x7d.f(this.a[4].getText().toString()) == null);
        if (this.G != z2) {
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H = ofFloat;
                ofFloat.setDuration(200L);
                this.H.addUpdateListener(new f09(this, (byte) 4));
            }
            if (z) {
                float[] fArr = this.F;
                fArr[0] = this.E;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.H.start();
            } else {
                this.E = z2 ? 1.0f : 0.0f;
                lxb.X(this.h.getTextView(), z2 ? nwb.q6 : nwb.z6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.G = z2;
        }
    }

    public final void a0(int i, boolean z, xh7 xh7Var) {
        pa9[] pa9VarArr = this.s;
        wtb[] wtbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) t63.f).setDuration(250L);
                if (xh7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(xh7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                wtbVarArr[0].setVisibility(0);
                wtbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                wtbVarArr[0].setVisibility(8);
                wtbVarArr[1].setVisibility(0);
                wtbVarArr[1].setText(kh6.M0(2131743365, null) + "\n\n" + kh6.M0(2131743364, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                wtbVarArr[0].setVisibility(8);
                wtbVarArr[1].setVisibility(0);
                wtbVarArr[1].setText(kh6.M0(2131743360, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            pa9VarArr[0].a(this.w == 1, z);
            pa9VarArr[1].a(this.w == 2, z);
            pa9VarArr[2].a(this.w == 3, z);
            Z(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.J6));
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.h7));
        hashSet.add(Integer.valueOf(nwb.g7));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    public final void b0(Context context, String str) {
        u69 u69Var = new u69(context, kh6.M0(2131745112, null), str, kh6.M0(2131746170, null), true);
        u69Var.m1.setImageBitmap(uob.e(bm.M(60.0f), bm.M(60.0f), bm.y2(null, R.raw.qr_dog)));
        showDialog(u69Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0() {
        String str;
        ska[] skaVarArr = this.e;
        ClipData primaryClip = this.I.getPrimaryClip();
        u59 u59Var = null;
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
                        u59Var = u59.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (u59Var != null && u59Var.g()) {
                        this.x = u59Var;
                    }
                }
                u59 u59Var2 = this.x;
                evb evbVar = this.n;
                if (u59Var2 != null) {
                    if (evbVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        skaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (evbVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    skaVarArr[2].setVisibility(8);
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
        wtb[] wtbVarArr = this.f;
        ana anaVar = this.K;
        ska[] skaVarArr = this.e;
        pa9[] pa9VarArr = this.s;
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(kh6.M0(2131746270, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        jq5 jq5Var = this.parentLayout;
        final byte b2 = 0;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new vv8(this, (byte) 5));
        this.r = this.simpleActionBar.C(1, kh6.M0(2131745610, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new jb6(context);
        x59 x59Var = new x59(context, this.c, this.resourceProvider, true);
        this.b = x59Var;
        x59Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        bm.x3(this.b, nwb.x0(null, nwb.s8, false));
        int i = -1;
        frameLayout.addView(this.b, k1f.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: w59
            public final /* synthetic */ z59 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b2;
                z59 z59Var = this.b;
                switch (b3) {
                    case 0:
                        z59Var.a0(u59.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        u59 u59Var = z59Var.x;
                        if (u59Var != null) {
                            int i2 = u59Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = z59Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    z59Var.a0(i2, true, new xh7(z59Var, i2, (byte) 14));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = z59Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = z59Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = z59Var.x.d;
                                        } else if (i3 == 3) {
                                            str = z59Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = z59Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            z59Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                z59Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                z59Var.a[i3].setText(str);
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
            int f = u59.f(i2);
            pa9 pa9Var = new pa9(context, null);
            pa9VarArr[i2] = pa9Var;
            lxb.R(pa9Var, nwb.M0(true), lxb.M(nwb.d6), lxb.M(nwb.i6), null);
            pa9VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                pa9VarArr[i2].c(kh6.M0(2131743370, null), f == this.w, true);
            } else if (i2 == 1) {
                pa9VarArr[i2].c(kh6.M0(2131743367, null), f == this.w, true);
            } else {
                pa9VarArr[i2].c(kh6.M0(2131743361, null), f == this.w, false);
            }
            this.c.addView(pa9VarArr[i2], k1f.o(-1, 50));
            pa9VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        ska skaVar = new ska(context, (op9) null);
        skaVarArr[0] = skaVar;
        this.c.addView(skaVar, k1f.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(bm.M(1.0f));
        this.d.setOutlineProvider(null);
        int i3 = -1;
        this.c.addView(this.d, k1f.o(-1, -2));
        int i4 = 5;
        this.a = new EditTextBoldCursor[5];
        int i5 = 0;
        while (i5 < i4) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, k1f.o(i3, 64));
            this.a[i5] = new EditTextBoldCursor(context);
            this.a[i5].setTag(Integer.valueOf(i5));
            this.a[i5].setTextSize(1, 16.0f);
            lxb.A(this.a[i5], nwb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i5];
            int i6 = nwb.G6;
            lxb.X(editTextBoldCursor, i6, null);
            this.a[i5].setBackground(null);
            lxb.v(this.a[i5], i6, null);
            this.a[i5].setCursorSize(bm.M(20.0f));
            this.a[i5].setCursorWidth(1.5f);
            this.a[i5].setSingleLine(true);
            this.a[i5].setGravity((kh6.a0 ? 5 : 3) | 16);
            lxb.z(this.a[i5], nwb.L6, null);
            this.a[i5].setTransformHintToHeader(true);
            lxb.F(this.a[i5], nwb.k6, nwb.l6, nwb.p7, null);
            if (i5 == 0) {
                this.a[i5].setInputType(524305);
                this.a[i5].addTextChangedListener(new y59(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i5 == 1) {
                    editTextBoldCursorArr[i5].setInputType(2);
                    this.a[i5].addTextChangedListener(new y59(this, (byte) 1));
                } else if (i5 == 3) {
                    editTextBoldCursorArr[i5].setInputType(dv7.M1);
                    this.a[i5].setTypeface(Typeface.DEFAULT);
                    this.a[i5].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i5].setInputType(524289);
                }
            }
            if (i5 == 4) {
                this.a[i5].addTextChangedListener(new y59(this, (byte) 2));
            }
            this.a[i5].setImeOptions(268435461);
            if (i5 == 0) {
                this.a[i5].setHintText(kh6.M0(2131743379, null));
                this.a[i5].setText(anaVar.a.b);
            } else if (i5 == 1) {
                this.a[i5].setHintText(kh6.M0(2131743374, null));
                this.a[i5].setText(Integer.toString(anaVar.a.c));
            } else if (i5 == 2) {
                this.a[i5].setHintText(kh6.M0(2131743362, null));
                this.a[i5].setText(anaVar.a.d);
            } else if (i5 == 3) {
                this.a[i5].setHintText(kh6.M0(2131743375, null));
                this.a[i5].setText(anaVar.a.e);
            } else if (i5 == 4) {
                this.a[i5].setHintText(kh6.M0(2131743372, null));
                this.a[i5].setText(anaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i5];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i5].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i5], k1f.d(-1, -1.0f, 51, 17.0f, i5 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i5].setOnEditorActionListener(new t6(this, (byte) 19));
            i5++;
            i4 = 5;
            i3 = -1;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            wtb wtbVar = new wtb(context);
            wtbVarArr[i7] = wtbVar;
            if (i7 == 0) {
                wtbVar.setText(kh6.M0(2131743376, null));
            } else {
                wtbVar.setText(kh6.M0(2131743365, null) + "\n\n" + kh6.M0(2131743364, null));
                wtbVarArr[i7].setVisibility(8);
            }
            this.c.addView(wtbVarArr[i7], k1f.o(-1, -2));
        }
        evb evbVar = new evb(this.fragmentView.getContext());
        this.n = evbVar;
        pg0 M0 = nwb.M0(true);
        int i8 = nwb.d6;
        hxb M = lxb.M(i8);
        int i9 = nwb.i6;
        hxb M2 = lxb.M(i9);
        evbVar.setBackground(M0);
        lxb.j(evbVar, M0, M, M2, null);
        this.n.b(kh6.M0(2131747100, null), false);
        TextView textView = this.n.getTextView();
        int i10 = nwb.q6;
        lxb.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: w59
            public final /* synthetic */ z59 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b;
                z59 z59Var = this.b;
                switch (b3) {
                    case 0:
                        z59Var.a0(u59.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        u59 u59Var = z59Var.x;
                        if (u59Var != null) {
                            int i22 = u59Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = z59Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    z59Var.a0(i22, true, new xh7(z59Var, i22, (byte) 14));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = z59Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = z59Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = z59Var.x.d;
                                        } else if (i32 == 3) {
                                            str = z59Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = z59Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            z59Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                z59Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                z59Var.a[i32].setText(str);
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
        this.c.addView(this.n, 0, k1f.o(-1, -2));
        this.n.setVisibility(8);
        ska skaVar2 = new ska(this.fragmentView.getContext(), (op9) null);
        skaVarArr[2] = skaVar2;
        this.c.addView(skaVar2, 1, k1f.o(-1, -2));
        skaVarArr[2].setVisibility(8);
        evb evbVar2 = new evb(context);
        this.h = evbVar2;
        pg0 M02 = nwb.M0(true);
        hxb M3 = lxb.M(i8);
        hxb M4 = lxb.M(i9);
        evbVar2.setBackground(M02);
        lxb.j(evbVar2, M02, M3, M4, null);
        this.h.b(kh6.M0(2131745123, null), false);
        lxb.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, k1f.o(-1, -2));
        this.h.setOnClickListener(new px8(this, context, (byte) 3));
        ska skaVar3 = new ska(context, (op9) null);
        skaVarArr[1] = skaVar3;
        this.c.addView(skaVar3, k1f.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        Z(false);
        this.w = 0;
        a0(anaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        c0();
        return this.fragmentView;
    }

    public final void d0() {
        int x0;
        try {
            int i = 0;
            if (this.b != null && (x0 = nwb.x0(null, nwb.s8, false)) != this.N) {
                this.N = x0;
                bm.x3(this.b, x0);
            }
            if (this.a == null) {
                return;
            }
            nwb.v0(nwb.H6);
            nwb.v0(nwb.G6);
            nwb.v0(nwb.L6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    lxb.l(editTextBoldCursor, 34, nwb.H6, null);
                    lxb.v(this.a[i], nwb.G6, null);
                    lxb.z(this.a[i], nwb.L6, null);
                }
                i++;
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final k6a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.s8));
        arrayList.add(new nxb(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new nxb(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.H6));
                arrayList.add(new nxb(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.L6));
                i2++;
            }
        } else {
            arrayList.add(new nxb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.G6));
            arrayList.add(new nxb((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.H6));
        }
        arrayList.add(new nxb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
        int i3 = 0;
        while (true) {
            ska[] skaVarArr = this.e;
            if (i3 >= skaVarArr.length) {
                break;
            }
            ska skaVar = skaVarArr[i3];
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
        bm.Y2(getParentActivity(), this.classGuid);
        this.I.addPrimaryClipChangedListener(this.M);
        c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.H) == null || !valueAnimator.isRunning())) {
                lxb.X(this.h.getTextView(), this.G ? nwb.q6 : nwb.z6, null);
            }
            d0();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.J) {
            this.a[0].requestFocus();
            bm.H3(this.a[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
