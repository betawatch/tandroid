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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class v91 extends oa {
    public final /* synthetic */ byte d;
    public final Context e;
    public final /* synthetic */ e f;

    public /* synthetic */ v91(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i;
        switch (this.d) {
            case 0:
                long b = pp9Var.b();
                x91 x91Var = (x91) this.f;
                if (b == x91Var.N || (((i = pp9Var.f) == 2 && x91Var.K > 0 && !x91Var.O) || i == 5 || i == 7 || i == 11)) {
                    break;
                }
                break;
            default:
                int i2 = pp9Var.f;
                if (i2 != 0 && i2 != 4) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // to9
    public final int b() {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((x91) eVar).j0.size();
            default:
                return ((NotificationsCustomSettingsActivity) eVar).M.size();
        }
    }

    @Override // to9
    public final int d(int i) {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((s91) ((x91) eVar).j0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i < 0 || i >= arrayList.size()) {
                    return 5;
                }
                return ((l58) arrayList.get(i)).a;
        }
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        int i2;
        hod hodVar;
        byte b = this.d;
        e eVar = this.f;
        byte b2 = 0;
        switch (b) {
            case 0:
                x91 x91Var = (x91) eVar;
                ArrayList arrayList = x91Var.j0;
                s91 s91Var = (s91) arrayList.get(i);
                int i3 = pp9Var.f;
                View view = pp9Var.a;
                if (i3 == 0) {
                    fqd fqdVar = (fqd) view;
                    if (i == x91Var.N) {
                        fqdVar.c(qo6.M0(2131748068, null), null, false, false);
                        break;
                    }
                } else if (i3 == 1) {
                    ((xod) view).setText(an.X2(s91Var.e));
                    break;
                } else if (i3 == 2) {
                    final oob oobVar = (oob) view;
                    boolean z = x91Var.O;
                    long j = x91Var.e;
                    long j2 = x91Var.K;
                    long j3 = x91Var.M;
                    long j4 = x91Var.L;
                    mq4 mq4Var = oobVar.M;
                    View view2 = oobVar.x;
                    TextView textView = oobVar.n;
                    TextView textView2 = oobVar.h;
                    TextView textView3 = oobVar.w;
                    fqd fqdVar2 = oobVar.H;
                    oobVar.e = z;
                    TextView textView4 = oobVar.r;
                    textView4.setText(qo6.a0("TotalDeviceFreeSize", null, 2131743422, an.j0(j3, false, false)));
                    TextView textView5 = oobVar.s;
                    long j5 = j4 - j3;
                    textView5.setText(qo6.a0("TotalDeviceSize", null, 2131743421, an.j0(j5, false, false)));
                    if (z) {
                        textView3.setVisibility(0);
                        textView2.setVisibility(8);
                        textView4.setVisibility(8);
                        textView5.setVisibility(8);
                        textView.setVisibility(8);
                        view2.setVisibility(8);
                        fqdVar2.setVisibility(8);
                        oobVar.I = 0.0f;
                        oobVar.J = 0.0f;
                        if (mq4Var != null) {
                            mq4Var.c(textView3);
                        }
                    } else {
                        if (mq4Var != null) {
                            mq4Var.D(textView3);
                        }
                        textView3.setVisibility(8);
                        if (j2 > 0) {
                            i2 = 0;
                            view2.setVisibility(0);
                            fqdVar2.setVisibility(0);
                            textView2.setVisibility(0);
                            textView.setVisibility(8);
                            fqdVar2.c(qo6.M0(2131751970, null), an.j0(j2, false, false), false, true);
                            textView2.setText(qo6.a0("TelegramCacheSize", null, 2131743695, an.j0(j2 + j, false, false)));
                        } else {
                            i2 = 0;
                            textView2.setVisibility(8);
                            textView.setVisibility(0);
                            textView.setText(qo6.a0("LocalDatabaseSize", null, 2131748408, an.j0(j, false, false)));
                            view2.setVisibility(8);
                            fqdVar2.setVisibility(8);
                        }
                        textView4.setVisibility(i2);
                        textView5.setVisibility(i2);
                        float f = j2 + j;
                        float f2 = j4;
                        float f3 = f / f2;
                        float f4 = j5 / f2;
                        if (oobVar.I != f3) {
                            ValueAnimator valueAnimator = oobVar.K;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            final byte b3 = 0;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(oobVar.I, f3);
                            oobVar.K = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: nob
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    byte b4 = b3;
                                    oob oobVar2 = oobVar;
                                    oobVar2.getClass();
                                    switch (b4) {
                                        case 0:
                                            oobVar2.I = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            oobVar2.invalidate();
                                            break;
                                        default:
                                            oobVar2.J = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            oobVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            oobVar.K.start();
                        }
                        if (oobVar.J != f4) {
                            ValueAnimator valueAnimator2 = oobVar.L;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            final byte b4 = 1;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(oobVar.J, f4);
                            oobVar.L = ofFloat2;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: nob
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                    byte b42 = b4;
                                    oob oobVar2 = oobVar;
                                    oobVar2.getClass();
                                    switch (b42) {
                                        case 0:
                                            oobVar2.I = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            oobVar2.invalidate();
                                            break;
                                        default:
                                            oobVar2.J = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            oobVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            oobVar.L.start();
                        }
                    }
                    qsd.X(fqdVar2.getTextView(), ord.A6, null);
                    oobVar.requestLayout();
                    break;
                } else if (i3 == 3) {
                    or5 or5Var = (or5) view;
                    or5Var.setText(((s91) arrayList.get(i)).d);
                    ((s91) arrayList.get(i)).getClass();
                    or5Var.setTopMargin(15);
                    ((s91) arrayList.get(i)).getClass();
                    or5Var.setBottomMargin(0);
                    break;
                } else if (i3 == 7) {
                    hod hodVar2 = (hod) view;
                    t81 t81Var = x91Var.getMessagesController().n4;
                    int i4 = s91Var.c;
                    int size = t81Var.d(((s91) arrayList.get(i)).c).size();
                    String G = size > 0 ? qo6.G(size, "ExceptionShort", Integer.valueOf(size)) : null;
                    String f5 = t81.f(t81Var.c(i4));
                    if (((s91) arrayList.get(i)).c == 0) {
                        hodVar = hodVar2;
                        hodVar.r(qo6.M0(2131746319, null), f5, true, R.drawable.msg_filled_menu_users, -11565578, -13276952, true);
                    } else {
                        hodVar = hodVar2;
                        if (((s91) arrayList.get(i)).c == 1) {
                            hodVar.r(qo6.M0(2131749099, null), f5, true, R.drawable.msg_filled_menu_groups, -11154873, -14175180, true);
                        } else if (((s91) arrayList.get(i)).c == 2) {
                            hodVar.r(qo6.M0(2131752593, null), f5, true, R.drawable.msg_filled_menu_channels, -1007845, -1996271, true);
                        } else if (((s91) arrayList.get(i)).c == 3) {
                            hodVar.r(qo6.M0(2131752589, null), f5, false, R.drawable.msg_filled_stories, -765355, -2148011, false);
                        }
                    }
                    hodVar.setSubtitle(G);
                    break;
                } else {
                    switch (i3) {
                        case 9:
                            x91Var.G0();
                            break;
                        case 10:
                            k91 k91Var = x91Var.b0;
                            if (k91Var != null && !x91Var.O) {
                                long j6 = x91Var.K;
                                boolean z2 = j6 > 0;
                                long j7 = x91Var.L;
                                k91Var.b(j7 <= 0 ? 0.0f : j6 / j7, (x91Var.M <= 0 || j7 <= 0) ? 0.0f : (j7 - r9) / j7, z2);
                                break;
                            }
                            break;
                        case 11:
                            al2 al2Var = (al2) view;
                            int i5 = s91Var.f;
                            boolean w0 = i5 < 0 ? x91Var.w0() : x91Var.d[i5];
                            String str = s91Var.d;
                            int[] iArr = x91Var.Y;
                            int i6 = s91Var.f;
                            if (i6 < 0) {
                                i6 = 9;
                            }
                            int i7 = iArr[i6];
                            SpannableString spannableString = new SpannableString(i7 <= 0 ? String.format("<%.1f%%", Float.valueOf(1.0f)) : String.format("%d%%", Integer.valueOf(i7)));
                            spannableString.setSpan(new RelativeSizeSpan(0.834f), 0, spannableString.length(), 33);
                            spannableString.setSpan(new ice(an.o()), 0, spannableString.length(), 33);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                            spannableStringBuilder.append((CharSequence) "  ");
                            spannableStringBuilder.append((CharSequence) spannableString);
                            al2Var.e(spannableStringBuilder, an.j0(s91Var.g, false, false), w0, s91Var.f >= 0 ? !s91Var.j : !x91Var.P, false);
                            int i8 = s91Var.h;
                            int i9 = ord.e7;
                            wk2 wk2Var = al2Var.r;
                            if (wk2Var != null) {
                                wk2Var.b(i8, i8, i9);
                            }
                            al2Var.setCollapsed(s91Var.f < 0 ? Boolean.valueOf(x91Var.P) : null);
                            if (s91Var.f == -1) {
                                al2Var.d(new t91(this, b2), new s(this, al2Var, (byte) 27));
                            } else {
                                al2Var.d(null, null);
                            }
                            al2Var.setPad(s91Var.i ? 1 : 0);
                            break;
                    }
                }
                break;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).M;
                if (i >= 0 && i < arrayList2.size()) {
                    l58 l58Var = (l58) arrayList2.get(i);
                    int i10 = i + 1;
                    boolean z3 = i10 < arrayList2.size() && ((l58) arrayList2.get(i10)).a != 4;
                    int i11 = pp9Var.f;
                    View view3 = pp9Var.a;
                    switch (i11) {
                        case 0:
                            ((or5) view3).setText(l58Var.e);
                            break;
                        case 1:
                            ((lod) view3).f(String.valueOf(l58Var.e), l58Var.i, z3);
                            break;
                        case 2:
                            ((jfe) view3).f(l58Var.g, null, z3);
                            break;
                        case 3:
                            ((nod) view3).b(l58Var.h, String.valueOf(l58Var.e), z3);
                            break;
                        case 4:
                            xod xodVar = (xod) view3;
                            if (l58Var.e != null) {
                                xodVar.setFixedSize(0);
                                xodVar.setText(l58Var.e);
                                break;
                            } else {
                                xodVar.setFixedSize(12);
                                xodVar.setText(null);
                                break;
                            }
                        case 5:
                            ((fqd) view3).c(l58Var.e, l58Var.f, false, z3);
                            break;
                        case 6:
                            p48 p48Var = (p48) view3;
                            p48Var.setDrawLine(true);
                            p48Var.setChecked(l58Var.i);
                            p48Var.b(l58Var.e, l58Var.f, l58Var.d, l58Var.i, 0, false, z3, true);
                            break;
                        case 7:
                            hod hodVar3 = (hod) view3;
                            if (l58Var.d != 0) {
                                hodVar3.g(ord.p6, ord.o6);
                                hodVar3.o(l58Var.d, String.valueOf(l58Var.e), z3);
                                break;
                            } else {
                                hodVar3.g(-1, ord.j7);
                                hodVar3.k(String.valueOf(l58Var.e), z3);
                                break;
                            }
                        case 8:
                            k58 k58Var = (k58) view3;
                            k58Var.g(ord.p6, ord.o6);
                            String str2 = l58Var.e;
                            g19.u(k58Var.e0.animate().rotation(l58Var.d == 1 ? 0.0f : 180.0f), d93.h, 340L);
                            k58Var.k(str2, z3);
                            break;
                    }
                }
                break;
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        krd krdVar;
        FrameLayout p48Var;
        byte b = this.d;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                x91 x91Var = (x91) eVar;
                if (i != 0) {
                    byte b2 = 26;
                    switch (i) {
                        case 2:
                            oob oobVar = new oob(context);
                            Paint paint = new Paint(1);
                            oobVar.a = paint;
                            Paint paint2 = new Paint(1);
                            Paint paint3 = new Paint(1);
                            oobVar.b = paint3;
                            Paint paint4 = new Paint(1);
                            oobVar.c = paint4;
                            oobVar.d = new Paint();
                            dh1 dh1Var = new dh1(e38.w3, e38.d4);
                            oobVar.P = dh1Var;
                            oobVar.setWillNotDraw(false);
                            dh1Var.k = false;
                            paint.setStrokeWidth(an.M(6.0f));
                            paint2.setStrokeWidth(an.M(6.0f));
                            paint3.setStrokeWidth(an.M(6.0f));
                            paint4.setStrokeWidth(an.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            u79 u79Var = new u79((byte) 12, context, oobVar);
                            oobVar.f = u79Var;
                            oobVar.addView(u79Var, tzg.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            oobVar.addView(linearLayout, tzg.c(-2.0f, -1));
                            k79 k79Var = new k79(context, (byte) 14);
                            linearLayout.addView(k79Var, tzg.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            oobVar.w = textView;
                            int i2 = ord.s6;
                            qsd.X(textView, i2, null);
                            String M0 = qo6.M0(2131752586, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                mq4 mq4Var = new mq4(textView);
                                oobVar.M = mq4Var;
                                mq4Var.K(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            oobVar.h = textView2;
                            textView2.setCompoundDrawablePadding(an.M(6.0f));
                            qsd.X(textView2, i2, null);
                            TextView textView3 = new TextView(context);
                            oobVar.n = textView3;
                            textView3.setCompoundDrawablePadding(an.M(6.0f));
                            qsd.X(textView3, i2, null);
                            TextView textView4 = new TextView(context);
                            oobVar.r = textView4;
                            textView4.setCompoundDrawablePadding(an.M(6.0f));
                            qsd.X(textView4, i2, null);
                            TextView textView5 = new TextView(context);
                            oobVar.s = textView5;
                            textView5.setCompoundDrawablePadding(an.M(6.0f));
                            qsd.X(textView5, i2, null);
                            oobVar.y = ord.v0(null, ord.Ej, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(ord.I(an.M(10.0f), oobVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(an.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(ord.I(an.M(10.0f), gr2.p(oobVar.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(an.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(ord.I(an.M(10.0f), gr2.p(oobVar.y, e38.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(an.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(ord.I(an.M(10.0f), oobVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(an.M(6.0f));
                            k79Var.addView(textView, tzg.c(-2.0f, -2));
                            k79Var.addView(textView3, tzg.c(-2.0f, -2));
                            k79Var.addView(textView2, tzg.c(-2.0f, -2));
                            k79Var.addView(textView5, tzg.c(-2.0f, -2));
                            k79Var.addView(textView4, tzg.c(-2.0f, -2));
                            View view3 = new View(oobVar.getContext());
                            oobVar.x = view3;
                            linearLayout.addView(view3, tzg.t(-1, -2, 0, 21, 0, 0, 0));
                            view3.getLayoutParams().height = 1;
                            qsd.h(ord.X6, null, view3);
                            fqd fqdVar = new fqd(oobVar.getContext());
                            oobVar.H = fqdVar;
                            linearLayout.addView(fqdVar, tzg.o(-1, -2));
                            view = oobVar;
                            break;
                        case 3:
                            view = new or5(context);
                            break;
                        case 4:
                            e6b e6bVar = new e6b(context, null);
                            e6bVar.setCallback(new lo0((byte) 17));
                            int i3 = pxa.E;
                            e6bVar.b(i3 == 3 ? 0 : i3 + 1, null, qo6.G(3, "Days", new Object[0]), qo6.G(1, "Weeks", new Object[0]), qo6.G(1, "Months", new Object[0]), qo6.M0(2131748701, null));
                            view = e6bVar;
                            break;
                        case 5:
                            view = new w91(x91Var.getParentActivity(), x91Var.getResourceProvider());
                            break;
                        case 6:
                            it4 it4Var = new it4(x91Var.getParentActivity(), null);
                            it4Var.setIsSingleCell(true);
                            it4Var.setItemsCount(3);
                            it4Var.setIgnoreHeightCheck(true);
                            it4Var.setViewType(25);
                            view = it4Var;
                            break;
                        case 7:
                            view = new hod(context);
                            break;
                        case 8:
                            k3b k3bVar = x91Var.f0;
                            k3bVar.getClass();
                            View u79Var2 = new u79((byte) 9, context, k3bVar);
                            u79Var2.setTag(-33024);
                            u79Var2.setLayoutParams(new bp9(-1, -1));
                            view2 = u79Var2;
                            view = view2;
                            break;
                        case 9:
                            u91 u91Var = new u91(this, context);
                            x91Var.a0 = u91Var;
                            u91Var.setTag(-33024);
                            view2 = u91Var;
                            view = view2;
                            break;
                        case 10:
                            k91 k91Var = new k91(x91Var, context);
                            x91Var.b0 = k91Var;
                            k91Var.setTag(-33024);
                            view = k91Var;
                            break;
                        case 11:
                            view = new al2(4, 21, x91Var.getResourceProvider(), this.e, false);
                            break;
                        case 12:
                            it4 it4Var2 = new it4(x91Var.getParentActivity(), null);
                            it4Var2.setIsSingleCell(true);
                            it4Var2.setItemsCount(1);
                            it4Var2.setIgnoreHeightCheck(true);
                            it4Var2.setViewType(26);
                            view = it4Var2;
                            break;
                        case 13:
                            o91 o91Var = new o91(x91Var, context);
                            x91Var.c0 = o91Var;
                            view = o91Var;
                            break;
                        case 14:
                            e6b e6bVar2 = new e6b(context, null);
                            float f = ((int) ((x91Var.L / 1024) / 1024)) / 1000.0f;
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
                                    strArr[i4] = qo6.M0(2131747771, null);
                                } else {
                                    strArr[i4] = String.format("%d GB", arrayList.get(i4));
                                }
                            }
                            e6bVar2.setCallback(new tg0(arrayList, b2));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(pxa.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            e6bVar2.b(indexOf2, null, strArr);
                            view = e6bVar2;
                            break;
                        default:
                            view = new xod(context);
                            break;
                    }
                } else {
                    view = new fqd(context);
                }
                return new yn9(view);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        p48Var = new or5(context);
                        break;
                    case 1:
                        p48Var = new lod(context);
                        break;
                    case 2:
                        p48Var = new jfe(context, 6, 0, false);
                        break;
                    case 3:
                        p48Var = new nod(context, null);
                        break;
                    case 4:
                        p48Var = new xod(context);
                        break;
                    case 5:
                        p48Var = new fqd(context);
                        break;
                    case 6:
                        krdVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        p48Var = new p48(21, 64, krdVar, this.e, true);
                        break;
                    case 7:
                    default:
                        p48Var = new hod(context);
                        break;
                    case 8:
                        k58 k58Var = new k58(context);
                        ImageView imageView = new ImageView(context);
                        k58Var.e0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        qsd.s(imageView, ord.p6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(R.drawable.msg_expand);
                        k58Var.addView(imageView, tzg.d(24, 24.0f, (qo6.a0 ? 3 : 5) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        p48Var = k58Var;
                        break;
                }
                return new yn9(p48Var);
        }
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
        boolean v;
        ArrayList arrayList;
        ArrayList arrayList2;
        switch (this.d) {
            case 1:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.f;
                ArrayList arrayList3 = notificationsCustomSettingsActivity.M;
                int i = notificationsCustomSettingsActivity.s;
                if (i == 3 || ((arrayList2 = notificationsCustomSettingsActivity.x) != null && arrayList2.isEmpty())) {
                    if (i == 3) {
                        Boolean bool = notificationsCustomSettingsActivity.n;
                        v = bool == null || bool.booleanValue() || !((arrayList = notificationsCustomSettingsActivity.x) == null || arrayList.isEmpty());
                    } else {
                        v = notificationsCustomSettingsActivity.getNotificationsController().v(i);
                    }
                    int b = pp9Var.b();
                    View view = pp9Var.a;
                    l58 l58Var = (b < 0 || b >= arrayList3.size()) ? null : (l58) arrayList3.get(b);
                    if (l58Var == null || l58Var.c != 102) {
                        int i2 = pp9Var.f;
                        if (i2 == 0) {
                            ((or5) view).a(null, v);
                            break;
                        } else if (i2 == 1) {
                            ((lod) view).e(null, v);
                            break;
                        } else if (i2 == 3) {
                            ((nod) view).a(null, v);
                            break;
                        } else if (i2 == 5) {
                            ((fqd) view).a(null, v);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
