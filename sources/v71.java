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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class v71 extends la {
    public final /* synthetic */ byte d;
    public final Context e;
    public final /* synthetic */ e f;

    public /* synthetic */ v71(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i;
        switch (this.d) {
            case 0:
                long b = od9Var.b();
                x71 x71Var = (x71) this.f;
                if (b == x71Var.K || (((i = od9Var.f) == 2 && x71Var.H > 0 && !x71Var.L) || i == 5 || i == 7 || i == 11)) {
                    break;
                }
                break;
            default:
                int i2 = od9Var.f;
                if (i2 != 0 && i2 != 4) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // rc9
    public final int b() {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((x71) eVar).g0.size();
            default:
                return ((NotificationsCustomSettingsActivity) eVar).J.size();
        }
    }

    @Override // rc9
    public final int d(int i) {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((t71) ((x71) eVar).g0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i < 0 || i >= arrayList.size()) {
                    return 5;
                }
                return ((nu7) arrayList.get(i)).a;
        }
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        int i2;
        pqb pqbVar;
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                x71 x71Var = (x71) eVar;
                ArrayList arrayList = x71Var.g0;
                t71 t71Var = (t71) arrayList.get(i);
                int i3 = od9Var.f;
                View view = od9Var.a;
                if (i3 == 0) {
                    nsb nsbVar = (nsb) view;
                    if (i == x71Var.K) {
                        nsbVar.c(of6.M0(2131748177, null), null, false, false);
                        break;
                    }
                } else if (i3 == 1) {
                    ((frb) view).setText(ol.T2(t71Var.e));
                    break;
                } else if (i3 == 2) {
                    final yab yabVar = (yab) view;
                    boolean z = x71Var.L;
                    long j = x71Var.e;
                    long j2 = x71Var.H;
                    long j3 = x71Var.J;
                    long j4 = x71Var.I;
                    pk4 pk4Var = yabVar.J;
                    View view2 = yabVar.x;
                    TextView textView = yabVar.n;
                    TextView textView2 = yabVar.h;
                    TextView textView3 = yabVar.w;
                    nsb nsbVar2 = yabVar.E;
                    yabVar.e = z;
                    TextView textView4 = yabVar.r;
                    textView4.setText(of6.a0("TotalDeviceFreeSize", null, 2131743614, ol.j0(j3, false, false)));
                    TextView textView5 = yabVar.s;
                    long j5 = j4 - j3;
                    textView5.setText(of6.a0("TotalDeviceSize", null, 2131743613, ol.j0(j5, false, false)));
                    if (z) {
                        textView3.setVisibility(0);
                        textView2.setVisibility(8);
                        textView4.setVisibility(8);
                        textView5.setVisibility(8);
                        textView.setVisibility(8);
                        view2.setVisibility(8);
                        nsbVar2.setVisibility(8);
                        yabVar.F = 0.0f;
                        yabVar.G = 0.0f;
                        if (pk4Var != null) {
                            pk4Var.e(textView3);
                        }
                    } else {
                        if (pk4Var != null) {
                            pk4Var.F(textView3);
                        }
                        textView3.setVisibility(8);
                        if (j2 > 0) {
                            i2 = 0;
                            view2.setVisibility(0);
                            nsbVar2.setVisibility(0);
                            textView2.setVisibility(0);
                            textView.setVisibility(8);
                            nsbVar2.c(of6.M0(2131752004, null), ol.j0(j2, false, false), false, true);
                            textView2.setText(of6.a0("TelegramCacheSize", null, 2131743885, ol.j0(j2 + j, false, false)));
                        } else {
                            i2 = 0;
                            textView2.setVisibility(8);
                            textView.setVisibility(0);
                            textView.setText(of6.a0("LocalDatabaseSize", null, 2131748512, ol.j0(j, false, false)));
                            view2.setVisibility(8);
                            nsbVar2.setVisibility(8);
                        }
                        textView4.setVisibility(i2);
                        textView5.setVisibility(i2);
                        float f = j2 + j;
                        float f2 = j4;
                        float f3 = f / f2;
                        float f4 = j5 / f2;
                        if (yabVar.F != f3) {
                            ValueAnimator valueAnimator = yabVar.H;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            final byte b2 = 0;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(yabVar.F, f3);
                            yabVar.H = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: xab
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    byte b3 = b2;
                                    yab yabVar2 = yabVar;
                                    yabVar2.getClass();
                                    switch (b3) {
                                        case 0:
                                            yabVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            yabVar2.invalidate();
                                            break;
                                        default:
                                            yabVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            yabVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            yabVar.H.start();
                        }
                        if (yabVar.G != f4) {
                            ValueAnimator valueAnimator2 = yabVar.I;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            final byte b3 = 1;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(yabVar.G, f4);
                            yabVar.I = ofFloat2;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: xab
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                    byte b32 = b3;
                                    yab yabVar2 = yabVar;
                                    yabVar2.getClass();
                                    switch (b32) {
                                        case 0:
                                            yabVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            yabVar2.invalidate();
                                            break;
                                        default:
                                            yabVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            yabVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            yabVar.I.start();
                        }
                    }
                    uub.X(nsbVar2.getTextView(), wtb.G6, null);
                    yabVar.requestLayout();
                    break;
                } else if (i3 == 3) {
                    fj5 fj5Var = (fj5) view;
                    fj5Var.setText(((t71) arrayList.get(i)).d);
                    ((t71) arrayList.get(i)).getClass();
                    fj5Var.setTopMargin(15);
                    ((t71) arrayList.get(i)).getClass();
                    fj5Var.setBottomMargin(0);
                    break;
                } else if (i3 == 7) {
                    pqb pqbVar2 = (pqb) view;
                    u61 u61Var = x71Var.getMessagesController().i4;
                    int i4 = t71Var.c;
                    int size = u61Var.d(((t71) arrayList.get(i)).c).size();
                    String G = size > 0 ? of6.G(size, "ExceptionShort", Integer.valueOf(size)) : null;
                    String f5 = u61.f(u61Var.c(i4));
                    if (((t71) arrayList.get(i)).c == 0) {
                        pqbVar = pqbVar2;
                        pqbVar.r(of6.M0(2131746469, null), f5, true, R.drawable.msg_filled_menu_users, -11565578, -13276952, true);
                    } else {
                        pqbVar = pqbVar2;
                        if (((t71) arrayList.get(i)).c == 1) {
                            pqbVar.r(of6.M0(2131749203, null), f5, true, R.drawable.msg_filled_menu_groups, -11154873, -14175180, true);
                        } else if (((t71) arrayList.get(i)).c == 2) {
                            pqbVar.r(of6.M0(2131752623, null), f5, true, R.drawable.msg_filled_menu_channels, -1007845, -1996271, true);
                        } else if (((t71) arrayList.get(i)).c == 3) {
                            pqbVar.r(of6.M0(2131752619, null), f5, false, R.drawable.msg_filled_stories, -765355, -2148011, false);
                        }
                    }
                    pqbVar.setSubtitle(G);
                    break;
                } else {
                    switch (i3) {
                        case 9:
                            x71Var.y0();
                            break;
                        case 10:
                            l71 l71Var = x71Var.Y;
                            if (l71Var != null && !x71Var.L) {
                                long j6 = x71Var.H;
                                boolean z2 = j6 > 0;
                                long j7 = x71Var.I;
                                l71Var.b(j7 <= 0 ? 0.0f : j6 / j7, (x71Var.J <= 0 || j7 <= 0) ? 0.0f : (j7 - r9) / j7, z2);
                                break;
                            }
                            break;
                        case 11:
                            ii2 ii2Var = (ii2) view;
                            int i5 = t71Var.f;
                            boolean o0 = i5 < 0 ? x71Var.o0() : x71Var.d[i5];
                            String str = t71Var.d;
                            int[] iArr = x71Var.V;
                            int i6 = t71Var.f;
                            if (i6 < 0) {
                                i6 = 9;
                            }
                            int i7 = iArr[i6];
                            SpannableString spannableString = new SpannableString(i7 <= 0 ? String.format("<%.1f%%", Float.valueOf(1.0f)) : String.format("%d%%", Integer.valueOf(i7)));
                            spannableString.setSpan(new RelativeSizeSpan(0.834f), 0, spannableString.length(), 33);
                            spannableString.setSpan(new ydc(ol.o()), 0, spannableString.length(), 33);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                            spannableStringBuilder.append((CharSequence) "  ");
                            spannableStringBuilder.append((CharSequence) spannableString);
                            ii2Var.e(spannableStringBuilder, ol.j0(t71Var.g, false, false), o0, t71Var.f >= 0 ? !t71Var.j : !x71Var.M, false);
                            int i8 = t71Var.h;
                            int i9 = wtb.k7;
                            di2 di2Var = ii2Var.r;
                            if (di2Var != null) {
                                di2Var.b(i8, i8, i9);
                            }
                            ii2Var.setCollapsed(t71Var.f < 0 ? Boolean.valueOf(x71Var.M) : null);
                            if (t71Var.f == -1) {
                                ii2Var.d(new k1(this, (byte) 28), new t(this, ii2Var, (byte) 27));
                            } else {
                                ii2Var.d(null, null);
                            }
                            ii2Var.setPad(t71Var.i ? 1 : 0);
                            break;
                    }
                }
                break;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList2.size()) {
                    nu7 nu7Var = (nu7) arrayList2.get(i);
                    int i10 = i + 1;
                    boolean z3 = i10 < arrayList2.size() && ((nu7) arrayList2.get(i10)).a != 4;
                    int i11 = od9Var.f;
                    View view3 = od9Var.a;
                    switch (i11) {
                        case 0:
                            ((fj5) view3).setText(nu7Var.e);
                            break;
                        case 1:
                            ((tqb) view3).f(String.valueOf(nu7Var.e), nu7Var.i, z3);
                            break;
                        case 2:
                            ((ugc) view3).f(nu7Var.g, null, z3);
                            break;
                        case 3:
                            ((vqb) view3).b(nu7Var.h, String.valueOf(nu7Var.e), z3);
                            break;
                        case 4:
                            frb frbVar = (frb) view3;
                            if (nu7Var.e != null) {
                                frbVar.setFixedSize(0);
                                frbVar.setText(nu7Var.e);
                                break;
                            } else {
                                frbVar.setFixedSize(12);
                                frbVar.setText(null);
                                break;
                            }
                        case 5:
                            ((nsb) view3).c(nu7Var.e, nu7Var.f, false, z3);
                            break;
                        case 6:
                            pt7 pt7Var = (pt7) view3;
                            pt7Var.setDrawLine(true);
                            pt7Var.setChecked(nu7Var.i);
                            pt7Var.b(nu7Var.e, nu7Var.f, nu7Var.d, nu7Var.i, 0, false, z3, true);
                            break;
                        case 7:
                            pqb pqbVar3 = (pqb) view3;
                            if (nu7Var.d != 0) {
                                pqbVar3.g(wtb.v6, wtb.u6);
                                pqbVar3.o(nu7Var.d, String.valueOf(nu7Var.e), z3);
                                break;
                            } else {
                                pqbVar3.g(-1, wtb.p7);
                                pqbVar3.k(String.valueOf(nu7Var.e), z3);
                                break;
                            }
                        case 8:
                            mu7 mu7Var = (mu7) view3;
                            mu7Var.g(wtb.v6, wtb.u6);
                            String str2 = nu7Var.e;
                            np8.t(mu7Var.a0.animate().rotation(nu7Var.d == 1 ? 0.0f : 180.0f), j63.h, 340L);
                            mu7Var.k(str2, z3);
                            break;
                    }
                }
                break;
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        rtb rtbVar;
        FrameLayout pt7Var;
        byte b = this.d;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                x71 x71Var = (x71) eVar;
                if (i != 0) {
                    switch (i) {
                        case 2:
                            yab yabVar = new yab(context);
                            Paint paint = new Paint(1);
                            yabVar.a = paint;
                            Paint paint2 = new Paint(1);
                            Paint paint3 = new Paint(1);
                            yabVar.b = paint3;
                            Paint paint4 = new Paint(1);
                            yabVar.c = paint4;
                            yabVar.d = new Paint();
                            gf1 gf1Var = new gf1(ds7.w3, ds7.d4);
                            yabVar.M = gf1Var;
                            yabVar.setWillNotDraw(false);
                            gf1Var.k = false;
                            paint.setStrokeWidth(ol.M(6.0f));
                            paint2.setStrokeWidth(ol.M(6.0f));
                            paint3.setStrokeWidth(ol.M(6.0f));
                            paint4.setStrokeWidth(ol.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            xv8 xv8Var = new xv8((byte) 11, context, yabVar);
                            yabVar.f = xv8Var;
                            yabVar.addView(xv8Var, sye.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            yabVar.addView(linearLayout, sye.c(-2.0f, -1));
                            rw8 rw8Var = new rw8(context, (byte) 14);
                            linearLayout.addView(rw8Var, sye.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            yabVar.w = textView;
                            int i2 = wtb.y6;
                            uub.X(textView, i2, null);
                            String M0 = of6.M0(2131752616, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                pk4 pk4Var = new pk4(textView);
                                yabVar.J = pk4Var;
                                pk4Var.M(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            yabVar.h = textView2;
                            textView2.setCompoundDrawablePadding(ol.M(6.0f));
                            uub.X(textView2, i2, null);
                            TextView textView3 = new TextView(context);
                            yabVar.n = textView3;
                            textView3.setCompoundDrawablePadding(ol.M(6.0f));
                            uub.X(textView3, i2, null);
                            TextView textView4 = new TextView(context);
                            yabVar.r = textView4;
                            textView4.setCompoundDrawablePadding(ol.M(6.0f));
                            uub.X(textView4, i2, null);
                            TextView textView5 = new TextView(context);
                            yabVar.s = textView5;
                            textView5.setCompoundDrawablePadding(ol.M(6.0f));
                            uub.X(textView5, i2, null);
                            yabVar.y = wtb.w0(null, wtb.Mj, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(wtb.K(ol.M(10.0f), yabVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(ol.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(wtb.K(ol.M(10.0f), lo2.o(yabVar.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(ol.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(wtb.K(ol.M(10.0f), lo2.o(yabVar.y, ds7.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(ol.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(wtb.K(ol.M(10.0f), yabVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(ol.M(6.0f));
                            rw8Var.addView(textView, sye.c(-2.0f, -2));
                            rw8Var.addView(textView3, sye.c(-2.0f, -2));
                            rw8Var.addView(textView2, sye.c(-2.0f, -2));
                            rw8Var.addView(textView5, sye.c(-2.0f, -2));
                            rw8Var.addView(textView4, sye.c(-2.0f, -2));
                            View view3 = new View(yabVar.getContext());
                            yabVar.x = view3;
                            linearLayout.addView(view3, sye.t(-1, -2, 0, 21, 0, 0, 0));
                            view3.getLayoutParams().height = 1;
                            uub.h(wtb.d7, null, view3);
                            nsb nsbVar = new nsb(yabVar.getContext());
                            yabVar.E = nsbVar;
                            linearLayout.addView(nsbVar, sye.o(-1, -2));
                            view = yabVar;
                            break;
                        case 3:
                            view = new fj5(context);
                            break;
                        case 4:
                            rsa rsaVar = new rsa(context, null);
                            rsaVar.setCallback(new on0((byte) 15));
                            int i3 = lka.E;
                            rsaVar.b(i3 == 3 ? 0 : i3 + 1, null, of6.G(3, "Days", new Object[0]), of6.G(1, "Weeks", new Object[0]), of6.G(1, "Months", new Object[0]), of6.M0(2131748805, null));
                            view = rsaVar;
                            break;
                        case 5:
                            view = new w71(x71Var.getParentActivity(), x71Var.getResourceProvider());
                            break;
                        case 6:
                            kn4 kn4Var = new kn4(x71Var.getParentActivity(), null);
                            kn4Var.setIsSingleCell(true);
                            kn4Var.setItemsCount(3);
                            kn4Var.setIgnoreHeightCheck(true);
                            kn4Var.setViewType(25);
                            view = kn4Var;
                            break;
                        case 7:
                            view = new pqb(context);
                            break;
                        case 8:
                            mqa mqaVar = x71Var.c0;
                            mqaVar.getClass();
                            View xv8Var2 = new xv8((byte) 8, context, mqaVar);
                            xv8Var2.setTag(-33024);
                            xv8Var2.setLayoutParams(new ad9(-1, -1));
                            view2 = xv8Var2;
                            view = view2;
                            break;
                        case 9:
                            u71 u71Var = new u71(this, context);
                            x71Var.X = u71Var;
                            u71Var.setTag(-33024);
                            view2 = u71Var;
                            view = view2;
                            break;
                        case 10:
                            l71 l71Var = new l71(x71Var, context);
                            x71Var.Y = l71Var;
                            l71Var.setTag(-33024);
                            view = l71Var;
                            break;
                        case 11:
                            view2 = new ii2(this.e, 4, 21, false, x71Var.getResourceProvider());
                            view = view2;
                            break;
                        case 12:
                            kn4 kn4Var2 = new kn4(x71Var.getParentActivity(), null);
                            kn4Var2.setIsSingleCell(true);
                            kn4Var2.setItemsCount(1);
                            kn4Var2.setIgnoreHeightCheck(true);
                            kn4Var2.setViewType(26);
                            view = kn4Var2;
                            break;
                        case 13:
                            p71 p71Var = new p71(x71Var, context);
                            x71Var.Z = p71Var;
                            view = p71Var;
                            break;
                        case 14:
                            rsa rsaVar2 = new rsa(context, null);
                            float f = ((int) ((x71Var.I / 1024) / 1024)) / 1000.0f;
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
                                    strArr[i4] = of6.M0(2131747920, null);
                                } else {
                                    strArr[i4] = String.format("%d GB", arrayList.get(i4));
                                }
                            }
                            rsaVar2.setCallback(new ah0(arrayList, (byte) 24));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(lka.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            rsaVar2.b(indexOf2, null, strArr);
                            view = rsaVar2;
                            break;
                        default:
                            view = new frb(context);
                            break;
                    }
                } else {
                    view = new nsb(context);
                }
                return new vb9(view);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        pt7Var = new fj5(context);
                        break;
                    case 1:
                        pt7Var = new tqb(context);
                        break;
                    case 2:
                        pt7Var = new ugc(context, 6, 0, false);
                        break;
                    case 3:
                        pt7Var = new vqb(context, null);
                        break;
                    case 4:
                        pt7Var = new frb(context);
                        break;
                    case 5:
                        pt7Var = new nsb(context);
                        break;
                    case 6:
                        rtbVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        pt7Var = new pt7(this.e, 21, 64, true, rtbVar);
                        break;
                    case 7:
                    default:
                        pt7Var = new pqb(context);
                        break;
                    case 8:
                        mu7 mu7Var = new mu7(context);
                        ImageView imageView = new ImageView(context);
                        mu7Var.a0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        uub.s(imageView, wtb.v6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(R.drawable.msg_expand);
                        mu7Var.addView(imageView, sye.d(24, 24.0f, (of6.a0 ? 3 : 5) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        pt7Var = mu7Var;
                        break;
                }
                return new vb9(pt7Var);
        }
    }

    @Override // rc9
    public final void y(od9 od9Var) {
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
                    int b = od9Var.b();
                    View view = od9Var.a;
                    nu7 nu7Var = (b < 0 || b >= arrayList3.size()) ? null : (nu7) arrayList3.get(b);
                    if (nu7Var == null || nu7Var.c != 102) {
                        int i2 = od9Var.f;
                        if (i2 == 0) {
                            ((fj5) view).a(null, v);
                            break;
                        } else if (i2 == 1) {
                            ((tqb) view).e(null, v);
                            break;
                        } else if (i2 == 3) {
                            ((vqb) view).a(null, v);
                            break;
                        } else if (i2 == 5) {
                            ((nsb) view).a(null, v);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
