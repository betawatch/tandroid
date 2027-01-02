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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class x8 extends e {
    public g76 H;
    public final int[] I;
    public int J;
    public boolean K;
    public p39 a;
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
    public ju3 y;

    /* JADX WARN: Multi-variable type inference failed */
    public x8(int i) {
        super(null);
        this.n = new TextView[6];
        this.I = new int[2];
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
            fwe.h(eve.X5, null, aVar);
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            fwe.l(this.actionBar, 1, eve.p8, null);
            fwe.l(this.actionBar, 3, eve.n8, null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setActionBarMenuOnItemClick(new u8(this, b2));
        }
        v8 v8Var = new v8(this, context, b2);
        this.fragmentView = v8Var;
        fwe.h(eve.X5, null, v8Var);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        viewGroup.setOnTouchListener(new s8((byte) 0));
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            viewGroup.addView(aVar2);
        }
        p39 p39Var = new p39(context);
        this.a = p39Var;
        viewGroup.addView(p39Var);
        TextView textView = new TextView(context);
        this.e = textView;
        int i2 = eve.A6;
        fwe.X(textView, i2, null);
        this.e.setGravity(1);
        this.e.setPadding(pm.M(32.0f), 0, pm.M(32.0f), 0);
        this.e.setTextSize(1, 24.0f);
        viewGroup.addView(this.e);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        byte b3 = this.w;
        if (b3 == 3) {
            i2 = eve.xi;
        }
        fwe.X(textView2, i2, null);
        this.d.setGravity(1);
        float f4 = 15.0f;
        this.d.setTextSize(1, 15.0f);
        this.d.setSingleLine(true);
        this.d.setEllipsize(TextUtils.TruncateAt.END);
        this.d.setPadding(pm.M(32.0f), 0, pm.M(32.0f), 0);
        this.d.setVisibility(8);
        viewGroup.addView(this.d);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        fwe.X(textView3, eve.x6, null);
        this.f.setGravity(1);
        this.f.setLineSpacing(pm.M(2.0f), 1.0f);
        this.f.setTextSize(1, 15.0f);
        if (b3 == 6 || b3 == 3) {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(pm.M(48.0f), 0, pm.M(48.0f), 0);
        } else {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(pm.M(32.0f), 0, pm.M(32.0f), 0);
        }
        viewGroup.addView(this.f);
        int i3 = 2;
        int i4 = 5;
        if (b3 == 5) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.h = linearLayout;
            linearLayout.setOrientation(1);
            f3 = 2.0f;
            this.h.setPadding(pm.M(f2), 0, pm.M(f2), 0);
            this.h.setGravity(md6.a0 ? 5 : 3);
            viewGroup.addView(this.h);
            int i5 = 0;
            while (i5 < i) {
                LinearLayout j = s98.j(context, 0);
                this.h.addView(j, f2i.k(0.0f, 0.0f, 0.0f, i5 != i3 ? 7.0f : 0.0f, -2, -2));
                int i6 = i5 << 1;
                TextView textView4 = new TextView(context);
                TextView[] textViewArr = this.n;
                textViewArr[i6] = textView4;
                int i7 = eve.A6;
                fwe.X(textView4, i7, null);
                textViewArr[i6].setGravity(md6.a0 ? i4 : 3);
                textViewArr[i6].setTextSize(1, f4);
                int i8 = i5 + 1;
                textViewArr[i6].setText(String.format(md6.a0 ? ".%d" : "%d.", Integer.valueOf(i8)));
                textViewArr[i6].setTypeface(pm.o());
                int i9 = i6 + 1;
                TextView textView5 = new TextView(context);
                textViewArr[i9] = textView5;
                fwe.X(textView5, i7, null);
                textViewArr[i9].setGravity(md6.a0 ? 5 : 3);
                textViewArr[i9].setTextSize(1, f4);
                if (i5 == 0) {
                    fwe.G(textViewArr[i9], eve.D6, null);
                    fwe.C(textViewArr[i9], eve.E6, null);
                    String M0 = md6.M0(2131753846, null);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                        textViewArr[i9].setMovementMethod(new lm(b2));
                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                        spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new dff(md6.M0(2131753847, null), (ute) null), indexOf, lastIndexOf - 1, 33);
                    }
                    textViewArr[i9].setText(spannableStringBuilder);
                } else if (i5 == 1) {
                    textViewArr[i9].setText(md6.M0(2131753845, null));
                } else {
                    textViewArr[i9].setText(md6.M0(2131753844, null));
                }
                if (md6.a0) {
                    j.setGravity(5);
                    j.addView(textViewArr[i9], f2i.l(1.0f, 0, -2));
                    j.addView(textViewArr[i6], f2i.k(4.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                } else {
                    j.addView(textViewArr[i6], f2i.k(0.0f, 0.0f, 4.0f, 0.0f, -2, -2));
                    j.addView(textViewArr[i9], f2i.o(-2, -2));
                }
                i5 = i8;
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
        fwe.X(textView6, eve.x6, null);
        this.r.setGravity(1);
        this.r.setLineSpacing(pm.M(f3), 1.0f);
        this.r.setTextSize(1, 13.0f);
        this.r.setVisibility(8);
        this.r.setPadding(pm.M(f), 0, pm.M(f), 0);
        viewGroup.addView(this.r);
        this.b = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.c = w8Var;
        bai.b(w8Var, 0.02f, 1.2f);
        this.c.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        this.c.setGravity(17);
        fwe.X(this.c, eve.Bi, null);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(pm.o());
        w8 w8Var2 = this.c;
        int M = pm.M(f2);
        int i10 = eve.zi;
        int v0 = eve.v0(null, i10, false);
        fwe.R(w8Var2, eve.h0(M, M, M, M, 0, v0, v0), null, fwe.M(i10), null);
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
                                x8Var.presentFragment(new xi1(s98.h(0, "step")), true);
                                break;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                alertDialog$Builder.a.V = md6.M0(2131746819, null);
                                alertDialog$Builder.a.X = md6.M0(2131746821, null);
                                alertDialog$Builder.j(md6.M0(2131752495, null), new r8(x8Var, (byte) 1));
                                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                x8Var.showDialog(alertDialog$Builder.a);
                                break;
                            } else if (b5 == 5) {
                                if (x8Var.getParentActivity() != null) {
                                    if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                        hb1.r0(x8Var.getParentActivity(), 1, new yhg(x8Var, (byte) 3));
                                        break;
                                    } else {
                                        x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                        break;
                                    }
                                }
                            } else if (b5 == 6) {
                                x8Var.presentFragment(new PasscodeActivity(1), true);
                                g76 g76Var = x8Var.H;
                                if (g76Var != null) {
                                    pm.h3(g76Var);
                                    x8Var.H = null;
                                    break;
                                }
                            }
                        }
                        break;
                    case 1:
                        if (!x8Var.a.getAnimatedDrawable().m0) {
                            x8Var.a.getAnimatedDrawable().J(0, false, false);
                            x8Var.a.d();
                            break;
                        }
                        break;
                    case 2:
                        if (!x8Var.a.getAnimatedDrawable().m0) {
                            x8Var.a.getAnimatedDrawable().J(0, false, false);
                            x8Var.a.d();
                            break;
                        }
                        break;
                    default:
                        ((ActionBarLayout) x8Var.getParentLayout()).k(true, false);
                        break;
                }
            }
        });
        if (b3 == 0) {
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.channel_create, jq7.d3, jq7.d3, null);
            this.e.setText(md6.M0(2131752405, null));
            this.f.setText(md6.M0(2131752406, null));
            this.c.setText(md6.M0(2131752407, null));
            this.a.d();
            this.x = true;
        } else if (b3 == 3) {
            this.d.setVisibility(0);
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.utyan_change_number, jq7.d3, jq7.d3, null);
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
                                    x8Var.presentFragment(new xi1(s98.h(0, "step")), true);
                                    break;
                                } else if (b5 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                    alertDialog$Builder.a.V = md6.M0(2131746819, null);
                                    alertDialog$Builder.a.X = md6.M0(2131746821, null);
                                    alertDialog$Builder.j(md6.M0(2131752495, null), new r8(x8Var, (byte) 1));
                                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                    x8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b5 == 5) {
                                    if (x8Var.getParentActivity() != null) {
                                        if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            hb1.r0(x8Var.getParentActivity(), 1, new yhg(x8Var, (byte) 3));
                                            break;
                                        } else {
                                            x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b5 == 6) {
                                    x8Var.presentFragment(new PasscodeActivity(1), true);
                                    g76 g76Var = x8Var.H;
                                    if (g76Var != null) {
                                        pm.h3(g76Var);
                                        x8Var.H = null;
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            if (!x8Var.a.getAnimatedDrawable().m0) {
                                x8Var.a.getAnimatedDrawable().J(0, false, false);
                                x8Var.a.d();
                                break;
                            }
                            break;
                        case 2:
                            if (!x8Var.a.getAnimatedDrawable().m0) {
                                x8Var.a.getAnimatedDrawable().J(0, false, false);
                                x8Var.a.d();
                                break;
                            }
                            break;
                        default:
                            ((ActionBarLayout) x8Var.getParentLayout()).k(true, false);
                            break;
                    }
                }
            });
            yhf userConfig = getUserConfig();
            w8d b22 = getMessagesController().b2(Long.valueOf(userConfig.n));
            if (b22 == null) {
                b22 = userConfig.f();
            }
            if (b22 != null) {
                this.d.setText(md6.a0("PhoneNumberKeepButton", null, 2131746816, dja.l(new StringBuilder("+"), b22.phone, x98.g())));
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
                                    x8Var.presentFragment(new xi1(s98.h(0, "step")), true);
                                    break;
                                } else if (b52 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                    alertDialog$Builder.a.V = md6.M0(2131746819, null);
                                    alertDialog$Builder.a.X = md6.M0(2131746821, null);
                                    alertDialog$Builder.j(md6.M0(2131752495, null), new r8(x8Var, (byte) 1));
                                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                    x8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b52 == 5) {
                                    if (x8Var.getParentActivity() != null) {
                                        if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            hb1.r0(x8Var.getParentActivity(), 1, new yhg(x8Var, (byte) 3));
                                            break;
                                        } else {
                                            x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b52 == 6) {
                                    x8Var.presentFragment(new PasscodeActivity(1), true);
                                    g76 g76Var = x8Var.H;
                                    if (g76Var != null) {
                                        pm.h3(g76Var);
                                        x8Var.H = null;
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            if (!x8Var.a.getAnimatedDrawable().m0) {
                                x8Var.a.getAnimatedDrawable().J(0, false, false);
                                x8Var.a.d();
                                break;
                            }
                            break;
                        case 2:
                            if (!x8Var.a.getAnimatedDrawable().m0) {
                                x8Var.a.getAnimatedDrawable().J(0, false, false);
                                x8Var.a.d();
                                break;
                            }
                            break;
                        default:
                            ((ActionBarLayout) x8Var.getParentLayout()).k(true, false);
                            break;
                    }
                }
            });
            this.e.setText(md6.M0(2131746820, null));
            this.f.setText(pm.X2(md6.M0(2131746817, null)));
            this.c.setText(md6.M0(2131746820, null));
            this.a.d();
            this.x = true;
        } else if (b3 == 5) {
            int[] iArr = new int[8];
            this.s = iArr;
            this.a.f(R.raw.qr_login, jq7.E5, jq7.E5, iArr);
            this.a.setScaleType(ImageView.ScaleType.CENTER);
            this.e.setText(md6.M0(2131753848, null));
            this.c.setText(md6.M0(2131753839, null));
            this.a.d();
        } else if (b3 == 6) {
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.utyan_passcode, jq7.d3, jq7.d3, null);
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
                                    x8Var.presentFragment(new xi1(s98.h(0, "step")), true);
                                    break;
                                } else if (b52 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                    alertDialog$Builder.a.V = md6.M0(2131746819, null);
                                    alertDialog$Builder.a.X = md6.M0(2131746821, null);
                                    alertDialog$Builder.j(md6.M0(2131752495, null), new r8(x8Var, (byte) 1));
                                    alertDialog$Builder.g(md6.M0(2131752532, null), null);
                                    x8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b52 == 5) {
                                    if (x8Var.getParentActivity() != null) {
                                        if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            hb1.r0(x8Var.getParentActivity(), 1, new yhg(x8Var, (byte) 3));
                                            break;
                                        } else {
                                            x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b52 == 6) {
                                    x8Var.presentFragment(new PasscodeActivity(1), true);
                                    g76 g76Var = x8Var.H;
                                    if (g76Var != null) {
                                        pm.h3(g76Var);
                                        x8Var.H = null;
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            if (!x8Var.a.getAnimatedDrawable().m0) {
                                x8Var.a.getAnimatedDrawable().J(0, false, false);
                                x8Var.a.d();
                                break;
                            }
                            break;
                        case 2:
                            if (!x8Var.a.getAnimatedDrawable().m0) {
                                x8Var.a.getAnimatedDrawable().J(0, false, false);
                                x8Var.a.d();
                                break;
                            }
                            break;
                        default:
                            ((ActionBarLayout) x8Var.getParentLayout()).k(true, false);
                            break;
                    }
                }
            });
            this.e.setText(md6.M0(2131747189, null));
            this.f.setText(md6.M0(2131752485, null));
            this.c.setText(md6.M0(2131751078, null));
            this.a.d();
            this.x = true;
        }
        if (this.x) {
            this.c.setPadding(pm.M(34.0f), pm.M(8.0f), pm.M(34.0f), pm.M(8.0f));
            this.c.setTextSize(1, 15.0f);
        }
        k0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        TextView[] textViewArr = this.n;
        TextView textView = textViewArr[0];
        int i = eve.A6;
        arrayList.add(new hwe(textView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(textViewArr[1], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(textViewArr[1], 2, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.D6));
        arrayList.add(new hwe(textViewArr[2], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(textViewArr[3], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(textViewArr[4], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(textViewArr[5], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return im2.h(eve.v0(null, eve.X5, true)) > 0.699999988079071d;
    }

    public final void k0() {
        int i = eve.xi;
        int themedColor = getThemedColor(i);
        int themedColor2 = getThemedColor(eve.yi);
        boolean z = this.K;
        int[] iArr = this.I;
        if (!z || iArr[0] != themedColor || iArr[1] != themedColor2) {
            iArr[0] = themedColor;
            iArr[1] = themedColor2;
            this.K = true;
            this.b.setColors(iArr);
        }
        this.c.setTextColor(eve.v0(null, eve.Bi, false));
        int v0 = eve.v0(null, eve.zi, false);
        if (this.c.getBackground() == null) {
            w8 w8Var = this.c;
            int M = pm.M(24.0f);
            w8Var.setBackground(eve.h0(M, M, M, M, 0, v0, v0));
        } else if (v0 != this.J) {
            eve.G1(this.c.getBackground(), v0, true);
        }
        this.J = v0;
        int[] iArr2 = this.s;
        if (iArr2 == null || this.a == null) {
            return;
        }
        iArr2[0] = 3355443;
        iArr2[1] = eve.v0(null, eve.A6, false);
        int[] iArr3 = this.s;
        iArr3[2] = 16777215;
        int i2 = eve.X5;
        iArr3[3] = eve.v0(null, i2, false);
        int[] iArr4 = this.s;
        iArr4[4] = 5285866;
        iArr4[5] = eve.v0(null, i, false);
        int[] iArr5 = this.s;
        iArr5[6] = 2170912;
        iArr5[7] = eve.v0(null, i2, false);
        p39 p39Var = this.a;
        int[] iArr6 = this.s;
        n39 n39Var = p39Var.b;
        if (n39Var != null) {
            n39Var.n = iArr6;
            n39Var.C();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() == null || i != 34) {
            return;
        }
        byte b = 0;
        if (iArr.length > 0 && iArr[0] == 0) {
            hb1.r0(getParentActivity(), 1, new yhg(this, (byte) 3));
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.X = pm.X2(md6.M0(2131746034, null));
        alertDialog$Builder.j(md6.M0(2131746832, null), new r8(this, b));
        alertDialog$Builder.g(md6.M0(2131751695, null), null);
        int i2 = eve.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, eve.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        k0();
    }
}
