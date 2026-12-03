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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class w71 extends la {
    public final /* synthetic */ byte d;
    public final Context e;
    public final /* synthetic */ e f;

    public /* synthetic */ w71(e eVar, Context context, byte b) {
        this.d = b;
        this.f = eVar;
        this.e = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i;
        switch (this.d) {
            case 0:
                long b = pd9Var.b();
                y71 y71Var = (y71) this.f;
                if (b == y71Var.K || (((i = pd9Var.f) == 2 && y71Var.H > 0 && !y71Var.L) || i == 5 || i == 7 || i == 11)) {
                    break;
                }
                break;
            default:
                int i2 = pd9Var.f;
                if (i2 != 0 && i2 != 4) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // sc9
    public final int b() {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((y71) eVar).g0.size();
            default:
                return ((NotificationsCustomSettingsActivity) eVar).J.size();
        }
    }

    @Override // sc9
    public final int d(int i) {
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                return ((u71) ((y71) eVar).g0.get(i)).a;
            default:
                ArrayList arrayList = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i < 0 || i >= arrayList.size()) {
                    return 5;
                }
                return ((ou7) arrayList.get(i)).a;
        }
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2;
        qqb qqbVar;
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                y71 y71Var = (y71) eVar;
                ArrayList arrayList = y71Var.g0;
                u71 u71Var = (u71) arrayList.get(i);
                int i3 = pd9Var.f;
                View view = pd9Var.a;
                if (i3 == 0) {
                    osb osbVar = (osb) view;
                    if (i == y71Var.K) {
                        osbVar.c(qf6.M0(2131748177, null), null, false, false);
                        break;
                    }
                } else if (i3 == 1) {
                    ((grb) view).setText(pl.U2(u71Var.e));
                    break;
                } else if (i3 == 2) {
                    final zab zabVar = (zab) view;
                    boolean z = y71Var.L;
                    long j = y71Var.e;
                    long j2 = y71Var.H;
                    long j3 = y71Var.J;
                    long j4 = y71Var.I;
                    qk4 qk4Var = zabVar.J;
                    View view2 = zabVar.x;
                    TextView textView = zabVar.n;
                    TextView textView2 = zabVar.h;
                    TextView textView3 = zabVar.w;
                    osb osbVar2 = zabVar.E;
                    zabVar.e = z;
                    TextView textView4 = zabVar.r;
                    textView4.setText(qf6.a0("TotalDeviceFreeSize", null, 2131743612, pl.j0(j3, false, false)));
                    TextView textView5 = zabVar.s;
                    long j5 = j4 - j3;
                    textView5.setText(qf6.a0("TotalDeviceSize", null, 2131743611, pl.j0(j5, false, false)));
                    if (z) {
                        textView3.setVisibility(0);
                        textView2.setVisibility(8);
                        textView4.setVisibility(8);
                        textView5.setVisibility(8);
                        textView.setVisibility(8);
                        view2.setVisibility(8);
                        osbVar2.setVisibility(8);
                        zabVar.F = 0.0f;
                        zabVar.G = 0.0f;
                        if (qk4Var != null) {
                            qk4Var.e(textView3);
                        }
                    } else {
                        if (qk4Var != null) {
                            qk4Var.F(textView3);
                        }
                        textView3.setVisibility(8);
                        if (j2 > 0) {
                            i2 = 0;
                            view2.setVisibility(0);
                            osbVar2.setVisibility(0);
                            textView2.setVisibility(0);
                            textView.setVisibility(8);
                            osbVar2.c(qf6.M0(2131752004, null), pl.j0(j2, false, false), false, true);
                            textView2.setText(qf6.a0("TelegramCacheSize", null, 2131743883, pl.j0(j2 + j, false, false)));
                        } else {
                            i2 = 0;
                            textView2.setVisibility(8);
                            textView.setVisibility(0);
                            textView.setText(qf6.a0("LocalDatabaseSize", null, 2131748512, pl.j0(j, false, false)));
                            view2.setVisibility(8);
                            osbVar2.setVisibility(8);
                        }
                        textView4.setVisibility(i2);
                        textView5.setVisibility(i2);
                        float f = j2 + j;
                        float f2 = j4;
                        float f3 = f / f2;
                        float f4 = j5 / f2;
                        if (zabVar.F != f3) {
                            ValueAnimator valueAnimator = zabVar.H;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            final byte b2 = 0;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(zabVar.F, f3);
                            zabVar.H = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: yab
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    byte b3 = b2;
                                    zab zabVar2 = zabVar;
                                    zabVar2.getClass();
                                    switch (b3) {
                                        case 0:
                                            zabVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            zabVar2.invalidate();
                                            break;
                                        default:
                                            zabVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            zabVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            zabVar.H.start();
                        }
                        if (zabVar.G != f4) {
                            ValueAnimator valueAnimator2 = zabVar.I;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            final byte b3 = 1;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(zabVar.G, f4);
                            zabVar.I = ofFloat2;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: yab
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                    byte b32 = b3;
                                    zab zabVar2 = zabVar;
                                    zabVar2.getClass();
                                    switch (b32) {
                                        case 0:
                                            zabVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            zabVar2.invalidate();
                                            break;
                                        default:
                                            zabVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            zabVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            zabVar.I.start();
                        }
                    }
                    uub.X(osbVar2.getTextView(), wtb.G6, null);
                    zabVar.requestLayout();
                    break;
                } else if (i3 == 3) {
                    hj5 hj5Var = (hj5) view;
                    hj5Var.setText(((u71) arrayList.get(i)).d);
                    ((u71) arrayList.get(i)).getClass();
                    hj5Var.setTopMargin(15);
                    ((u71) arrayList.get(i)).getClass();
                    hj5Var.setBottomMargin(0);
                    break;
                } else if (i3 == 7) {
                    qqb qqbVar2 = (qqb) view;
                    v61 v61Var = y71Var.getMessagesController().k4;
                    int i4 = u71Var.c;
                    int size = v61Var.d(((u71) arrayList.get(i)).c).size();
                    String G = size > 0 ? qf6.G(size, "ExceptionShort", Integer.valueOf(size)) : null;
                    String f5 = v61.f(v61Var.c(i4));
                    if (((u71) arrayList.get(i)).c == 0) {
                        qqbVar = qqbVar2;
                        qqbVar.r(qf6.M0(2131746469, null), f5, true, R.drawable.msg_filled_menu_users, -11565578, -13276952, true);
                    } else {
                        qqbVar = qqbVar2;
                        if (((u71) arrayList.get(i)).c == 1) {
                            qqbVar.r(qf6.M0(2131749203, null), f5, true, R.drawable.msg_filled_menu_groups, -11154873, -14175180, true);
                        } else if (((u71) arrayList.get(i)).c == 2) {
                            qqbVar.r(qf6.M0(2131752623, null), f5, true, R.drawable.msg_filled_menu_channels, -1007845, -1996271, true);
                        } else if (((u71) arrayList.get(i)).c == 3) {
                            qqbVar.r(qf6.M0(2131752619, null), f5, false, R.drawable.msg_filled_stories, -765355, -2148011, false);
                        }
                    }
                    qqbVar.setSubtitle(G);
                    break;
                } else {
                    switch (i3) {
                        case 9:
                            y71Var.y0();
                            break;
                        case 10:
                            m71 m71Var = y71Var.Y;
                            if (m71Var != null && !y71Var.L) {
                                long j6 = y71Var.H;
                                boolean z2 = j6 > 0;
                                long j7 = y71Var.I;
                                m71Var.b(j7 <= 0 ? 0.0f : j6 / j7, (y71Var.J <= 0 || j7 <= 0) ? 0.0f : (j7 - r9) / j7, z2);
                                break;
                            }
                            break;
                        case 11:
                            ji2 ji2Var = (ji2) view;
                            int i5 = u71Var.f;
                            boolean o0 = i5 < 0 ? y71Var.o0() : y71Var.d[i5];
                            String str = u71Var.d;
                            int[] iArr = y71Var.V;
                            int i6 = u71Var.f;
                            if (i6 < 0) {
                                i6 = 9;
                            }
                            int i7 = iArr[i6];
                            SpannableString spannableString = new SpannableString(i7 <= 0 ? String.format("<%.1f%%", Float.valueOf(1.0f)) : String.format("%d%%", Integer.valueOf(i7)));
                            spannableString.setSpan(new RelativeSizeSpan(0.834f), 0, spannableString.length(), 33);
                            spannableString.setSpan(new zdc(pl.o()), 0, spannableString.length(), 33);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                            spannableStringBuilder.append((CharSequence) "  ");
                            spannableStringBuilder.append((CharSequence) spannableString);
                            ji2Var.e(spannableStringBuilder, pl.j0(u71Var.g, false, false), o0, u71Var.f >= 0 ? !u71Var.j : !y71Var.M, false);
                            int i8 = u71Var.h;
                            int i9 = wtb.k7;
                            ei2 ei2Var = ji2Var.r;
                            if (ei2Var != null) {
                                ei2Var.b(i8, i8, i9);
                            }
                            ji2Var.setCollapsed(u71Var.f < 0 ? Boolean.valueOf(y71Var.M) : null);
                            if (u71Var.f == -1) {
                                ji2Var.d(new k1(this, (byte) 28), new t(this, ji2Var, (byte) 27));
                            } else {
                                ji2Var.d(null, null);
                            }
                            ji2Var.setPad(u71Var.i ? 1 : 0);
                            break;
                    }
                }
                break;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList2.size()) {
                    ou7 ou7Var = (ou7) arrayList2.get(i);
                    int i10 = i + 1;
                    boolean z3 = i10 < arrayList2.size() && ((ou7) arrayList2.get(i10)).a != 4;
                    int i11 = pd9Var.f;
                    View view3 = pd9Var.a;
                    switch (i11) {
                        case 0:
                            ((hj5) view3).setText(ou7Var.e);
                            break;
                        case 1:
                            ((uqb) view3).f(String.valueOf(ou7Var.e), ou7Var.i, z3);
                            break;
                        case 2:
                            ((vgc) view3).f(ou7Var.g, null, z3);
                            break;
                        case 3:
                            ((wqb) view3).b(ou7Var.h, String.valueOf(ou7Var.e), z3);
                            break;
                        case 4:
                            grb grbVar = (grb) view3;
                            if (ou7Var.e != null) {
                                grbVar.setFixedSize(0);
                                grbVar.setText(ou7Var.e);
                                break;
                            } else {
                                grbVar.setFixedSize(12);
                                grbVar.setText(null);
                                break;
                            }
                        case 5:
                            ((osb) view3).c(ou7Var.e, ou7Var.f, false, z3);
                            break;
                        case 6:
                            qt7 qt7Var = (qt7) view3;
                            qt7Var.setDrawLine(true);
                            qt7Var.setChecked(ou7Var.i);
                            qt7Var.b(ou7Var.e, ou7Var.f, ou7Var.d, ou7Var.i, 0, false, z3, true);
                            break;
                        case 7:
                            qqb qqbVar3 = (qqb) view3;
                            if (ou7Var.d != 0) {
                                qqbVar3.g(wtb.v6, wtb.u6);
                                qqbVar3.o(ou7Var.d, String.valueOf(ou7Var.e), z3);
                                break;
                            } else {
                                qqbVar3.g(-1, wtb.p7);
                                qqbVar3.k(String.valueOf(ou7Var.e), z3);
                                break;
                            }
                        case 8:
                            nu7 nu7Var = (nu7) view3;
                            nu7Var.g(wtb.v6, wtb.u6);
                            String str2 = ou7Var.e;
                            op8.t(nu7Var.a0.animate().rotation(ou7Var.d == 1 ? 0.0f : 180.0f), k63.h, 340L);
                            nu7Var.k(str2, z3);
                            break;
                    }
                }
                break;
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        stb stbVar;
        FrameLayout qt7Var;
        byte b = this.d;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                y71 y71Var = (y71) eVar;
                if (i != 0) {
                    switch (i) {
                        case 2:
                            zab zabVar = new zab(context);
                            Paint paint = new Paint(1);
                            zabVar.a = paint;
                            Paint paint2 = new Paint(1);
                            Paint paint3 = new Paint(1);
                            zabVar.b = paint3;
                            Paint paint4 = new Paint(1);
                            zabVar.c = paint4;
                            zabVar.d = new Paint();
                            hf1 hf1Var = new hf1(es7.w3, es7.d4);
                            zabVar.M = hf1Var;
                            zabVar.setWillNotDraw(false);
                            hf1Var.k = false;
                            paint.setStrokeWidth(pl.M(6.0f));
                            paint2.setStrokeWidth(pl.M(6.0f));
                            paint3.setStrokeWidth(pl.M(6.0f));
                            paint4.setStrokeWidth(pl.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            yv8 yv8Var = new yv8((byte) 11, context, zabVar);
                            zabVar.f = yv8Var;
                            zabVar.addView(yv8Var, sye.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            zabVar.addView(linearLayout, sye.c(-2.0f, -1));
                            sw8 sw8Var = new sw8(context, (byte) 14);
                            linearLayout.addView(sw8Var, sye.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            zabVar.w = textView;
                            int i2 = wtb.y6;
                            uub.X(textView, i2, null);
                            String M0 = qf6.M0(2131752616, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                qk4 qk4Var = new qk4(textView);
                                zabVar.J = qk4Var;
                                qk4Var.M(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            zabVar.h = textView2;
                            textView2.setCompoundDrawablePadding(pl.M(6.0f));
                            uub.X(textView2, i2, null);
                            TextView textView3 = new TextView(context);
                            zabVar.n = textView3;
                            textView3.setCompoundDrawablePadding(pl.M(6.0f));
                            uub.X(textView3, i2, null);
                            TextView textView4 = new TextView(context);
                            zabVar.r = textView4;
                            textView4.setCompoundDrawablePadding(pl.M(6.0f));
                            uub.X(textView4, i2, null);
                            TextView textView5 = new TextView(context);
                            zabVar.s = textView5;
                            textView5.setCompoundDrawablePadding(pl.M(6.0f));
                            uub.X(textView5, i2, null);
                            zabVar.y = wtb.w0(null, wtb.Mj, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(wtb.K(pl.M(10.0f), zabVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(pl.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(wtb.K(pl.M(10.0f), mo2.o(zabVar.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(pl.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(wtb.K(pl.M(10.0f), mo2.o(zabVar.y, es7.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(pl.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(wtb.K(pl.M(10.0f), zabVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(pl.M(6.0f));
                            sw8Var.addView(textView, sye.c(-2.0f, -2));
                            sw8Var.addView(textView3, sye.c(-2.0f, -2));
                            sw8Var.addView(textView2, sye.c(-2.0f, -2));
                            sw8Var.addView(textView5, sye.c(-2.0f, -2));
                            sw8Var.addView(textView4, sye.c(-2.0f, -2));
                            View view3 = new View(zabVar.getContext());
                            zabVar.x = view3;
                            linearLayout.addView(view3, sye.t(-1, -2, 0, 21, 0, 0, 0));
                            view3.getLayoutParams().height = 1;
                            uub.h(wtb.d7, null, view3);
                            osb osbVar = new osb(zabVar.getContext());
                            zabVar.E = osbVar;
                            linearLayout.addView(osbVar, sye.o(-1, -2));
                            view = zabVar;
                            break;
                        case 3:
                            view = new hj5(context);
                            break;
                        case 4:
                            ssa ssaVar = new ssa(context, null);
                            ssaVar.setCallback(new pn0((byte) 15));
                            int i3 = mka.E;
                            ssaVar.b(i3 == 3 ? 0 : i3 + 1, null, qf6.G(3, "Days", new Object[0]), qf6.G(1, "Weeks", new Object[0]), qf6.G(1, "Months", new Object[0]), qf6.M0(2131748805, null));
                            view = ssaVar;
                            break;
                        case 5:
                            view = new x71(y71Var.getParentActivity(), y71Var.getResourceProvider());
                            break;
                        case 6:
                            mn4 mn4Var = new mn4(y71Var.getParentActivity(), null);
                            mn4Var.setIsSingleCell(true);
                            mn4Var.setItemsCount(3);
                            mn4Var.setIgnoreHeightCheck(true);
                            mn4Var.setViewType(25);
                            view = mn4Var;
                            break;
                        case 7:
                            view = new qqb(context);
                            break;
                        case 8:
                            nqa nqaVar = y71Var.c0;
                            nqaVar.getClass();
                            View yv8Var2 = new yv8((byte) 8, context, nqaVar);
                            yv8Var2.setTag(-33024);
                            yv8Var2.setLayoutParams(new bd9(-1, -1));
                            view2 = yv8Var2;
                            view = view2;
                            break;
                        case 9:
                            v71 v71Var = new v71(this, context);
                            y71Var.X = v71Var;
                            v71Var.setTag(-33024);
                            view2 = v71Var;
                            view = view2;
                            break;
                        case 10:
                            m71 m71Var = new m71(y71Var, context);
                            y71Var.Y = m71Var;
                            m71Var.setTag(-33024);
                            view = m71Var;
                            break;
                        case 11:
                            view2 = new ji2(this.e, 4, 21, false, y71Var.getResourceProvider());
                            view = view2;
                            break;
                        case 12:
                            mn4 mn4Var2 = new mn4(y71Var.getParentActivity(), null);
                            mn4Var2.setIsSingleCell(true);
                            mn4Var2.setItemsCount(1);
                            mn4Var2.setIgnoreHeightCheck(true);
                            mn4Var2.setViewType(26);
                            view = mn4Var2;
                            break;
                        case 13:
                            q71 q71Var = new q71(y71Var, context);
                            y71Var.Z = q71Var;
                            view = q71Var;
                            break;
                        case 14:
                            ssa ssaVar2 = new ssa(context, null);
                            float f = ((int) ((y71Var.I / 1024) / 1024)) / 1000.0f;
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
                                    strArr[i4] = qf6.M0(2131747920, null);
                                } else {
                                    strArr[i4] = String.format("%d GB", arrayList.get(i4));
                                }
                            }
                            ssaVar2.setCallback(new bh0(arrayList, (byte) 24));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(mka.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            ssaVar2.b(indexOf2, null, strArr);
                            view = ssaVar2;
                            break;
                        default:
                            view = new grb(context);
                            break;
                    }
                } else {
                    view = new osb(context);
                }
                return new wb9(view);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        qt7Var = new hj5(context);
                        break;
                    case 1:
                        qt7Var = new uqb(context);
                        break;
                    case 2:
                        qt7Var = new vgc(context, 6, 0, false);
                        break;
                    case 3:
                        qt7Var = new wqb(context, null);
                        break;
                    case 4:
                        qt7Var = new grb(context);
                        break;
                    case 5:
                        qt7Var = new osb(context);
                        break;
                    case 6:
                        stbVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        qt7Var = new qt7(this.e, 21, 64, true, stbVar);
                        break;
                    case 7:
                    default:
                        qt7Var = new qqb(context);
                        break;
                    case 8:
                        nu7 nu7Var = new nu7(context);
                        ImageView imageView = new ImageView(context);
                        nu7Var.a0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        uub.s(imageView, wtb.v6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(R.drawable.msg_expand);
                        nu7Var.addView(imageView, sye.d(24, 24.0f, (qf6.a0 ? 3 : 5) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        qt7Var = nu7Var;
                        break;
                }
                return new wb9(qt7Var);
        }
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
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
                    int b = pd9Var.b();
                    View view = pd9Var.a;
                    ou7 ou7Var = (b < 0 || b >= arrayList3.size()) ? null : (ou7) arrayList3.get(b);
                    if (ou7Var == null || ou7Var.c != 102) {
                        int i2 = pd9Var.f;
                        if (i2 == 0) {
                            ((hj5) view).a(null, v);
                            break;
                        } else if (i2 == 1) {
                            ((uqb) view).e(null, v);
                            break;
                        } else if (i2 == 3) {
                            ((wqb) view).a(null, v);
                            break;
                        } else if (i2 == 5) {
                            ((osb) view).a(null, v);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
