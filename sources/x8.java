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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class x8 extends e {
    public bj6 H;
    public final int[] I;
    public int J;
    public boolean K;
    public yi9 a;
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
    public v44 y;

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
            f8c.h(d7c.X5, null, aVar);
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            f8c.l(this.actionBar, 1, d7c.p8, null);
            f8c.l(this.actionBar, 3, d7c.n8, null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setActionBarMenuOnItemClick(new u8(this, b2));
        }
        v8 v8Var = new v8(this, context, b2);
        this.fragmentView = v8Var;
        f8c.h(d7c.X5, null, v8Var);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        viewGroup.setOnTouchListener(new s8((byte) 0));
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            viewGroup.addView(aVar2);
        }
        yi9 yi9Var = new yi9(context);
        this.a = yi9Var;
        viewGroup.addView(yi9Var);
        TextView textView = new TextView(context);
        this.e = textView;
        int i2 = d7c.A6;
        f8c.X(textView, i2, null);
        this.e.setGravity(1);
        this.e.setPadding(cn.M(32.0f), 0, cn.M(32.0f), 0);
        this.e.setTextSize(1, 24.0f);
        viewGroup.addView(this.e);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        byte b3 = this.w;
        if (b3 == 3) {
            i2 = d7c.xi;
        }
        f8c.X(textView2, i2, null);
        this.d.setGravity(1);
        float f4 = 15.0f;
        this.d.setTextSize(1, 15.0f);
        this.d.setSingleLine(true);
        this.d.setEllipsize(TextUtils.TruncateAt.END);
        this.d.setPadding(cn.M(32.0f), 0, cn.M(32.0f), 0);
        this.d.setVisibility(8);
        viewGroup.addView(this.d);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        f8c.X(textView3, d7c.x6, null);
        this.f.setGravity(1);
        this.f.setLineSpacing(cn.M(2.0f), 1.0f);
        this.f.setTextSize(1, 15.0f);
        if (b3 == 6 || b3 == 3) {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(cn.M(48.0f), 0, cn.M(48.0f), 0);
        } else {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(cn.M(32.0f), 0, cn.M(32.0f), 0);
        }
        viewGroup.addView(this.f);
        int i3 = 2;
        int i4 = 5;
        if (b3 == 5) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.h = linearLayout;
            linearLayout.setOrientation(1);
            f3 = 2.0f;
            this.h.setPadding(cn.M(f2), 0, cn.M(f2), 0);
            this.h.setGravity(uo6.a0 ? 5 : 3);
            viewGroup.addView(this.h);
            int i5 = 0;
            while (i5 < i) {
                LinearLayout j = hd9.j(context, 0);
                this.h.addView(j, eff.k(0.0f, 0.0f, 0.0f, i5 != i3 ? 7.0f : 0.0f, -2, -2));
                int i6 = i5 << 1;
                TextView textView4 = new TextView(context);
                TextView[] textViewArr = this.n;
                textViewArr[i6] = textView4;
                int i7 = d7c.A6;
                f8c.X(textView4, i7, null);
                textViewArr[i6].setGravity(uo6.a0 ? i4 : 3);
                textViewArr[i6].setTextSize(1, f4);
                int i8 = i5 + 1;
                textViewArr[i6].setText(String.format(uo6.a0 ? ".%d" : "%d.", Integer.valueOf(i8)));
                textViewArr[i6].setTypeface(cn.o());
                int i9 = i6 + 1;
                TextView textView5 = new TextView(context);
                textViewArr[i9] = textView5;
                f8c.X(textView5, i7, null);
                textViewArr[i9].setGravity(uo6.a0 ? 5 : 3);
                textViewArr[i9].setTextSize(1, f4);
                if (i5 == 0) {
                    f8c.G(textViewArr[i9], d7c.D6, null);
                    f8c.C(textViewArr[i9], d7c.E6, null);
                    String M0 = uo6.M0(2131753846, null);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                        textViewArr[i9].setMovementMethod(new ym(b2));
                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                        spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new csc(uo6.M0(2131753847, null), (v5c) null), indexOf, lastIndexOf - 1, 33);
                    }
                    textViewArr[i9].setText(spannableStringBuilder);
                } else if (i5 == 1) {
                    textViewArr[i9].setText(uo6.M0(2131753845, null));
                } else {
                    textViewArr[i9].setText(uo6.M0(2131753844, null));
                }
                if (uo6.a0) {
                    j.setGravity(5);
                    j.addView(textViewArr[i9], eff.l(1.0f, 0, -2));
                    j.addView(textViewArr[i6], eff.k(4.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                } else {
                    j.addView(textViewArr[i6], eff.k(0.0f, 0.0f, 4.0f, 0.0f, -2, -2));
                    j.addView(textViewArr[i9], eff.o(-2, -2));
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
        f8c.X(textView6, d7c.x6, null);
        this.r.setGravity(1);
        this.r.setLineSpacing(cn.M(f3), 1.0f);
        this.r.setTextSize(1, 13.0f);
        this.r.setVisibility(8);
        this.r.setPadding(cn.M(f), 0, cn.M(f), 0);
        viewGroup.addView(this.r);
        this.b = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.c = w8Var;
        slf.b(w8Var, 0.02f, 1.2f);
        this.c.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        this.c.setGravity(17);
        f8c.X(this.c, d7c.Bi, null);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(cn.o());
        w8 w8Var2 = this.c;
        int M = cn.M(f2);
        int i10 = d7c.zi;
        int v0 = d7c.v0(null, i10, false);
        f8c.R(w8Var2, d7c.h0(M, M, M, M, 0, v0, v0), null, f8c.M(i10), null);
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
                                x8Var.presentFragment(new jl1(hd9.i(0, "step")), true);
                                break;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                alertDialog$Builder.a.V = uo6.M0(2131746852, null);
                                alertDialog$Builder.a.X = uo6.M0(2131746854, null);
                                alertDialog$Builder.j(uo6.M0(2131752495, null), new r8(x8Var, (byte) 1));
                                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                x8Var.showDialog(alertDialog$Builder.a);
                                break;
                            } else if (b5 == 5) {
                                if (x8Var.getParentActivity() != null) {
                                    if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                        nd1.q0(x8Var.getParentActivity(), 1, new wvd(x8Var, (byte) 3));
                                        break;
                                    } else {
                                        x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                        break;
                                    }
                                }
                            } else if (b5 == 6) {
                                x8Var.presentFragment(new PasscodeActivity(1), true);
                                bj6 bj6Var = x8Var.H;
                                if (bj6Var != null) {
                                    cn.g3(bj6Var);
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
            this.a.f(R.raw.channel_create, v28.d3, v28.d3, null);
            this.e.setText(uo6.M0(2131752405, null));
            this.f.setText(uo6.M0(2131752406, null));
            this.c.setText(uo6.M0(2131752407, null));
            this.a.d();
            this.x = true;
        } else if (b3 == 3) {
            this.d.setVisibility(0);
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.utyan_change_number, v28.d3, v28.d3, null);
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
                                    x8Var.presentFragment(new jl1(hd9.i(0, "step")), true);
                                    break;
                                } else if (b5 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                    alertDialog$Builder.a.V = uo6.M0(2131746852, null);
                                    alertDialog$Builder.a.X = uo6.M0(2131746854, null);
                                    alertDialog$Builder.j(uo6.M0(2131752495, null), new r8(x8Var, (byte) 1));
                                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                    x8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b5 == 5) {
                                    if (x8Var.getParentActivity() != null) {
                                        if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            nd1.q0(x8Var.getParentActivity(), 1, new wvd(x8Var, (byte) 3));
                                            break;
                                        } else {
                                            x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b5 == 6) {
                                    x8Var.presentFragment(new PasscodeActivity(1), true);
                                    bj6 bj6Var = x8Var.H;
                                    if (bj6Var != null) {
                                        cn.g3(bj6Var);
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
            yuc userConfig = getUserConfig();
            TLRPC.User b22 = getMessagesController().b2(Long.valueOf(userConfig.n));
            if (b22 == null) {
                b22 = userConfig.f();
            }
            if (b22 != null) {
                this.d.setText(uo6.a0("PhoneNumberKeepButton", null, 2131746849, bxb.k(new StringBuilder("+"), b22.phone, an8.g())));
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
                                    x8Var.presentFragment(new jl1(hd9.i(0, "step")), true);
                                    break;
                                } else if (b52 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                    alertDialog$Builder.a.V = uo6.M0(2131746852, null);
                                    alertDialog$Builder.a.X = uo6.M0(2131746854, null);
                                    alertDialog$Builder.j(uo6.M0(2131752495, null), new r8(x8Var, (byte) 1));
                                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                    x8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b52 == 5) {
                                    if (x8Var.getParentActivity() != null) {
                                        if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            nd1.q0(x8Var.getParentActivity(), 1, new wvd(x8Var, (byte) 3));
                                            break;
                                        } else {
                                            x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b52 == 6) {
                                    x8Var.presentFragment(new PasscodeActivity(1), true);
                                    bj6 bj6Var = x8Var.H;
                                    if (bj6Var != null) {
                                        cn.g3(bj6Var);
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
            this.e.setText(uo6.M0(2131746853, null));
            this.f.setText(cn.W2(uo6.M0(2131746850, null)));
            this.c.setText(uo6.M0(2131746853, null));
            this.a.d();
            this.x = true;
        } else if (b3 == 5) {
            int[] iArr = new int[8];
            this.s = iArr;
            this.a.f(R.raw.qr_login, v28.E5, v28.E5, iArr);
            this.a.setScaleType(ImageView.ScaleType.CENTER);
            this.e.setText(uo6.M0(2131753848, null));
            this.c.setText(uo6.M0(2131753839, null));
            this.a.d();
        } else if (b3 == 6) {
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.utyan_passcode, v28.d3, v28.d3, null);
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
                                    x8Var.presentFragment(new jl1(hd9.i(0, "step")), true);
                                    break;
                                } else if (b52 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                    alertDialog$Builder.a.V = uo6.M0(2131746852, null);
                                    alertDialog$Builder.a.X = uo6.M0(2131746854, null);
                                    alertDialog$Builder.j(uo6.M0(2131752495, null), new r8(x8Var, (byte) 1));
                                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                    x8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b52 == 5) {
                                    if (x8Var.getParentActivity() != null) {
                                        if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            nd1.q0(x8Var.getParentActivity(), 1, new wvd(x8Var, (byte) 3));
                                            break;
                                        } else {
                                            x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b52 == 6) {
                                    x8Var.presentFragment(new PasscodeActivity(1), true);
                                    bj6 bj6Var = x8Var.H;
                                    if (bj6Var != null) {
                                        cn.g3(bj6Var);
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
            this.e.setText(uo6.M0(2131747222, null));
            this.f.setText(uo6.M0(2131752485, null));
            this.c.setText(uo6.M0(2131751078, null));
            this.a.d();
            this.x = true;
        }
        if (this.x) {
            this.c.setPadding(cn.M(34.0f), cn.M(8.0f), cn.M(34.0f), cn.M(8.0f));
            this.c.setTextSize(1, 15.0f);
        }
        l0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        TextView[] textViewArr = this.n;
        TextView textView = textViewArr[0];
        int i = d7c.A6;
        arrayList.add(new h8c(textView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(textViewArr[1], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(textViewArr[1], 2, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.D6));
        arrayList.add(new h8c(textViewArr[2], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(textViewArr[3], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(textViewArr[4], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(textViewArr[5], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return mr2.h(d7c.v0(null, d7c.X5, true)) > 0.699999988079071d;
    }

    public final void l0() {
        int i = d7c.xi;
        int themedColor = getThemedColor(i);
        int themedColor2 = getThemedColor(d7c.yi);
        boolean z = this.K;
        int[] iArr = this.I;
        if (!z || iArr[0] != themedColor || iArr[1] != themedColor2) {
            iArr[0] = themedColor;
            iArr[1] = themedColor2;
            this.K = true;
            this.b.setColors(iArr);
        }
        this.c.setTextColor(d7c.v0(null, d7c.Bi, false));
        int v0 = d7c.v0(null, d7c.zi, false);
        if (this.c.getBackground() == null) {
            w8 w8Var = this.c;
            int M = cn.M(24.0f);
            w8Var.setBackground(d7c.h0(M, M, M, M, 0, v0, v0));
        } else if (v0 != this.J) {
            d7c.G1(this.c.getBackground(), v0, true);
        }
        this.J = v0;
        int[] iArr2 = this.s;
        if (iArr2 == null || this.a == null) {
            return;
        }
        iArr2[0] = 3355443;
        iArr2[1] = d7c.v0(null, d7c.A6, false);
        int[] iArr3 = this.s;
        iArr3[2] = 16777215;
        int i2 = d7c.X5;
        iArr3[3] = d7c.v0(null, i2, false);
        int[] iArr4 = this.s;
        iArr4[4] = 5285866;
        iArr4[5] = d7c.v0(null, i, false);
        int[] iArr5 = this.s;
        iArr5[6] = 2170912;
        iArr5[7] = d7c.v0(null, i2, false);
        yi9 yi9Var = this.a;
        int[] iArr6 = this.s;
        vi9 vi9Var = yi9Var.b;
        if (vi9Var != null) {
            vi9Var.n = iArr6;
            vi9Var.C();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() == null || i != 34) {
            return;
        }
        byte b = 0;
        if (iArr.length > 0 && iArr[0] == 0) {
            nd1.q0(getParentActivity(), 1, new wvd((Object) this, (byte) 3));
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.X = cn.W2(uo6.M0(2131746067, null));
        alertDialog$Builder.j(uo6.M0(2131746865, null), new r8(this, b));
        alertDialog$Builder.g(uo6.M0(2131751695, null), null);
        int i2 = d7c.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, d7c.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        l0();
    }
}
