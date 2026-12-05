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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class v8 extends e {
    public fa6 E;
    public final int[] F;
    public int G;
    public boolean H;
    public x89 a;
    public GradientDrawable b;
    public u8 c;
    public TextView d;
    public TextView e;
    public TextView f;
    public LinearLayout h;
    public final TextView[] n;
    public TextView r;
    public int[] s;
    public final byte w;
    public boolean x;
    public y54 y;

    /* JADX WARN: Multi-variable type inference failed */
    public v8(int i) {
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
            jwb.h(lvb.d6, null, aVar);
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            jwb.l(this.actionBar, 1, lvb.v8, null);
            jwb.l(this.actionBar, 3, lvb.t8, null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setActionBarMenuOnItemClick(new s8(this, b2));
        }
        t8 t8Var = new t8(this, context, b2);
        this.fragmentView = t8Var;
        jwb.h(lvb.d6, null, t8Var);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        viewGroup.setOnTouchListener(new q8((byte) 0));
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            viewGroup.addView(aVar2);
        }
        x89 x89Var = new x89(context);
        this.a = x89Var;
        viewGroup.addView(x89Var);
        TextView textView = new TextView(context);
        this.e = textView;
        int i2 = lvb.G6;
        jwb.X(textView, i2, null);
        this.e.setGravity(1);
        this.e.setPadding(pl.M(32.0f), 0, pl.M(32.0f), 0);
        this.e.setTextSize(1, 24.0f);
        viewGroup.addView(this.e);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        byte b3 = this.w;
        if (b3 == 3) {
            i2 = lvb.Fi;
        }
        jwb.X(textView2, i2, null);
        this.d.setGravity(1);
        float f4 = 15.0f;
        this.d.setTextSize(1, 15.0f);
        this.d.setSingleLine(true);
        this.d.setEllipsize(TextUtils.TruncateAt.END);
        this.d.setPadding(pl.M(32.0f), 0, pl.M(32.0f), 0);
        this.d.setVisibility(8);
        viewGroup.addView(this.d);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        jwb.X(textView3, lvb.D6, null);
        this.f.setGravity(1);
        this.f.setLineSpacing(pl.M(2.0f), 1.0f);
        this.f.setTextSize(1, 15.0f);
        if (b3 == 6 || b3 == 3) {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(pl.M(48.0f), 0, pl.M(48.0f), 0);
        } else {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(pl.M(32.0f), 0, pl.M(32.0f), 0);
        }
        viewGroup.addView(this.f);
        int i3 = 2;
        int i4 = 5;
        if (b3 == 5) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.h = linearLayout;
            linearLayout.setOrientation(1);
            f3 = 2.0f;
            this.h.setPadding(pl.M(f2), 0, pl.M(f2), 0);
            this.h.setGravity(ag6.a0 ? 5 : 3);
            viewGroup.addView(this.h);
            int i5 = 0;
            while (i5 < i) {
                LinearLayout i6 = io9.i(context, 0);
                this.h.addView(i6, j0f.k(0.0f, 0.0f, 0.0f, i5 != i3 ? 7.0f : 0.0f, -2, -2));
                int i7 = i5 << 1;
                TextView textView4 = new TextView(context);
                TextView[] textViewArr = this.n;
                textViewArr[i7] = textView4;
                int i8 = lvb.G6;
                jwb.X(textView4, i8, null);
                textViewArr[i7].setGravity(ag6.a0 ? i4 : 3);
                textViewArr[i7].setTextSize(1, f4);
                int i9 = i5 + 1;
                textViewArr[i7].setText(String.format(ag6.a0 ? ".%d" : "%d.", Integer.valueOf(i9)));
                textViewArr[i7].setTypeface(pl.o());
                int i10 = i7 + 1;
                TextView textView5 = new TextView(context);
                textViewArr[i10] = textView5;
                jwb.X(textView5, i8, null);
                textViewArr[i10].setGravity(ag6.a0 ? 5 : 3);
                textViewArr[i10].setTextSize(1, f4);
                if (i5 == 0) {
                    jwb.G(textViewArr[i10], lvb.J6, null);
                    jwb.C(textViewArr[i10], lvb.K6, null);
                    String M0 = ag6.M0(2131753877, null);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                        textViewArr[i10].setMovementMethod(new ll(b2));
                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                        spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new vfc(ag6.M0(2131753878, null), (cub) null), indexOf, lastIndexOf - 1, 33);
                    }
                    textViewArr[i10].setText(spannableStringBuilder);
                } else if (i5 == 1) {
                    textViewArr[i10].setText(ag6.M0(2131753876, null));
                } else {
                    textViewArr[i10].setText(ag6.M0(2131753875, null));
                }
                if (ag6.a0) {
                    i6.setGravity(5);
                    i6.addView(textViewArr[i10], j0f.l(1.0f, 0, -2));
                    i6.addView(textViewArr[i7], j0f.k(4.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                } else {
                    i6.addView(textViewArr[i7], j0f.k(0.0f, 0.0f, 4.0f, 0.0f, -2, -2));
                    i6.addView(textViewArr[i10], j0f.o(-2, -2));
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
        jwb.X(textView6, lvb.D6, null);
        this.r.setGravity(1);
        this.r.setLineSpacing(pl.M(f3), 1.0f);
        this.r.setTextSize(1, 13.0f);
        this.r.setVisibility(8);
        this.r.setPadding(pl.M(f), 0, pl.M(f), 0);
        viewGroup.addView(this.r);
        this.b = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        u8 u8Var = new u8(this, context);
        this.c = u8Var;
        x6f.b(u8Var, 0.02f, 1.2f);
        this.c.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
        this.c.setGravity(17);
        jwb.X(this.c, lvb.Ji, null);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(pl.o());
        u8 u8Var2 = this.c;
        int M = pl.M(f2);
        int i11 = lvb.Hi;
        int w0 = lvb.w0(null, i11, false);
        jwb.R(u8Var2, lvb.i0(M, M, M, M, 0, w0, w0), null, jwb.M(i11), null);
        viewGroup.addView(this.c);
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: r8
            public final /* synthetic */ v8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                v8 v8Var = this.b;
                switch (b4) {
                    case 0:
                        if (v8Var.getParentActivity() != null) {
                            byte b5 = v8Var.w;
                            if (b5 == 0) {
                                v8Var.presentFragment(new hj1(wx6.j(0, "step")), true);
                                break;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(v8Var.getParentActivity());
                                alertDialog$Builder.a.S = ag6.M0(2131746961, null);
                                alertDialog$Builder.a.U = ag6.M0(2131746963, null);
                                alertDialog$Builder.j(ag6.M0(2131752525, null), new p8(v8Var, (byte) 1));
                                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                v8Var.showDialog(alertDialog$Builder.a);
                                break;
                            } else if (b5 == 5) {
                                if (v8Var.getParentActivity() != null) {
                                    if (v8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                        mb1.j0(v8Var.getParentActivity(), 1, new ghd(v8Var));
                                        break;
                                    } else {
                                        v8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                        break;
                                    }
                                }
                            } else if (b5 == 6) {
                                v8Var.presentFragment(new PasscodeActivity(1), true);
                                fa6 fa6Var = v8Var.E;
                                if (fa6Var != null) {
                                    pl.e3(fa6Var);
                                    v8Var.E = null;
                                    break;
                                }
                            }
                        }
                        break;
                    case 1:
                        if (!v8Var.a.getAnimatedDrawable().l0) {
                            v8Var.a.getAnimatedDrawable().J(0, false, false);
                            v8Var.a.d();
                            break;
                        }
                        break;
                    case 2:
                        if (!v8Var.a.getAnimatedDrawable().l0) {
                            v8Var.a.getAnimatedDrawable().J(0, false, false);
                            v8Var.a.d();
                            break;
                        }
                        break;
                    default:
                        ((ActionBarLayout) v8Var.getParentLayout()).j(true, false);
                        break;
                }
            }
        });
        if (b3 == 0) {
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.channel_create, rt7.d3, rt7.d3, null);
            this.e.setText(ag6.M0(2131752435, null));
            this.f.setText(ag6.M0(2131752436, null));
            this.c.setText(ag6.M0(2131752437, null));
            this.a.d();
            this.x = true;
        } else if (b3 == 3) {
            this.d.setVisibility(0);
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.utyan_change_number, rt7.d3, rt7.d3, null);
            final byte b4 = 2;
            this.a.setOnClickListener(new View.OnClickListener(this) { // from class: r8
                public final /* synthetic */ v8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b4;
                    v8 v8Var = this.b;
                    switch (b42) {
                        case 0:
                            if (v8Var.getParentActivity() != null) {
                                byte b5 = v8Var.w;
                                if (b5 == 0) {
                                    v8Var.presentFragment(new hj1(wx6.j(0, "step")), true);
                                    break;
                                } else if (b5 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(v8Var.getParentActivity());
                                    alertDialog$Builder.a.S = ag6.M0(2131746961, null);
                                    alertDialog$Builder.a.U = ag6.M0(2131746963, null);
                                    alertDialog$Builder.j(ag6.M0(2131752525, null), new p8(v8Var, (byte) 1));
                                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                    v8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b5 == 5) {
                                    if (v8Var.getParentActivity() != null) {
                                        if (v8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            mb1.j0(v8Var.getParentActivity(), 1, new ghd(v8Var));
                                            break;
                                        } else {
                                            v8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b5 == 6) {
                                    v8Var.presentFragment(new PasscodeActivity(1), true);
                                    fa6 fa6Var = v8Var.E;
                                    if (fa6Var != null) {
                                        pl.e3(fa6Var);
                                        v8Var.E = null;
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            if (!v8Var.a.getAnimatedDrawable().l0) {
                                v8Var.a.getAnimatedDrawable().J(0, false, false);
                                v8Var.a.d();
                                break;
                            }
                            break;
                        case 2:
                            if (!v8Var.a.getAnimatedDrawable().l0) {
                                v8Var.a.getAnimatedDrawable().J(0, false, false);
                                v8Var.a.d();
                                break;
                            }
                            break;
                        default:
                            ((ActionBarLayout) v8Var.getParentLayout()).j(true, false);
                            break;
                    }
                }
            });
            nic userConfig = getUserConfig();
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(userConfig.n));
            if (X1 == null) {
                X1 = userConfig.f();
            }
            if (X1 != null) {
                this.d.setText(ag6.a0("PhoneNumberKeepButton", null, 2131746958, wub.l(new StringBuilder("+"), X1.phone, nd8.g())));
            }
            final byte b5 = 3;
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: r8
                public final /* synthetic */ v8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b5;
                    v8 v8Var = this.b;
                    switch (b42) {
                        case 0:
                            if (v8Var.getParentActivity() != null) {
                                byte b52 = v8Var.w;
                                if (b52 == 0) {
                                    v8Var.presentFragment(new hj1(wx6.j(0, "step")), true);
                                    break;
                                } else if (b52 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(v8Var.getParentActivity());
                                    alertDialog$Builder.a.S = ag6.M0(2131746961, null);
                                    alertDialog$Builder.a.U = ag6.M0(2131746963, null);
                                    alertDialog$Builder.j(ag6.M0(2131752525, null), new p8(v8Var, (byte) 1));
                                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                    v8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b52 == 5) {
                                    if (v8Var.getParentActivity() != null) {
                                        if (v8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            mb1.j0(v8Var.getParentActivity(), 1, new ghd(v8Var));
                                            break;
                                        } else {
                                            v8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b52 == 6) {
                                    v8Var.presentFragment(new PasscodeActivity(1), true);
                                    fa6 fa6Var = v8Var.E;
                                    if (fa6Var != null) {
                                        pl.e3(fa6Var);
                                        v8Var.E = null;
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            if (!v8Var.a.getAnimatedDrawable().l0) {
                                v8Var.a.getAnimatedDrawable().J(0, false, false);
                                v8Var.a.d();
                                break;
                            }
                            break;
                        case 2:
                            if (!v8Var.a.getAnimatedDrawable().l0) {
                                v8Var.a.getAnimatedDrawable().J(0, false, false);
                                v8Var.a.d();
                                break;
                            }
                            break;
                        default:
                            ((ActionBarLayout) v8Var.getParentLayout()).j(true, false);
                            break;
                    }
                }
            });
            this.e.setText(ag6.M0(2131746962, null));
            this.f.setText(pl.U2(ag6.M0(2131746959, null)));
            this.c.setText(ag6.M0(2131746962, null));
            this.a.d();
            this.x = true;
        } else if (b3 == 5) {
            int[] iArr = new int[8];
            this.s = iArr;
            this.a.f(R.raw.qr_login, rt7.E5, rt7.E5, iArr);
            this.a.setScaleType(ImageView.ScaleType.CENTER);
            this.e.setText(ag6.M0(2131753879, null));
            this.c.setText(ag6.M0(2131753870, null));
            this.a.d();
        } else if (b3 == 6) {
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.utyan_passcode, rt7.d3, rt7.d3, null);
            this.a.setFocusable(false);
            this.a.setOnClickListener(new View.OnClickListener(this) { // from class: r8
                public final /* synthetic */ v8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b;
                    v8 v8Var = this.b;
                    switch (b42) {
                        case 0:
                            if (v8Var.getParentActivity() != null) {
                                byte b52 = v8Var.w;
                                if (b52 == 0) {
                                    v8Var.presentFragment(new hj1(wx6.j(0, "step")), true);
                                    break;
                                } else if (b52 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(v8Var.getParentActivity());
                                    alertDialog$Builder.a.S = ag6.M0(2131746961, null);
                                    alertDialog$Builder.a.U = ag6.M0(2131746963, null);
                                    alertDialog$Builder.j(ag6.M0(2131752525, null), new p8(v8Var, (byte) 1));
                                    alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                                    v8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b52 == 5) {
                                    if (v8Var.getParentActivity() != null) {
                                        if (v8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            mb1.j0(v8Var.getParentActivity(), 1, new ghd(v8Var));
                                            break;
                                        } else {
                                            v8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b52 == 6) {
                                    v8Var.presentFragment(new PasscodeActivity(1), true);
                                    fa6 fa6Var = v8Var.E;
                                    if (fa6Var != null) {
                                        pl.e3(fa6Var);
                                        v8Var.E = null;
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            if (!v8Var.a.getAnimatedDrawable().l0) {
                                v8Var.a.getAnimatedDrawable().J(0, false, false);
                                v8Var.a.d();
                                break;
                            }
                            break;
                        case 2:
                            if (!v8Var.a.getAnimatedDrawable().l0) {
                                v8Var.a.getAnimatedDrawable().J(0, false, false);
                                v8Var.a.d();
                                break;
                            }
                            break;
                        default:
                            ((ActionBarLayout) v8Var.getParentLayout()).j(true, false);
                            break;
                    }
                }
            });
            this.e.setText(ag6.M0(2131747331, null));
            this.f.setText(ag6.M0(2131752515, null));
            this.c.setText(ag6.M0(2131751112, null));
            this.a.d();
            this.x = true;
        }
        if (this.x) {
            this.c.setPadding(pl.M(34.0f), pl.M(8.0f), pl.M(34.0f), pl.M(8.0f));
            this.c.setTextSize(1, 15.0f);
        }
        e0();
        return this.fragmentView;
    }

    public final void e0() {
        int i = lvb.Fi;
        int themedColor = getThemedColor(i);
        int themedColor2 = getThemedColor(lvb.Gi);
        boolean z = this.H;
        int[] iArr = this.F;
        if (!z || iArr[0] != themedColor || iArr[1] != themedColor2) {
            iArr[0] = themedColor;
            iArr[1] = themedColor2;
            this.H = true;
            this.b.setColors(iArr);
        }
        this.c.setTextColor(lvb.w0(null, lvb.Ji, false));
        int w0 = lvb.w0(null, lvb.Hi, false);
        if (this.c.getBackground() == null) {
            u8 u8Var = this.c;
            int M = pl.M(24.0f);
            u8Var.setBackground(lvb.i0(M, M, M, M, 0, w0, w0));
        } else if (w0 != this.G) {
            lvb.F1(this.c.getBackground(), w0, true);
        }
        this.G = w0;
        int[] iArr2 = this.s;
        if (iArr2 == null || this.a == null) {
            return;
        }
        iArr2[0] = 3355443;
        iArr2[1] = lvb.w0(null, lvb.G6, false);
        int[] iArr3 = this.s;
        iArr3[2] = 16777215;
        int i2 = lvb.d6;
        iArr3[3] = lvb.w0(null, i2, false);
        int[] iArr4 = this.s;
        iArr4[4] = 5285866;
        iArr4[5] = lvb.w0(null, i, false);
        int[] iArr5 = this.s;
        iArr5[6] = 2170912;
        iArr5[7] = lvb.w0(null, i2, false);
        x89 x89Var = this.a;
        int[] iArr6 = this.s;
        u89 u89Var = x89Var.b;
        if (u89Var != null) {
            u89Var.n = iArr6;
            u89Var.C();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        TextView[] textViewArr = this.n;
        TextView textView = textViewArr[0];
        int i = lvb.G6;
        arrayList.add(new lwb(textView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(textViewArr[1], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(textViewArr[1], 2, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.J6));
        arrayList.add(new lwb(textViewArr[2], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(textViewArr[3], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(textViewArr[4], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(textViewArr[5], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return mo2.h(lvb.w0(null, lvb.d6, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() == null || i != 34) {
            return;
        }
        byte b = 0;
        if (iArr.length > 0 && iArr[0] == 0) {
            mb1.j0(getParentActivity(), 1, new ghd(this));
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = pl.U2(ag6.M0(2131746177, null));
        alertDialog$Builder.j(ag6.M0(2131746974, null), new p8(this, b));
        alertDialog$Builder.g(ag6.M0(2131751729, null), null);
        int i2 = lvb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, lvb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        e0();
    }
}
