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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class y61 extends ka {
    public final /* synthetic */ byte d;
    public final Context e;
    public final /* synthetic */ e f;

    public /* synthetic */ y61(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i;
        switch (this.d) {
            case 0:
                long b = na9Var.b();
                a71 a71Var = (a71) this.f;
                if (b == a71Var.K || (((i = na9Var.f) == 2 && a71Var.H > 0 && !a71Var.L) || i == 5 || i == 7 || i == 11)) {
                    break;
                }
                break;
            default:
                int i2 = na9Var.f;
                if (i2 != 0 && i2 != 4) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // r99
    public final int b() {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((a71) eVar).g0.size();
            default:
                return ((NotificationsCustomSettingsActivity) eVar).J.size();
        }
    }

    @Override // r99
    public final int d(int i) {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((w61) ((a71) eVar).g0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i < 0 || i >= arrayList.size()) {
                    return 5;
                }
                return ((lr7) arrayList.get(i)).a;
        }
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        int i2;
        hnb hnbVar;
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                a71 a71Var = (a71) eVar;
                ArrayList arrayList = a71Var.g0;
                w61 w61Var = (w61) arrayList.get(i);
                int i3 = na9Var.f;
                View view = na9Var.a;
                if (i3 == 0) {
                    gpb gpbVar = (gpb) view;
                    if (i == a71Var.K) {
                        gpbVar.c(sc6.M0(2131748180, null), null, false, false);
                        break;
                    }
                } else if (i3 == 1) {
                    ((xnb) view).setText(gl.T2(w61Var.e));
                    break;
                } else if (i3 == 2) {
                    final u7b u7bVar = (u7b) view;
                    boolean z = a71Var.L;
                    long j = a71Var.e;
                    long j2 = a71Var.H;
                    long j3 = a71Var.J;
                    long j4 = a71Var.I;
                    si4 si4Var = u7bVar.J;
                    View view2 = u7bVar.x;
                    TextView textView = u7bVar.n;
                    TextView textView2 = u7bVar.h;
                    TextView textView3 = u7bVar.w;
                    gpb gpbVar2 = u7bVar.E;
                    u7bVar.e = z;
                    TextView textView4 = u7bVar.r;
                    textView4.setText(sc6.a0("TotalDeviceFreeSize", null, 2131743620, gl.j0(j3, false, false)));
                    TextView textView5 = u7bVar.s;
                    long j5 = j4 - j3;
                    textView5.setText(sc6.a0("TotalDeviceSize", null, 2131743619, gl.j0(j5, false, false)));
                    if (z) {
                        textView3.setVisibility(0);
                        textView2.setVisibility(8);
                        textView4.setVisibility(8);
                        textView5.setVisibility(8);
                        textView.setVisibility(8);
                        view2.setVisibility(8);
                        gpbVar2.setVisibility(8);
                        u7bVar.F = 0.0f;
                        u7bVar.G = 0.0f;
                        if (si4Var != null) {
                            si4Var.c(textView3);
                        }
                    } else {
                        if (si4Var != null) {
                            si4Var.F(textView3);
                        }
                        textView3.setVisibility(8);
                        if (j2 > 0) {
                            i2 = 0;
                            view2.setVisibility(0);
                            gpbVar2.setVisibility(0);
                            textView2.setVisibility(0);
                            textView.setVisibility(8);
                            gpbVar2.c(sc6.M0(2131752004, null), gl.j0(j2, false, false), false, true);
                            textView2.setText(sc6.a0("TelegramCacheSize", null, 2131743891, gl.j0(j2 + j, false, false)));
                        } else {
                            i2 = 0;
                            textView2.setVisibility(8);
                            textView.setVisibility(0);
                            textView.setText(sc6.a0("LocalDatabaseSize", null, 2131748515, gl.j0(j, false, false)));
                            view2.setVisibility(8);
                            gpbVar2.setVisibility(8);
                        }
                        textView4.setVisibility(i2);
                        textView5.setVisibility(i2);
                        float f = j2 + j;
                        float f2 = j4;
                        float f3 = f / f2;
                        float f4 = j5 / f2;
                        if (u7bVar.F != f3) {
                            ValueAnimator valueAnimator = u7bVar.H;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            final byte b2 = 0;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(u7bVar.F, f3);
                            u7bVar.H = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: t7b
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    byte b3 = b2;
                                    u7b u7bVar2 = u7bVar;
                                    u7bVar2.getClass();
                                    switch (b3) {
                                        case 0:
                                            u7bVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            u7bVar2.invalidate();
                                            break;
                                        default:
                                            u7bVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            u7bVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            u7bVar.H.start();
                        }
                        if (u7bVar.G != f4) {
                            ValueAnimator valueAnimator2 = u7bVar.I;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            final byte b3 = 1;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(u7bVar.G, f4);
                            u7bVar.I = ofFloat2;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: t7b
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                    byte b32 = b3;
                                    u7b u7bVar2 = u7bVar;
                                    u7bVar2.getClass();
                                    switch (b32) {
                                        case 0:
                                            u7bVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            u7bVar2.invalidate();
                                            break;
                                        default:
                                            u7bVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            u7bVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            u7bVar.I.start();
                        }
                    }
                    nrb.X(gpbVar2.getTextView(), pqb.G6, null);
                    u7bVar.requestLayout();
                    break;
                } else if (i3 == 3) {
                    kg5 kg5Var = (kg5) view;
                    kg5Var.setText(((w61) arrayList.get(i)).d);
                    ((w61) arrayList.get(i)).getClass();
                    kg5Var.setTopMargin(15);
                    ((w61) arrayList.get(i)).getClass();
                    kg5Var.setBottomMargin(0);
                    break;
                } else if (i3 == 7) {
                    hnb hnbVar2 = (hnb) view;
                    x51 x51Var = a71Var.getMessagesController().i4;
                    int i4 = w61Var.c;
                    int size = x51Var.d(((w61) arrayList.get(i)).c).size();
                    String G = size > 0 ? sc6.G(size, "ExceptionShort", Integer.valueOf(size)) : null;
                    String f5 = x51.f(x51Var.c(i4));
                    if (((w61) arrayList.get(i)).c == 0) {
                        hnbVar = hnbVar2;
                        hnbVar.r(sc6.M0(2131746474, null), f5, true, R.drawable.msg_filled_menu_users, -11565578, -13276952, true);
                    } else {
                        hnbVar = hnbVar2;
                        if (((w61) arrayList.get(i)).c == 1) {
                            hnbVar.r(sc6.M0(2131749203, null), f5, true, R.drawable.msg_filled_menu_groups, -11154873, -14175180, true);
                        } else if (((w61) arrayList.get(i)).c == 2) {
                            hnbVar.r(sc6.M0(2131752623, null), f5, true, R.drawable.msg_filled_menu_channels, -1007845, -1996271, true);
                        } else if (((w61) arrayList.get(i)).c == 3) {
                            hnbVar.r(sc6.M0(2131752619, null), f5, false, R.drawable.msg_filled_stories, -765355, -2148011, false);
                        }
                    }
                    hnbVar.setSubtitle(G);
                    break;
                } else {
                    switch (i3) {
                        case 9:
                            a71Var.x0();
                            break;
                        case 10:
                            o61 o61Var = a71Var.Y;
                            if (o61Var != null && !a71Var.L) {
                                long j6 = a71Var.H;
                                boolean z2 = j6 > 0;
                                long j7 = a71Var.I;
                                o61Var.b(j7 <= 0 ? 0.0f : j6 / j7, (a71Var.J <= 0 || j7 <= 0) ? 0.0f : (j7 - r9) / j7, z2);
                                break;
                            }
                            break;
                        case 11:
                            bh2 bh2Var = (bh2) view;
                            int i5 = w61Var.f;
                            boolean m0 = i5 < 0 ? a71Var.m0() : a71Var.d[i5];
                            String str = w61Var.d;
                            int[] iArr = a71Var.V;
                            int i6 = w61Var.f;
                            if (i6 < 0) {
                                i6 = 9;
                            }
                            int i7 = iArr[i6];
                            SpannableString spannableString = new SpannableString(i7 <= 0 ? String.format("<%.1f%%", Float.valueOf(1.0f)) : String.format("%d%%", Integer.valueOf(i7)));
                            spannableString.setSpan(new RelativeSizeSpan(0.834f), 0, spannableString.length(), 33);
                            spannableString.setSpan(new qac(gl.o()), 0, spannableString.length(), 33);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                            spannableStringBuilder.append((CharSequence) "  ");
                            spannableStringBuilder.append((CharSequence) spannableString);
                            bh2Var.e(spannableStringBuilder, gl.j0(w61Var.g, false, false), m0, w61Var.f >= 0 ? !w61Var.j : !a71Var.M, false);
                            int i8 = w61Var.h;
                            int i9 = pqb.k7;
                            xg2 xg2Var = bh2Var.r;
                            if (xg2Var != null) {
                                xg2Var.b(i8, i8, i9);
                            }
                            bh2Var.setCollapsed(w61Var.f < 0 ? Boolean.valueOf(a71Var.M) : null);
                            if (w61Var.f == -1) {
                                bh2Var.d(new k1(this, (byte) 28), new t(this, bh2Var, (byte) 27));
                            } else {
                                bh2Var.d(null, null);
                            }
                            bh2Var.setPad(w61Var.i ? 1 : 0);
                            break;
                    }
                }
                break;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList2.size()) {
                    lr7 lr7Var = (lr7) arrayList2.get(i);
                    int i10 = i + 1;
                    boolean z3 = i10 < arrayList2.size() && ((lr7) arrayList2.get(i10)).a != 4;
                    int i11 = na9Var.f;
                    View view3 = na9Var.a;
                    switch (i11) {
                        case 0:
                            ((kg5) view3).setText(lr7Var.e);
                            break;
                        case 1:
                            ((lnb) view3).f(String.valueOf(lr7Var.e), lr7Var.i, z3);
                            break;
                        case 2:
                            ((mdc) view3).f(lr7Var.g, null, z3);
                            break;
                        case 3:
                            ((nnb) view3).b(lr7Var.h, String.valueOf(lr7Var.e), z3);
                            break;
                        case 4:
                            xnb xnbVar = (xnb) view3;
                            if (lr7Var.e != null) {
                                xnbVar.setFixedSize(0);
                                xnbVar.setText(lr7Var.e);
                                break;
                            } else {
                                xnbVar.setFixedSize(12);
                                xnbVar.setText(null);
                                break;
                            }
                        case 5:
                            ((gpb) view3).c(lr7Var.e, lr7Var.f, false, z3);
                            break;
                        case 6:
                            pq7 pq7Var = (pq7) view3;
                            pq7Var.setDrawLine(true);
                            pq7Var.setChecked(lr7Var.i);
                            pq7Var.b(lr7Var.e, lr7Var.f, lr7Var.d, lr7Var.i, 0, false, z3, true);
                            break;
                        case 7:
                            hnb hnbVar3 = (hnb) view3;
                            if (lr7Var.d != 0) {
                                hnbVar3.g(pqb.v6, pqb.u6);
                                hnbVar3.o(lr7Var.d, String.valueOf(lr7Var.e), z3);
                                break;
                            } else {
                                hnbVar3.g(-1, pqb.p7);
                                hnbVar3.k(String.valueOf(lr7Var.e), z3);
                                break;
                            }
                        case 8:
                            kr7 kr7Var = (kr7) view3;
                            kr7Var.g(pqb.v6, pqb.u6);
                            String str2 = lr7Var.e;
                            km8.t(kr7Var.a0.animate().rotation(lr7Var.d == 1 ? 0.0f : 180.0f), t43.h, 340L);
                            kr7Var.k(str2, z3);
                            break;
                    }
                }
                break;
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        kqb kqbVar;
        FrameLayout pq7Var;
        byte b = this.d;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                a71 a71Var = (a71) eVar;
                if (i != 0) {
                    switch (i) {
                        case 2:
                            u7b u7bVar = new u7b(context);
                            Paint paint = new Paint(1);
                            u7bVar.a = paint;
                            Paint paint2 = new Paint(1);
                            Paint paint3 = new Paint(1);
                            u7bVar.b = paint3;
                            Paint paint4 = new Paint(1);
                            u7bVar.c = paint4;
                            u7bVar.d = new Paint();
                            he1 he1Var = new he1(ep7.w3, ep7.d4);
                            u7bVar.M = he1Var;
                            u7bVar.setWillNotDraw(false);
                            he1Var.k = false;
                            paint.setStrokeWidth(gl.M(6.0f));
                            paint2.setStrokeWidth(gl.M(6.0f));
                            paint3.setStrokeWidth(gl.M(6.0f));
                            paint4.setStrokeWidth(gl.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            vs8 vs8Var = new vs8((byte) 12, context, u7bVar);
                            u7bVar.f = vs8Var;
                            u7bVar.addView(vs8Var, que.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            u7bVar.addView(linearLayout, que.c(-2.0f, -1));
                            ot8 ot8Var = new ot8(context, (byte) 14);
                            linearLayout.addView(ot8Var, que.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            u7bVar.w = textView;
                            int i2 = pqb.y6;
                            nrb.X(textView, i2, null);
                            String M0 = sc6.M0(2131752616, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                si4 si4Var = new si4(textView);
                                u7bVar.J = si4Var;
                                si4Var.M(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            u7bVar.h = textView2;
                            textView2.setCompoundDrawablePadding(gl.M(6.0f));
                            nrb.X(textView2, i2, null);
                            TextView textView3 = new TextView(context);
                            u7bVar.n = textView3;
                            textView3.setCompoundDrawablePadding(gl.M(6.0f));
                            nrb.X(textView3, i2, null);
                            TextView textView4 = new TextView(context);
                            u7bVar.r = textView4;
                            textView4.setCompoundDrawablePadding(gl.M(6.0f));
                            nrb.X(textView4, i2, null);
                            TextView textView5 = new TextView(context);
                            u7bVar.s = textView5;
                            textView5.setCompoundDrawablePadding(gl.M(6.0f));
                            nrb.X(textView5, i2, null);
                            u7bVar.y = pqb.w0(null, pqb.Mj, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(pqb.K(gl.M(10.0f), u7bVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(gl.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(pqb.K(gl.M(10.0f), en2.o(u7bVar.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(gl.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(pqb.K(gl.M(10.0f), en2.o(u7bVar.y, ep7.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(gl.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(pqb.K(gl.M(10.0f), u7bVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(gl.M(6.0f));
                            ot8Var.addView(textView, que.c(-2.0f, -2));
                            ot8Var.addView(textView3, que.c(-2.0f, -2));
                            ot8Var.addView(textView2, que.c(-2.0f, -2));
                            ot8Var.addView(textView5, que.c(-2.0f, -2));
                            ot8Var.addView(textView4, que.c(-2.0f, -2));
                            View view3 = new View(u7bVar.getContext());
                            u7bVar.x = view3;
                            linearLayout.addView(view3, que.t(-1, -2, 0, 21, 0, 0, 0));
                            view3.getLayoutParams().height = 1;
                            nrb.h(pqb.d7, null, view3);
                            gpb gpbVar = new gpb(u7bVar.getContext());
                            u7bVar.E = gpbVar;
                            linearLayout.addView(gpbVar, que.o(-1, -2));
                            view = u7bVar;
                            break;
                        case 3:
                            view = new kg5(context);
                            break;
                        case 4:
                            mpa mpaVar = new mpa(context, null);
                            mpaVar.setCallback(new rm0((byte) 15));
                            int i3 = kha.F;
                            mpaVar.b(i3 == 3 ? 0 : i3 + 1, null, sc6.G(3, "Days", new Object[0]), sc6.G(1, "Weeks", new Object[0]), sc6.G(1, "Months", new Object[0]), sc6.M0(2131748805, null));
                            view = mpaVar;
                            break;
                        case 5:
                            view = new z61(a71Var.getParentActivity(), a71Var.getResourceProvider());
                            break;
                        case 6:
                            pl4 pl4Var = new pl4(a71Var.getParentActivity(), null);
                            pl4Var.setIsSingleCell(true);
                            pl4Var.setItemsCount(3);
                            pl4Var.setIgnoreHeightCheck(true);
                            pl4Var.setViewType(25);
                            view = pl4Var;
                            break;
                        case 7:
                            view = new hnb(context);
                            break;
                        case 8:
                            ina inaVar = a71Var.c0;
                            inaVar.getClass();
                            View vs8Var2 = new vs8((byte) 8, context, inaVar);
                            vs8Var2.setTag(-33024);
                            vs8Var2.setLayoutParams(new z99(-1, -1));
                            view2 = vs8Var2;
                            view = view2;
                            break;
                        case 9:
                            x61 x61Var = new x61(this, context);
                            a71Var.X = x61Var;
                            x61Var.setTag(-33024);
                            view2 = x61Var;
                            view = view2;
                            break;
                        case 10:
                            o61 o61Var = new o61(a71Var, context);
                            a71Var.Y = o61Var;
                            o61Var.setTag(-33024);
                            view = o61Var;
                            break;
                        case 11:
                            view2 = new bh2(this.e, 4, 21, false, a71Var.getResourceProvider());
                            view = view2;
                            break;
                        case 12:
                            pl4 pl4Var2 = new pl4(a71Var.getParentActivity(), null);
                            pl4Var2.setIsSingleCell(true);
                            pl4Var2.setItemsCount(1);
                            pl4Var2.setIgnoreHeightCheck(true);
                            pl4Var2.setViewType(26);
                            view = pl4Var2;
                            break;
                        case 13:
                            s61 s61Var = new s61(a71Var, context);
                            a71Var.Z = s61Var;
                            view = s61Var;
                            break;
                        case 14:
                            mpa mpaVar2 = new mpa(context, null);
                            float f = ((int) ((a71Var.I / 1024) / 1024)) / 1000.0f;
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
                                    strArr[i4] = sc6.M0(2131747925, null);
                                } else {
                                    strArr[i4] = String.format("%d GB", arrayList.get(i4));
                                }
                            }
                            mpaVar2.setCallback(new tg0(arrayList, (byte) 23));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(kha.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            mpaVar2.b(indexOf2, null, strArr);
                            view = mpaVar2;
                            break;
                        default:
                            view = new xnb(context);
                            break;
                    }
                } else {
                    view = new gpb(context);
                }
                return new v89(view);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        pq7Var = new kg5(context);
                        break;
                    case 1:
                        pq7Var = new lnb(context);
                        break;
                    case 2:
                        pq7Var = new mdc(context, 6, 0, false);
                        break;
                    case 3:
                        pq7Var = new nnb(context, null);
                        break;
                    case 4:
                        pq7Var = new xnb(context);
                        break;
                    case 5:
                        pq7Var = new gpb(context);
                        break;
                    case 6:
                        kqbVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        pq7Var = new pq7(this.e, 21, 64, true, kqbVar);
                        break;
                    case 7:
                    default:
                        pq7Var = new hnb(context);
                        break;
                    case 8:
                        kr7 kr7Var = new kr7(context);
                        ImageView imageView = new ImageView(context);
                        kr7Var.a0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        nrb.s(imageView, pqb.v6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(R.drawable.msg_expand);
                        kr7Var.addView(imageView, que.d(24, 24.0f, (sc6.a0 ? 3 : 5) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        pq7Var = kr7Var;
                        break;
                }
                return new v89(pq7Var);
        }
    }

    @Override // r99
    public final void y(na9 na9Var) {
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
                    int b = na9Var.b();
                    View view = na9Var.a;
                    lr7 lr7Var = (b < 0 || b >= arrayList3.size()) ? null : (lr7) arrayList3.get(b);
                    if (lr7Var == null || lr7Var.c != 102) {
                        int i2 = na9Var.f;
                        if (i2 == 0) {
                            ((kg5) view).a(null, v);
                            break;
                        } else if (i2 == 1) {
                            ((lnb) view).e(null, v);
                            break;
                        } else if (i2 == 3) {
                            ((nnb) view).a(null, v);
                            break;
                        } else if (i2 == 5) {
                            ((gpb) view).a(null, v);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
