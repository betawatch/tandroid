// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class x8 extends e {
    public qc6 E;
    public final int[] F;
    public int G;
    public boolean H;
    public jb9 a;
    public GradientDrawable b;
    public w8 c;
    public TextView d;
    public TextView e;
    public TextView f;
    public LinearLayout h;
    public final TextView[] n;
    public TextView r;
    public int[] s;
    public final byte w;
    public boolean x;
    public v64 y;

    /* JADX WARN: Multi-variable type inference failed */
    public x8(int i) {
        super(null);
        this.n = new TextView[6];
        this.F = new int[2];
        this.w = i;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        float f;
        float f2;
        float f3;
        a aVar = this.actionBar;
        int i = 3;
        final byte b = 1;
        final byte b2 = 0;
        if (aVar != null) {
            izb.h(gyb.X5, null, aVar);
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            izb.l(this.actionBar, 1, gyb.p8, null);
            izb.l(this.actionBar, 3, gyb.n8, null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setActionBarMenuOnItemClick(new u8(this, b2));
        }
        v8 v8Var = new v8(this, context, b2);
        this.fragmentView = v8Var;
        izb.h(gyb.X5, null, v8Var);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        viewGroup.setOnTouchListener(new s8((byte) 0));
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            viewGroup.addView(aVar2);
        }
        jb9 jb9Var = new jb9(context);
        this.a = jb9Var;
        viewGroup.addView(jb9Var);
        TextView textView = new TextView(context);
        this.e = textView;
        int i2 = gyb.A6;
        izb.X(textView, i2, null);
        this.e.setGravity(1);
        this.e.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
        this.e.setTextSize(1, 24.0f);
        viewGroup.addView(this.e);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        byte b3 = this.w;
        if (b3 == 3) {
            i2 = gyb.xi;
        }
        izb.X(textView2, i2, null);
        this.d.setGravity(1);
        float f4 = 15.0f;
        this.d.setTextSize(1, 15.0f);
        this.d.setSingleLine(true);
        this.d.setEllipsize(TextUtils.TruncateAt.END);
        this.d.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
        this.d.setVisibility(8);
        viewGroup.addView(this.d);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        izb.X(textView3, gyb.x6, null);
        this.f.setGravity(1);
        this.f.setLineSpacing(bm.M(2.0f), 1.0f);
        this.f.setTextSize(1, 15.0f);
        if (b3 == 6 || b3 == 3) {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(bm.M(48.0f), 0, bm.M(48.0f), 0);
        } else {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
        }
        viewGroup.addView(this.f);
        int i3 = 2;
        int i4 = 5;
        if (b3 == 5) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.h = linearLayout;
            linearLayout.setOrientation(1);
            f3 = 2.0f;
            this.h.setPadding(bm.M(f2), 0, bm.M(f2), 0);
            this.h.setGravity(ki6.a0 ? 5 : 3);
            viewGroup.addView(this.h);
            int i5 = 0;
            while (i5 < i) {
                LinearLayout i6 = ss9.i(context, 0);
                this.h.addView(i6, l3f.k(0.0f, 0.0f, 0.0f, i5 != i3 ? 7.0f : 0.0f, -2, -2));
                int i7 = i5 << 1;
                TextView textView4 = new TextView(context);
                TextView[] textViewArr = this.n;
                textViewArr[i7] = textView4;
                int i8 = gyb.A6;
                izb.X(textView4, i8, null);
                textViewArr[i7].setGravity(ki6.a0 ? i4 : 3);
                textViewArr[i7].setTextSize(1, f4);
                int i9 = i5 + 1;
                textViewArr[i7].setText(String.format(ki6.a0 ? ".%d" : "%d.", Integer.valueOf(i9)));
                textViewArr[i7].setTypeface(bm.o());
                int i10 = i7 + 1;
                TextView textView5 = new TextView(context);
                textViewArr[i10] = textView5;
                izb.X(textView5, i8, null);
                textViewArr[i10].setGravity(ki6.a0 ? 5 : 3);
                textViewArr[i10].setTextSize(1, f4);
                if (i5 == 0) {
                    izb.G(textViewArr[i10], gyb.D6, null);
                    izb.C(textViewArr[i10], gyb.E6, null);
                    String M0 = ki6.M0(2131753878, null);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                        textViewArr[i10].setMovementMethod(new xl(b2));
                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                        spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new oic(ki6.M0(2131753879, null), (zwb) null), indexOf, lastIndexOf - 1, 33);
                    }
                    textViewArr[i10].setText(spannableStringBuilder);
                } else if (i5 == 1) {
                    textViewArr[i10].setText(ki6.M0(2131753877, null));
                } else {
                    textViewArr[i10].setText(ki6.M0(2131753876, null));
                }
                if (ki6.a0) {
                    i6.setGravity(5);
                    i6.addView(textViewArr[i10], l3f.l(1.0f, 0, -2));
                    i6.addView(textViewArr[i7], l3f.k(4.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                } else {
                    i6.addView(textViewArr[i7], l3f.k(0.0f, 0.0f, 4.0f, 0.0f, -2, -2));
                    i6.addView(textViewArr[i10], l3f.o(-2, -2));
                }
                i5 = i9;
                i = 3;
                f4 = 15.0f;
                i3 = 2;
                i4 = 5;
            }
            this.f.setVisibility(8);
        } else {
            f3 = 2.0f;
        }
        TextView textView6 = new TextView(context);
        this.r = textView6;
        izb.X(textView6, gyb.x6, null);
        this.r.setGravity(1);
        this.r.setLineSpacing(bm.M(f3), 1.0f);
        this.r.setTextSize(1, 13.0f);
        this.r.setVisibility(8);
        this.r.setPadding(bm.M(f), 0, bm.M(f), 0);
        viewGroup.addView(this.r);
        this.b = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.c = w8Var;
        v9f.b(w8Var, 0.02f, 1.2f);
        this.c.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        this.c.setGravity(17);
        izb.X(this.c, gyb.Bi, null);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(bm.o());
        w8 w8Var2 = this.c;
        int M = bm.M(f2);
        int i11 = gyb.zi;
        int v0 = gyb.v0(null, i11, false);
        izb.R(w8Var2, gyb.g0(M, M, M, M, 0, v0, v0), null, izb.M(i11), null);
        viewGroup.addView(this.c);
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: t8
            public final /* synthetic */ x8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                x8 x8Var = this.b;
                switch (b4) {
                    case 0:
                        if (x8Var.getParentActivity() != null) {
                            byte b5 = x8Var.w;
                            if (b5 == 0) {
                                x8Var.presentFragment(new sj1(g37.j(0, "step")), true);
                                break;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                alertDialog$Builder.a.S = ki6.M0(2131746929, null);
                                alertDialog$Builder.a.U = ki6.M0(2131746931, null);
                                alertDialog$Builder.j(ki6.M0(2131752527, null), new r8(x8Var, (byte) 1));
                                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                                x8Var.showDialog(alertDialog$Builder.a);
                                break;
                            } else if (b5 == 5) {
                                if (x8Var.getParentActivity() != null) {
                                    if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                        zb1.k0(x8Var.getParentActivity(), 1, new ekd(x8Var));
                                        break;
                                    } else {
                                        x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                        break;
                                    }
                                }
                            } else if (b5 == 6) {
                                x8Var.presentFragment(new PasscodeActivity(1), true);
                                qc6 qc6Var = x8Var.E;
                                if (qc6Var != null) {
                                    bm.f3(qc6Var);
                                    x8Var.E = null;
                                    break;
                                }
                            }
                        }
                        break;
                    case 1:
                        if (!x8Var.a.getAnimatedDrawable().l0) {
                            x8Var.a.getAnimatedDrawable().J(0, false, false);
                            x8Var.a.d();
                            break;
                        }
                        break;
                    case 2:
                        if (!x8Var.a.getAnimatedDrawable().l0) {
                            x8Var.a.getAnimatedDrawable().J(0, false, false);
                            x8Var.a.d();
                            break;
                        }
                        break;
                    default:
                        ((ActionBarLayout) x8Var.getParentLayout()).j(true, false);
                        break;
                }
            }
        });
        if (b3 == 0) {
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.channel_create, uv7.d3, uv7.d3, null);
            this.e.setText(ki6.M0(2131752437, null));
            this.f.setText(ki6.M0(2131752438, null));
            this.c.setText(ki6.M0(2131752439, null));
            this.a.d();
            this.x = true;
        } else if (b3 == 3) {
            this.d.setVisibility(0);
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.utyan_change_number, uv7.d3, uv7.d3, null);
            final byte b4 = 2;
            this.a.setOnClickListener(new View.OnClickListener(this) { // from class: t8
                public final /* synthetic */ x8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b4;
                    x8 x8Var = this.b;
                    switch (b42) {
                        case 0:
                            if (x8Var.getParentActivity() != null) {
                                byte b5 = x8Var.w;
                                if (b5 == 0) {
                                    x8Var.presentFragment(new sj1(g37.j(0, "step")), true);
                                    break;
                                } else if (b5 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                    alertDialog$Builder.a.S = ki6.M0(2131746929, null);
                                    alertDialog$Builder.a.U = ki6.M0(2131746931, null);
                                    alertDialog$Builder.j(ki6.M0(2131752527, null), new r8(x8Var, (byte) 1));
                                    alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                                    x8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b5 == 5) {
                                    if (x8Var.getParentActivity() != null) {
                                        if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            zb1.k0(x8Var.getParentActivity(), 1, new ekd(x8Var));
                                            break;
                                        } else {
                                            x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b5 == 6) {
                                    x8Var.presentFragment(new PasscodeActivity(1), true);
                                    qc6 qc6Var = x8Var.E;
                                    if (qc6Var != null) {
                                        bm.f3(qc6Var);
                                        x8Var.E = null;
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            if (!x8Var.a.getAnimatedDrawable().l0) {
                                x8Var.a.getAnimatedDrawable().J(0, false, false);
                                x8Var.a.d();
                                break;
                            }
                            break;
                        case 2:
                            if (!x8Var.a.getAnimatedDrawable().l0) {
                                x8Var.a.getAnimatedDrawable().J(0, false, false);
                                x8Var.a.d();
                                break;
                            }
                            break;
                        default:
                            ((ActionBarLayout) x8Var.getParentLayout()).j(true, false);
                            break;
                    }
                }
            });
            ilc userConfig = getUserConfig();
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(userConfig.n));
            if (X1 == null) {
                X1 = userConfig.f();
            }
            if (X1 != null) {
                this.d.setText(ki6.a0("PhoneNumberKeepButton", null, 2131746926, n4c.k(new StringBuilder("+"), X1.phone, yf8.g())));
            }
            final byte b5 = 3;
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: t8
                public final /* synthetic */ x8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b5;
                    x8 x8Var = this.b;
                    switch (b42) {
                        case 0:
                            if (x8Var.getParentActivity() != null) {
                                byte b52 = x8Var.w;
                                if (b52 == 0) {
                                    x8Var.presentFragment(new sj1(g37.j(0, "step")), true);
                                    break;
                                } else if (b52 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                    alertDialog$Builder.a.S = ki6.M0(2131746929, null);
                                    alertDialog$Builder.a.U = ki6.M0(2131746931, null);
                                    alertDialog$Builder.j(ki6.M0(2131752527, null), new r8(x8Var, (byte) 1));
                                    alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                                    x8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b52 == 5) {
                                    if (x8Var.getParentActivity() != null) {
                                        if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            zb1.k0(x8Var.getParentActivity(), 1, new ekd(x8Var));
                                            break;
                                        } else {
                                            x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b52 == 6) {
                                    x8Var.presentFragment(new PasscodeActivity(1), true);
                                    qc6 qc6Var = x8Var.E;
                                    if (qc6Var != null) {
                                        bm.f3(qc6Var);
                                        x8Var.E = null;
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            if (!x8Var.a.getAnimatedDrawable().l0) {
                                x8Var.a.getAnimatedDrawable().J(0, false, false);
                                x8Var.a.d();
                                break;
                            }
                            break;
                        case 2:
                            if (!x8Var.a.getAnimatedDrawable().l0) {
                                x8Var.a.getAnimatedDrawable().J(0, false, false);
                                x8Var.a.d();
                                break;
                            }
                            break;
                        default:
                            ((ActionBarLayout) x8Var.getParentLayout()).j(true, false);
                            break;
                    }
                }
            });
            this.e.setText(ki6.M0(2131746930, null));
            this.f.setText(bm.V2(ki6.M0(2131746927, null)));
            this.c.setText(ki6.M0(2131746930, null));
            this.a.d();
            this.x = true;
        } else if (b3 == 5) {
            int[] iArr = new int[8];
            this.s = iArr;
            this.a.f(R.raw.qr_login, uv7.E5, uv7.E5, iArr);
            this.a.setScaleType(ImageView.ScaleType.CENTER);
            this.e.setText(ki6.M0(2131753880, null));
            this.c.setText(ki6.M0(2131753871, null));
            this.a.d();
        } else if (b3 == 6) {
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.utyan_passcode, uv7.d3, uv7.d3, null);
            this.a.setFocusable(false);
            this.a.setOnClickListener(new View.OnClickListener(this) { // from class: t8
                public final /* synthetic */ x8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b;
                    x8 x8Var = this.b;
                    switch (b42) {
                        case 0:
                            if (x8Var.getParentActivity() != null) {
                                byte b52 = x8Var.w;
                                if (b52 == 0) {
                                    x8Var.presentFragment(new sj1(g37.j(0, "step")), true);
                                    break;
                                } else if (b52 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                    alertDialog$Builder.a.S = ki6.M0(2131746929, null);
                                    alertDialog$Builder.a.U = ki6.M0(2131746931, null);
                                    alertDialog$Builder.j(ki6.M0(2131752527, null), new r8(x8Var, (byte) 1));
                                    alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                                    x8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b52 == 5) {
                                    if (x8Var.getParentActivity() != null) {
                                        if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            zb1.k0(x8Var.getParentActivity(), 1, new ekd(x8Var));
                                            break;
                                        } else {
                                            x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b52 == 6) {
                                    x8Var.presentFragment(new PasscodeActivity(1), true);
                                    qc6 qc6Var = x8Var.E;
                                    if (qc6Var != null) {
                                        bm.f3(qc6Var);
                                        x8Var.E = null;
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            if (!x8Var.a.getAnimatedDrawable().l0) {
                                x8Var.a.getAnimatedDrawable().J(0, false, false);
                                x8Var.a.d();
                                break;
                            }
                            break;
                        case 2:
                            if (!x8Var.a.getAnimatedDrawable().l0) {
                                x8Var.a.getAnimatedDrawable().J(0, false, false);
                                x8Var.a.d();
                                break;
                            }
                            break;
                        default:
                            ((ActionBarLayout) x8Var.getParentLayout()).j(true, false);
                            break;
                    }
                }
            });
            this.e.setText(ki6.M0(2131747299, null));
            this.f.setText(ki6.M0(2131752517, null));
            this.c.setText(ki6.M0(2131751114, null));
            this.a.d();
            this.x = true;
        }
        if (this.x) {
            this.c.setPadding(bm.M(34.0f), bm.M(8.0f), bm.M(34.0f), bm.M(8.0f));
            this.c.setTextSize(1, 15.0f);
        }
        f0();
        return this.fragmentView;
    }

    public final void f0() {
        int i = gyb.xi;
        int themedColor = getThemedColor(i);
        int themedColor2 = getThemedColor(gyb.yi);
        boolean z = this.H;
        int[] iArr = this.F;
        if (!z || iArr[0] != themedColor || iArr[1] != themedColor2) {
            iArr[0] = themedColor;
            iArr[1] = themedColor2;
            this.H = true;
            this.b.setColors(iArr);
        }
        this.c.setTextColor(gyb.v0(null, gyb.Bi, false));
        int v0 = gyb.v0(null, gyb.zi, false);
        if (this.c.getBackground() == null) {
            w8 w8Var = this.c;
            int M = bm.M(24.0f);
            w8Var.setBackground(gyb.g0(M, M, M, M, 0, v0, v0));
        } else if (v0 != this.G) {
            gyb.F1(this.c.getBackground(), v0, true);
        }
        this.G = v0;
        int[] iArr2 = this.s;
        if (iArr2 == null || this.a == null) {
            return;
        }
        iArr2[0] = 3355443;
        iArr2[1] = gyb.v0(null, gyb.A6, false);
        int[] iArr3 = this.s;
        iArr3[2] = 16777215;
        int i2 = gyb.X5;
        iArr3[3] = gyb.v0(null, i2, false);
        int[] iArr4 = this.s;
        iArr4[4] = 5285866;
        iArr4[5] = gyb.v0(null, i, false);
        int[] iArr5 = this.s;
        iArr5[6] = 2170912;
        iArr5[7] = gyb.v0(null, i2, false);
        jb9 jb9Var = this.a;
        int[] iArr6 = this.s;
        gb9 gb9Var = jb9Var.b;
        if (gb9Var != null) {
            gb9Var.n = iArr6;
            gb9Var.C();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        TextView[] textViewArr = this.n;
        TextView textView = textViewArr[0];
        int i = gyb.A6;
        arrayList.add(new kzb(textView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(textViewArr[1], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(textViewArr[1], 2, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.D6));
        arrayList.add(new kzb(textViewArr[2], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(textViewArr[3], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(textViewArr[4], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(textViewArr[5], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return hp2.h(gyb.v0(null, gyb.X5, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() == null || i != 34) {
            return;
        }
        byte b = 0;
        if (iArr.length > 0 && iArr[0] == 0) {
            zb1.k0(getParentActivity(), 1, new ekd(this));
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = bm.V2(ki6.M0(2131746145, null));
        alertDialog$Builder.j(ki6.M0(2131746942, null), new r8(this, b));
        alertDialog$Builder.g(ki6.M0(2131751731, null), null);
        int i2 = gyb.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, gyb.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        f0();
    }
}
