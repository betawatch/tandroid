// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class x71 extends la {
    public final /* synthetic */ byte d;
    public final Context e;
    public final /* synthetic */ e f;

    public /* synthetic */ x71(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i;
        switch (this.d) {
            case 0:
                long b = xa9Var.b();
                z71 z71Var = (z71) this.f;
                if (b == z71Var.K || (((i = xa9Var.f) == 2 && z71Var.H > 0 && !z71Var.L) || i == 5 || i == 7 || i == 11)) {
                    break;
                }
                break;
            default:
                int i2 = xa9Var.f;
                if (i2 != 0 && i2 != 4) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // aa9
    public final int b() {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((z71) eVar).g0.size();
            default:
                return ((NotificationsCustomSettingsActivity) eVar).J.size();
        }
    }

    @Override // aa9
    public final int d(int i) {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((v71) ((z71) eVar).g0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i < 0 || i >= arrayList.size()) {
                    return 5;
                }
                return ((wr7) arrayList.get(i)).a;
        }
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        int i2;
        tnb tnbVar;
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                z71 z71Var = (z71) eVar;
                ArrayList arrayList = z71Var.g0;
                v71 v71Var = (v71) arrayList.get(i);
                int i3 = xa9Var.f;
                View view = xa9Var.a;
                if (i3 == 0) {
                    rpb rpbVar = (rpb) view;
                    if (i == z71Var.K) {
                        rpbVar.c(nd6.M0(2131748156, null), null, false, false);
                        break;
                    }
                } else if (i3 == 1) {
                    ((job) view).setText(hm.S2(v71Var.e));
                    break;
                } else if (i3 == 2) {
                    final b8b b8bVar = (b8b) view;
                    boolean z = z71Var.L;
                    long j = z71Var.e;
                    long j2 = z71Var.H;
                    long j3 = z71Var.J;
                    long j4 = z71Var.I;
                    bj4 bj4Var = b8bVar.J;
                    View view2 = b8bVar.x;
                    TextView textView = b8bVar.n;
                    TextView textView2 = b8bVar.h;
                    TextView textView3 = b8bVar.w;
                    rpb rpbVar2 = b8bVar.E;
                    b8bVar.e = z;
                    TextView textView4 = b8bVar.r;
                    textView4.setText(nd6.a0("TotalDeviceFreeSize", null, 2131743596, hm.i0(j3, false, false)));
                    TextView textView5 = b8bVar.s;
                    long j5 = j4 - j3;
                    textView5.setText(nd6.a0("TotalDeviceSize", null, 2131743595, hm.i0(j5, false, false)));
                    if (z) {
                        textView3.setVisibility(0);
                        textView2.setVisibility(8);
                        textView4.setVisibility(8);
                        textView5.setVisibility(8);
                        textView.setVisibility(8);
                        view2.setVisibility(8);
                        rpbVar2.setVisibility(8);
                        b8bVar.F = 0.0f;
                        b8bVar.G = 0.0f;
                        if (bj4Var != null) {
                            bj4Var.c(textView3);
                        }
                    } else {
                        if (bj4Var != null) {
                            bj4Var.F(textView3);
                        }
                        textView3.setVisibility(8);
                        if (j2 > 0) {
                            i2 = 0;
                            view2.setVisibility(0);
                            rpbVar2.setVisibility(0);
                            textView2.setVisibility(0);
                            textView.setVisibility(8);
                            rpbVar2.c(nd6.M0(2131751980, null), hm.i0(j2, false, false), false, true);
                            textView2.setText(nd6.a0("TelegramCacheSize", null, 2131743867, hm.i0(j2 + j, false, false)));
                        } else {
                            i2 = 0;
                            textView2.setVisibility(8);
                            textView.setVisibility(0);
                            textView.setText(nd6.a0("LocalDatabaseSize", null, 2131748491, hm.i0(j, false, false)));
                            view2.setVisibility(8);
                            rpbVar2.setVisibility(8);
                        }
                        textView4.setVisibility(i2);
                        textView5.setVisibility(i2);
                        float f = j2 + j;
                        float f2 = j4;
                        float f3 = f / f2;
                        float f4 = j5 / f2;
                        if (b8bVar.F != f3) {
                            ValueAnimator valueAnimator = b8bVar.H;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            final byte b2 = 0;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(b8bVar.F, f3);
                            b8bVar.H = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: a8b
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    byte b3 = b2;
                                    b8b b8bVar2 = b8bVar;
                                    b8bVar2.getClass();
                                    switch (b3) {
                                        case 0:
                                            b8bVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            b8bVar2.invalidate();
                                            break;
                                        default:
                                            b8bVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            b8bVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            b8bVar.H.start();
                        }
                        if (b8bVar.G != f4) {
                            ValueAnimator valueAnimator2 = b8bVar.I;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            final byte b3 = 1;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(b8bVar.G, f4);
                            b8bVar.I = ofFloat2;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: a8b
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                    byte b32 = b3;
                                    b8b b8bVar2 = b8bVar;
                                    b8bVar2.getClass();
                                    switch (b32) {
                                        case 0:
                                            b8bVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            b8bVar2.invalidate();
                                            break;
                                        default:
                                            b8bVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            b8bVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            b8bVar.I.start();
                        }
                    }
                    asb.X(rpbVar2.getTextView(), brb.G6, null);
                    b8bVar.requestLayout();
                    break;
                } else if (i3 == 3) {
                    fh5 fh5Var = (fh5) view;
                    fh5Var.setText(((v71) arrayList.get(i)).d);
                    ((v71) arrayList.get(i)).getClass();
                    fh5Var.setTopMargin(15);
                    ((v71) arrayList.get(i)).getClass();
                    fh5Var.setBottomMargin(0);
                    break;
                } else if (i3 == 7) {
                    tnb tnbVar2 = (tnb) view;
                    w61 w61Var = z71Var.getMessagesController().i4;
                    int i4 = v71Var.c;
                    int size = w61Var.d(((v71) arrayList.get(i)).c).size();
                    String G = size > 0 ? nd6.G(size, "ExceptionShort", Integer.valueOf(size)) : null;
                    String f5 = w61.f(w61Var.c(i4));
                    if (((v71) arrayList.get(i)).c == 0) {
                        tnbVar = tnbVar2;
                        tnbVar.r(nd6.M0(2131746450, null), f5, true, R.drawable.msg_filled_menu_users, -11565578, -13276952, true);
                    } else {
                        tnbVar = tnbVar2;
                        if (((v71) arrayList.get(i)).c == 1) {
                            tnbVar.r(nd6.M0(2131749179, null), f5, true, R.drawable.msg_filled_menu_groups, -11154873, -14175180, true);
                        } else if (((v71) arrayList.get(i)).c == 2) {
                            tnbVar.r(nd6.M0(2131752599, null), f5, true, R.drawable.msg_filled_menu_channels, -1007845, -1996271, true);
                        } else if (((v71) arrayList.get(i)).c == 3) {
                            tnbVar.r(nd6.M0(2131752595, null), f5, false, R.drawable.msg_filled_stories, -765355, -2148011, false);
                        }
                    }
                    tnbVar.setSubtitle(G);
                    break;
                } else {
                    switch (i3) {
                        case 9:
                            z71Var.y0();
                            break;
                        case 10:
                            n71 n71Var = z71Var.Y;
                            if (n71Var != null && !z71Var.L) {
                                long j6 = z71Var.H;
                                boolean z2 = j6 > 0;
                                long j7 = z71Var.I;
                                n71Var.b(j7 <= 0 ? 0.0f : j6 / j7, (z71Var.J <= 0 || j7 <= 0) ? 0.0f : (j7 - r9) / j7, z2);
                                break;
                            }
                            break;
                        case 11:
                            ai2 ai2Var = (ai2) view;
                            int i5 = v71Var.f;
                            boolean o0 = i5 < 0 ? z71Var.o0() : z71Var.d[i5];
                            String str = v71Var.d;
                            int[] iArr = z71Var.V;
                            int i6 = v71Var.f;
                            if (i6 < 0) {
                                i6 = 9;
                            }
                            int i7 = iArr[i6];
                            SpannableString spannableString = new SpannableString(i7 <= 0 ? String.format("<%.1f%%", Float.valueOf(1.0f)) : String.format("%d%%", Integer.valueOf(i7)));
                            spannableString.setSpan(new RelativeSizeSpan(0.834f), 0, spannableString.length(), 33);
                            spannableString.setSpan(new bbc(hm.o()), 0, spannableString.length(), 33);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                            spannableStringBuilder.append((CharSequence) "  ");
                            spannableStringBuilder.append((CharSequence) spannableString);
                            ai2Var.e(spannableStringBuilder, hm.i0(v71Var.g, false, false), o0, v71Var.f >= 0 ? !v71Var.j : !z71Var.M, false);
                            int i8 = v71Var.h;
                            int i9 = brb.k7;
                            vh2 vh2Var = ai2Var.r;
                            if (vh2Var != null) {
                                vh2Var.b(i8, i8, i9);
                            }
                            ai2Var.setCollapsed(v71Var.f < 0 ? Boolean.valueOf(z71Var.M) : null);
                            if (v71Var.f == -1) {
                                ai2Var.d(new k1(this, (byte) 29), new t(this, ai2Var, (byte) 27));
                            } else {
                                ai2Var.d(null, null);
                            }
                            ai2Var.setPad(v71Var.i ? 1 : 0);
                            break;
                    }
                }
                break;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList2.size()) {
                    wr7 wr7Var = (wr7) arrayList2.get(i);
                    int i10 = i + 1;
                    boolean z3 = i10 < arrayList2.size() && ((wr7) arrayList2.get(i10)).a != 4;
                    int i11 = xa9Var.f;
                    View view3 = xa9Var.a;
                    switch (i11) {
                        case 0:
                            ((fh5) view3).setText(wr7Var.e);
                            break;
                        case 1:
                            ((xnb) view3).f(String.valueOf(wr7Var.e), wr7Var.i, z3);
                            break;
                        case 2:
                            ((xdc) view3).f(wr7Var.g, null, z3);
                            break;
                        case 3:
                            ((znb) view3).b(wr7Var.h, String.valueOf(wr7Var.e), z3);
                            break;
                        case 4:
                            job jobVar = (job) view3;
                            if (wr7Var.e != null) {
                                jobVar.setFixedSize(0);
                                jobVar.setText(wr7Var.e);
                                break;
                            } else {
                                jobVar.setFixedSize(12);
                                jobVar.setText(null);
                                break;
                            }
                        case 5:
                            ((rpb) view3).c(wr7Var.e, wr7Var.f, false, z3);
                            break;
                        case 6:
                            zq7 zq7Var = (zq7) view3;
                            zq7Var.setDrawLine(true);
                            zq7Var.setChecked(wr7Var.i);
                            zq7Var.b(wr7Var.e, wr7Var.f, wr7Var.d, wr7Var.i, 0, false, z3, true);
                            break;
                        case 7:
                            tnb tnbVar3 = (tnb) view3;
                            if (wr7Var.d != 0) {
                                tnbVar3.g(brb.v6, brb.u6);
                                tnbVar3.o(wr7Var.d, String.valueOf(wr7Var.e), z3);
                                break;
                            } else {
                                tnbVar3.g(-1, brb.p7);
                                tnbVar3.k(String.valueOf(wr7Var.e), z3);
                                break;
                            }
                        case 8:
                            vr7 vr7Var = (vr7) view3;
                            vr7Var.g(brb.v6, brb.u6);
                            String str2 = wr7Var.e;
                            um8.t(vr7Var.a0.animate().rotation(wr7Var.d == 1 ? 0.0f : 180.0f), r53.h, 340L);
                            vr7Var.k(str2, z3);
                            break;
                    }
                }
                break;
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        wqb wqbVar;
        FrameLayout zq7Var;
        byte b = this.d;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                z71 z71Var = (z71) eVar;
                if (i != 0) {
                    byte b2 = 25;
                    switch (i) {
                        case 2:
                            b8b b8bVar = new b8b(context);
                            Paint paint = new Paint(1);
                            b8bVar.a = paint;
                            Paint paint2 = new Paint(1);
                            Paint paint3 = new Paint(1);
                            b8bVar.b = paint3;
                            Paint paint4 = new Paint(1);
                            b8bVar.c = paint4;
                            b8bVar.d = new Paint();
                            ff1 ff1Var = new ff1(op7.w3, op7.d4);
                            b8bVar.M = ff1Var;
                            b8bVar.setWillNotDraw(false);
                            ff1Var.k = false;
                            paint.setStrokeWidth(hm.L(6.0f));
                            paint2.setStrokeWidth(hm.L(6.0f));
                            paint3.setStrokeWidth(hm.L(6.0f));
                            paint4.setStrokeWidth(hm.L(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            fi9 fi9Var = new fi9((byte) 11, context, b8bVar);
                            b8bVar.f = fi9Var;
                            b8bVar.addView(fi9Var, dve.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            b8bVar.addView(linearLayout, dve.c(-2.0f, -1));
                            xt8 xt8Var = new xt8(context, (byte) 14);
                            linearLayout.addView(xt8Var, dve.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            b8bVar.w = textView;
                            int i2 = brb.y6;
                            asb.X(textView, i2, null);
                            String M0 = nd6.M0(2131752592, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                bj4 bj4Var = new bj4(textView);
                                b8bVar.J = bj4Var;
                                bj4Var.M(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            b8bVar.h = textView2;
                            textView2.setCompoundDrawablePadding(hm.L(6.0f));
                            asb.X(textView2, i2, null);
                            TextView textView3 = new TextView(context);
                            b8bVar.n = textView3;
                            textView3.setCompoundDrawablePadding(hm.L(6.0f));
                            asb.X(textView3, i2, null);
                            TextView textView4 = new TextView(context);
                            b8bVar.r = textView4;
                            textView4.setCompoundDrawablePadding(hm.L(6.0f));
                            asb.X(textView4, i2, null);
                            TextView textView5 = new TextView(context);
                            b8bVar.s = textView5;
                            textView5.setCompoundDrawablePadding(hm.L(6.0f));
                            asb.X(textView5, i2, null);
                            b8bVar.y = brb.w0(null, brb.Mj, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(brb.K(hm.L(10.0f), b8bVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(hm.L(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(brb.K(hm.L(10.0f), co2.p(b8bVar.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(hm.L(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(brb.K(hm.L(10.0f), co2.p(b8bVar.y, op7.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(hm.L(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(brb.K(hm.L(10.0f), b8bVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(hm.L(6.0f));
                            xt8Var.addView(textView, dve.c(-2.0f, -2));
                            xt8Var.addView(textView3, dve.c(-2.0f, -2));
                            xt8Var.addView(textView2, dve.c(-2.0f, -2));
                            xt8Var.addView(textView5, dve.c(-2.0f, -2));
                            xt8Var.addView(textView4, dve.c(-2.0f, -2));
                            View view3 = new View(b8bVar.getContext());
                            b8bVar.x = view3;
                            linearLayout.addView(view3, dve.t(-1, -2, 0, 21, 0, 0, 0));
                            view3.getLayoutParams().height = 1;
                            asb.h(brb.d7, null, view3);
                            rpb rpbVar = new rpb(b8bVar.getContext());
                            b8bVar.E = rpbVar;
                            linearLayout.addView(rpbVar, dve.o(-1, -2));
                            view = b8bVar;
                            break;
                        case 3:
                            view = new fh5(context);
                            break;
                        case 4:
                            upa upaVar = new upa(context, null);
                            upaVar.setCallback(new rn0((byte) 15));
                            int i3 = rha.F;
                            upaVar.b(i3 == 3 ? 0 : i3 + 1, null, nd6.G(3, "Days", new Object[0]), nd6.G(1, "Weeks", new Object[0]), nd6.G(1, "Months", new Object[0]), nd6.M0(2131748781, null));
                            view = upaVar;
                            break;
                        case 5:
                            view = new y71(z71Var.getParentActivity(), z71Var.getResourceProvider());
                            break;
                        case 6:
                            xl4 xl4Var = new xl4(z71Var.getParentActivity(), null);
                            xl4Var.setIsSingleCell(true);
                            xl4Var.setItemsCount(3);
                            xl4Var.setIgnoreHeightCheck(true);
                            xl4Var.setViewType(25);
                            view = xl4Var;
                            break;
                        case 7:
                            view = new tnb(context);
                            break;
                        case 8:
                            rna rnaVar = z71Var.c0;
                            rnaVar.getClass();
                            View fi9Var2 = new fi9((byte) 7, context, rnaVar);
                            fi9Var2.setTag(-33024);
                            fi9Var2.setLayoutParams(new ja9(-1, -1));
                            view2 = fi9Var2;
                            view = view2;
                            break;
                        case 9:
                            w71 w71Var = new w71(this, context);
                            z71Var.X = w71Var;
                            w71Var.setTag(-33024);
                            view2 = w71Var;
                            view = view2;
                            break;
                        case 10:
                            n71 n71Var = new n71(z71Var, context);
                            z71Var.Y = n71Var;
                            n71Var.setTag(-33024);
                            view = n71Var;
                            break;
                        case 11:
                            view2 = new ai2(this.e, 4, 21, false, z71Var.getResourceProvider());
                            view = view2;
                            break;
                        case 12:
                            xl4 xl4Var2 = new xl4(z71Var.getParentActivity(), null);
                            xl4Var2.setIsSingleCell(true);
                            xl4Var2.setItemsCount(1);
                            xl4Var2.setIgnoreHeightCheck(true);
                            xl4Var2.setViewType(26);
                            view = xl4Var2;
                            break;
                        case 13:
                            r71 r71Var = new r71(z71Var, context);
                            z71Var.Z = r71Var;
                            view = r71Var;
                            break;
                        case 14:
                            upa upaVar2 = new upa(context, null);
                            float f = ((int) ((z71Var.I / 1024) / 1024)) / 1000.0f;
                            ArrayList arrayList = new ArrayList();
                            if (f <= 17.0f) {
                                arrayList.add(2);
                            }
                            if (f > 5.0f) {
                                arrayList.add(5);
                            }
                            if (f > 16.0f) {
                                arrayList.add(16);
                            }
                            if (f > 32.0f) {
                                arrayList.add(32);
                            }
                            arrayList.add(Integer.valueOf(ConnectionsManager.DEFAULT_DATACENTER_ID));
                            String[] strArr = new String[arrayList.size()];
                            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                                if (((Integer) arrayList.get(i4)).intValue() == 1) {
                                    strArr[i4] = "300 MB";
                                } else if (((Integer) arrayList.get(i4)).intValue() == Integer.MAX_VALUE) {
                                    strArr[i4] = nd6.M0(2131747901, null);
                                } else {
                                    strArr[i4] = String.format("%d GB", arrayList.get(i4));
                                }
                            }
                            upaVar2.setCallback(new zg0(arrayList, b2));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(rha.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            upaVar2.b(indexOf2, null, strArr);
                            view = upaVar2;
                            break;
                        default:
                            view = new job(context);
                            break;
                    }
                } else {
                    view = new rpb(context);
                }
                return new e99(view);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        zq7Var = new fh5(context);
                        break;
                    case 1:
                        zq7Var = new xnb(context);
                        break;
                    case 2:
                        zq7Var = new xdc(context, 6, 0, false);
                        break;
                    case 3:
                        zq7Var = new znb(context, null);
                        break;
                    case 4:
                        zq7Var = new job(context);
                        break;
                    case 5:
                        zq7Var = new rpb(context);
                        break;
                    case 6:
                        wqbVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        zq7Var = new zq7(this.e, 21, 64, true, wqbVar);
                        break;
                    case 7:
                    default:
                        zq7Var = new tnb(context);
                        break;
                    case 8:
                        vr7 vr7Var = new vr7(context);
                        ImageView imageView = new ImageView(context);
                        vr7Var.a0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        asb.s(imageView, brb.v6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(R.drawable.msg_expand);
                        vr7Var.addView(imageView, dve.d(24, 24.0f, (nd6.a0 ? 3 : 5) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        zq7Var = vr7Var;
                        break;
                }
                return new e99(zq7Var);
        }
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        boolean v;
        ArrayList arrayList;
        ArrayList arrayList2;
        switch (this.d) {
            case 1:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.f;
                ArrayList arrayList3 = notificationsCustomSettingsActivity.J;
                int i = notificationsCustomSettingsActivity.s;
                if (i == 3 || ((arrayList2 = notificationsCustomSettingsActivity.x) != null && arrayList2.isEmpty())) {
                    if (i == 3) {
                        Boolean bool = notificationsCustomSettingsActivity.n;
                        v = bool == null || bool.booleanValue() || !((arrayList = notificationsCustomSettingsActivity.x) == null || arrayList.isEmpty());
                    } else {
                        v = notificationsCustomSettingsActivity.getNotificationsController().v(i);
                    }
                    int b = xa9Var.b();
                    View view = xa9Var.a;
                    wr7 wr7Var = (b < 0 || b >= arrayList3.size()) ? null : (wr7) arrayList3.get(b);
                    if (wr7Var == null || wr7Var.c != 102) {
                        int i2 = xa9Var.f;
                        if (i2 == 0) {
                            ((fh5) view).a(null, v);
                            break;
                        } else if (i2 == 1) {
                            ((xnb) view).e(null, v);
                            break;
                        } else if (i2 == 3) {
                            ((znb) view).a(null, v);
                            break;
                        } else if (i2 == 5) {
                            ((rpb) view).a(null, v);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
