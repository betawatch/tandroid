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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vz8 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public jha K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public tz8 b;
    public s66 c;
    public LinearLayout d;
    public efa[] e;
    public xnb[] f;
    public gpb h;
    public gpb n;
    public yna r;
    public q49[] s;
    public int w;
    public pz8 x;
    public String y;

    public vz8() {
        super(null);
        this.e = new efa[3];
        this.f = new xnb[2];
        this.s = new q49[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new qz8(this, (byte) 0);
        this.K = new jha(pz8.i);
        this.J = true;
    }

    public final void X(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        if (this.h == null || this.r == null || (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) == null || editTextBoldCursorArr[1] == null) {
            return;
        }
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(m1d.l(editTextBoldCursor.getText().toString())) || m1d.f(this.a[4].getText().toString()) == null);
        if (this.G != z2) {
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H = ofFloat;
                ofFloat.setDuration(200L);
                this.H.addUpdateListener(new i08(this, (byte) 22));
            }
            if (z) {
                float[] fArr = this.F;
                fArr[0] = this.E;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.H.start();
            } else {
                this.E = z2 ? 1.0f : 0.0f;
                nrb.X(this.h.getTextView(), z2 ? pqb.q6 : pqb.z6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.G = z2;
        }
    }

    public final void Y(int i, boolean z, vf7 vf7Var) {
        q49[] q49VarArr = this.s;
        xnb[] xnbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) t43.f).setDuration(250L);
                if (vf7Var != null) {
                    duration.addListener((Transition.TransitionListener) new i7(vf7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                xnbVarArr[0].setVisibility(0);
                xnbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                xnbVarArr[0].setVisibility(8);
                xnbVarArr[1].setVisibility(0);
                xnbVarArr[1].setText(sc6.M0(2131743424, null) + "\n\n" + sc6.M0(2131743423, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                xnbVarArr[0].setVisibility(8);
                xnbVarArr[1].setVisibility(0);
                xnbVarArr[1].setText(sc6.M0(2131743419, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            q49VarArr[0].a(this.w == 1, z);
            q49VarArr[1].a(this.w == 2, z);
            q49VarArr[2].a(this.w == 3, z);
            X(z);
        }
    }

    public final void Z(Context context, String str) {
        r09 r09Var = new r09(context, sc6.M0(2131745168, null), str, sc6.M0(2131746223, null), true);
        r09Var.q1.setImageBitmap(xib.e(gl.M(60.0f), gl.M(60.0f), gl.w2(null, R.raw.qr_dog)));
        showDialog(r09Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a0() {
        String str;
        efa[] efaVarArr = this.e;
        ClipData primaryClip = this.I.getPrimaryClip();
        pz8 pz8Var = null;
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
                        pz8Var = pz8.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (pz8Var != null && pz8Var.g()) {
                        this.x = pz8Var;
                    }
                }
                pz8 pz8Var2 = this.x;
                gpb gpbVar = this.n;
                if (pz8Var2 != null) {
                    if (gpbVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        efaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (gpbVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    efaVarArr[2].setVisibility(8);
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
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.J6));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.h7));
        hashSet.add(Integer.valueOf(pqb.g7));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    public final void b0() {
        int w0;
        try {
            int i = 0;
            if (this.b != null && (w0 = pqb.w0(null, pqb.s8, false)) != this.N) {
                this.N = w0;
                gl.v3(this.b, w0);
            }
            if (this.a == null) {
                return;
            }
            pqb.u0(pqb.H6);
            pqb.u0(pqb.G6);
            pqb.u0(pqb.L6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    nrb.l(editTextBoldCursor, 34, pqb.H6, null);
                    nrb.v(this.a[i], pqb.G6, null);
                    nrb.z(this.a[i], pqb.L6, null);
                }
                i++;
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        xnb[] xnbVarArr = this.f;
        jha jhaVar = this.K;
        efa[] efaVarArr = this.e;
        q49[] q49VarArr = this.s;
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(sc6.M0(2131746323, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        vl5 vl5Var = this.parentLayout;
        final byte b2 = 0;
        if (vl5Var != null && ((ActionBarLayout) vl5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new xp8(this, (byte) 6));
        this.r = this.simpleActionBar.u(sc6.M0(2131745666, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new s66(context);
        tz8 tz8Var = new tz8(context, this.c, this.resourceProvider, true);
        this.b = tz8Var;
        tz8Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        gl.v3(this.b, pqb.w0(null, pqb.s8, false));
        int i = -1;
        frameLayout.addView(this.b, que.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: rz8
            public final /* synthetic */ vz8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b2;
                vz8 vz8Var = this.b;
                switch (b3) {
                    case 0:
                        vz8Var.Y(pz8.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        pz8 pz8Var = vz8Var.x;
                        if (pz8Var != null) {
                            int i2 = pz8Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = vz8Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    vz8Var.Y(i2, true, new vf7(vz8Var, i2, (byte) 11));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = vz8Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = vz8Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = vz8Var.x.d;
                                        } else if (i3 == 3) {
                                            str = vz8Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = vz8Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            vz8Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                vz8Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                vz8Var.a[i3].setText(str);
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
            int f = pz8.f(i2);
            q49 q49Var = new q49(context, null);
            q49VarArr[i2] = q49Var;
            nrb.R(q49Var, pqb.L0(true), nrb.M(pqb.d6), nrb.M(pqb.i6), null);
            q49VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                q49VarArr[i2].c(sc6.M0(2131743429, null), f == this.w, true);
            } else if (i2 == 1) {
                q49VarArr[i2].c(sc6.M0(2131743426, null), f == this.w, true);
            } else {
                q49VarArr[i2].c(sc6.M0(2131743420, null), f == this.w, false);
            }
            this.c.addView(q49VarArr[i2], que.o(-1, 50));
            q49VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        efa efaVar = new efa(context, (ck9) null);
        efaVarArr[0] = efaVar;
        this.c.addView(efaVar, que.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(gl.M(1.0f));
        this.d.setOutlineProvider(null);
        this.c.addView(this.d, que.o(-1, -2));
        this.a = new EditTextBoldCursor[5];
        int i3 = 0;
        for (int i4 = 5; i3 < i4; i4 = 5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, que.o(-1, 64));
            this.a[i3] = new EditTextBoldCursor(context);
            this.a[i3].setTag(Integer.valueOf(i3));
            this.a[i3].setTextSize(1, 16.0f);
            nrb.A(this.a[i3], pqb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i3];
            int i5 = pqb.G6;
            nrb.X(editTextBoldCursor, i5, null);
            this.a[i3].setBackground(null);
            nrb.v(this.a[i3], i5, null);
            this.a[i3].setCursorSize(gl.M(20.0f));
            this.a[i3].setCursorWidth(1.5f);
            this.a[i3].setSingleLine(true);
            this.a[i3].setGravity((sc6.a0 ? 5 : 3) | 16);
            nrb.z(this.a[i3], pqb.L6, null);
            this.a[i3].setTransformHintToHeader(true);
            nrb.F(this.a[i3], pqb.k6, pqb.l6, pqb.p7, null);
            if (i3 == 0) {
                this.a[i3].setInputType(524305);
                this.a[i3].addTextChangedListener(new uz8(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i3 == 1) {
                    editTextBoldCursorArr[i3].setInputType(2);
                    this.a[i3].addTextChangedListener(new uz8(this, (byte) 1));
                } else if (i3 == 3) {
                    editTextBoldCursorArr[i3].setInputType(ep7.M1);
                    this.a[i3].setTypeface(Typeface.DEFAULT);
                    this.a[i3].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i3].setInputType(524289);
                }
            }
            if (i3 == 4) {
                this.a[i3].addTextChangedListener(new uz8(this, (byte) 2));
            }
            this.a[i3].setImeOptions(268435461);
            if (i3 == 0) {
                this.a[i3].setHintText(sc6.M0(2131743438, null));
                this.a[i3].setText(jhaVar.a.b);
            } else if (i3 == 1) {
                this.a[i3].setHintText(sc6.M0(2131743433, null));
                this.a[i3].setText(Integer.toString(jhaVar.a.c));
            } else if (i3 == 2) {
                this.a[i3].setHintText(sc6.M0(2131743421, null));
                this.a[i3].setText(jhaVar.a.d);
            } else if (i3 == 3) {
                this.a[i3].setHintText(sc6.M0(2131743434, null));
                this.a[i3].setText(jhaVar.a.e);
            } else if (i3 == 4) {
                this.a[i3].setHintText(sc6.M0(2131743431, null));
                this.a[i3].setText(jhaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i3];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i3].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i3], que.d(-1, -1.0f, 51, 17.0f, i3 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i3].setOnEditorActionListener(new j(this, (byte) 19));
            i3++;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            xnb xnbVar = new xnb(context);
            xnbVarArr[i6] = xnbVar;
            if (i6 == 0) {
                xnbVar.setText(sc6.M0(2131743435, null));
            } else {
                xnbVar.setText(sc6.M0(2131743424, null) + "\n\n" + sc6.M0(2131743423, null));
                xnbVarArr[i6].setVisibility(8);
            }
            this.c.addView(xnbVarArr[i6], que.o(-1, -2));
        }
        gpb gpbVar = new gpb(this.fragmentView.getContext());
        this.n = gpbVar;
        hf0 L0 = pqb.L0(true);
        int i7 = pqb.d6;
        jrb M = nrb.M(i7);
        int i8 = pqb.i6;
        jrb M2 = nrb.M(i8);
        gpbVar.setBackground(L0);
        nrb.j(gpbVar, L0, M, M2, null);
        this.n.b(sc6.M0(2131747153, null), false);
        TextView textView = this.n.getTextView();
        int i9 = pqb.q6;
        nrb.X(textView, i9, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: rz8
            public final /* synthetic */ vz8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b;
                vz8 vz8Var = this.b;
                switch (b3) {
                    case 0:
                        vz8Var.Y(pz8.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        pz8 pz8Var = vz8Var.x;
                        if (pz8Var != null) {
                            int i22 = pz8Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = vz8Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    vz8Var.Y(i22, true, new vf7(vz8Var, i22, (byte) 11));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = vz8Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = vz8Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = vz8Var.x.d;
                                        } else if (i32 == 3) {
                                            str = vz8Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = vz8Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            vz8Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                vz8Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                vz8Var.a[i32].setText(str);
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
        this.c.addView(this.n, 0, que.o(-1, -2));
        this.n.setVisibility(8);
        efa efaVar2 = new efa(this.fragmentView.getContext(), (ck9) null);
        efaVarArr[2] = efaVar2;
        this.c.addView(efaVar2, 1, que.o(-1, -2));
        efaVarArr[2].setVisibility(8);
        gpb gpbVar2 = new gpb(context);
        this.h = gpbVar2;
        hf0 L02 = pqb.L0(true);
        jrb M3 = nrb.M(i7);
        jrb M4 = nrb.M(i8);
        gpbVar2.setBackground(L02);
        nrb.j(gpbVar2, L02, M3, M4, null);
        this.h.b(sc6.M0(2131745179, null), false);
        nrb.X(this.h.getTextView(), i9, null);
        this.c.addView(this.h, que.o(-1, -2));
        this.h.setOnClickListener(new sz8(this, context, b2));
        efa efaVar3 = new efa(context, (ck9) null);
        efaVarArr[1] = efaVar3;
        this.c.addView(efaVar3, que.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        X(false);
        this.w = 0;
        Y(jhaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        a0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final y0a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.s8));
        arrayList.add(new prb(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new prb(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.H6));
                arrayList.add(new prb(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.L6));
                i2++;
            }
        } else {
            arrayList.add(new prb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.G6));
            arrayList.add(new prb((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.H6));
        }
        arrayList.add(new prb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
        int i3 = 0;
        while (true) {
            efa[] efaVarArr = this.e;
            if (i3 >= efaVarArr.length) {
                break;
            }
            efa efaVar = efaVarArr[i3];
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
        gl.W2(getParentActivity(), this.classGuid);
        this.I.addPrimaryClipChangedListener(this.M);
        a0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.H) == null || !valueAnimator.isRunning())) {
                nrb.X(this.h.getTextView(), this.G ? pqb.q6 : pqb.z6, null);
            }
            b0();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.J) {
            this.a[0].requestFocus();
            gl.F3(this.a[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
