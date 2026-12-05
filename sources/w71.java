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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i;
        switch (this.d) {
            case 0:
                long b = ue9Var.b();
                y71 y71Var = (y71) this.f;
                if (b == y71Var.K || (((i = ue9Var.f) == 2 && y71Var.H > 0 && !y71Var.L) || i == 5 || i == 7 || i == 11)) {
                    break;
                }
                break;
            default:
                int i2 = ue9Var.f;
                if (i2 != 0 && i2 != 4) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // yd9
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

    @Override // yd9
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
                return ((yv7) arrayList.get(i)).a;
        }
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        int i2;
        dsb dsbVar;
        byte b = this.d;
        e eVar = this.f;
        switch (b) {
            case 0:
                y71 y71Var = (y71) eVar;
                ArrayList arrayList = y71Var.g0;
                u71 u71Var = (u71) arrayList.get(i);
                int i3 = ue9Var.f;
                View view = ue9Var.a;
                if (i3 == 0) {
                    bub bubVar = (bub) view;
                    if (i == y71Var.K) {
                        bubVar.c(ag6.M0(2131748177, null), null, false, false);
                        break;
                    }
                } else if (i3 == 1) {
                    ((tsb) view).setText(pl.U2(u71Var.e));
                    break;
                } else if (i3 == 2) {
                    final ocb ocbVar = (ocb) view;
                    boolean z = y71Var.L;
                    long j = y71Var.e;
                    long j2 = y71Var.H;
                    long j3 = y71Var.J;
                    long j4 = y71Var.I;
                    bl4 bl4Var = ocbVar.J;
                    View view2 = ocbVar.x;
                    TextView textView = ocbVar.n;
                    TextView textView2 = ocbVar.h;
                    TextView textView3 = ocbVar.w;
                    bub bubVar2 = ocbVar.E;
                    ocbVar.e = z;
                    TextView textView4 = ocbVar.r;
                    textView4.setText(ag6.a0("TotalDeviceFreeSize", null, 2131743569, pl.j0(j3, false, false)));
                    TextView textView5 = ocbVar.s;
                    long j5 = j4 - j3;
                    textView5.setText(ag6.a0("TotalDeviceSize", null, 2131743568, pl.j0(j5, false, false)));
                    if (z) {
                        textView3.setVisibility(0);
                        textView2.setVisibility(8);
                        textView4.setVisibility(8);
                        textView5.setVisibility(8);
                        textView.setVisibility(8);
                        view2.setVisibility(8);
                        bubVar2.setVisibility(8);
                        ocbVar.F = 0.0f;
                        ocbVar.G = 0.0f;
                        if (bl4Var != null) {
                            bl4Var.c(textView3);
                        }
                    } else {
                        if (bl4Var != null) {
                            bl4Var.F(textView3);
                        }
                        textView3.setVisibility(8);
                        if (j2 > 0) {
                            i2 = 0;
                            view2.setVisibility(0);
                            bubVar2.setVisibility(0);
                            textView2.setVisibility(0);
                            textView.setVisibility(8);
                            bubVar2.c(ag6.M0(2131752004, null), pl.j0(j2, false, false), false, true);
                            textView2.setText(ag6.a0("TelegramCacheSize", null, 2131743840, pl.j0(j2 + j, false, false)));
                        } else {
                            i2 = 0;
                            textView2.setVisibility(8);
                            textView.setVisibility(0);
                            textView.setText(ag6.a0("LocalDatabaseSize", null, 2131748512, pl.j0(j, false, false)));
                            view2.setVisibility(8);
                            bubVar2.setVisibility(8);
                        }
                        textView4.setVisibility(i2);
                        textView5.setVisibility(i2);
                        float f = j2 + j;
                        float f2 = j4;
                        float f3 = f / f2;
                        float f4 = j5 / f2;
                        if (ocbVar.F != f3) {
                            ValueAnimator valueAnimator = ocbVar.H;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            final byte b2 = 0;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(ocbVar.F, f3);
                            ocbVar.H = ofFloat;
                            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ncb
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                    byte b3 = b2;
                                    ocb ocbVar2 = ocbVar;
                                    ocbVar2.getClass();
                                    switch (b3) {
                                        case 0:
                                            ocbVar2.F = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            ocbVar2.invalidate();
                                            break;
                                        default:
                                            ocbVar2.G = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                            ocbVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            ocbVar.H.start();
                        }
                        if (ocbVar.G != f4) {
                            ValueAnimator valueAnimator2 = ocbVar.I;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            final byte b3 = 1;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ocbVar.G, f4);
                            ocbVar.I = ofFloat2;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ncb
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                                    byte b32 = b3;
                                    ocb ocbVar2 = ocbVar;
                                    ocbVar2.getClass();
                                    switch (b32) {
                                        case 0:
                                            ocbVar2.F = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            ocbVar2.invalidate();
                                            break;
                                        default:
                                            ocbVar2.G = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                                            ocbVar2.invalidate();
                                            break;
                                    }
                                }
                            });
                            ocbVar.I.start();
                        }
                    }
                    jwb.X(bubVar2.getTextView(), lvb.G6, null);
                    ocbVar.requestLayout();
                    break;
                } else if (i3 == 3) {
                    pj5 pj5Var = (pj5) view;
                    pj5Var.setText(((u71) arrayList.get(i)).d);
                    ((u71) arrayList.get(i)).getClass();
                    pj5Var.setTopMargin(15);
                    ((u71) arrayList.get(i)).getClass();
                    pj5Var.setBottomMargin(0);
                    break;
                } else if (i3 == 7) {
                    dsb dsbVar2 = (dsb) view;
                    v61 v61Var = y71Var.getMessagesController().k4;
                    int i4 = u71Var.c;
                    int size = v61Var.d(((u71) arrayList.get(i)).c).size();
                    String G = size > 0 ? ag6.G(size, "ExceptionShort", Integer.valueOf(size)) : null;
                    String f5 = v61.f(v61Var.c(i4));
                    if (((u71) arrayList.get(i)).c == 0) {
                        dsbVar = dsbVar2;
                        dsbVar.r(ag6.M0(2131746429, null), f5, true, R.drawable.msg_filled_menu_users, -11565578, -13276952, true);
                    } else {
                        dsbVar = dsbVar2;
                        if (((u71) arrayList.get(i)).c == 1) {
                            dsbVar.r(ag6.M0(2131749203, null), f5, true, R.drawable.msg_filled_menu_groups, -11154873, -14175180, true);
                        } else if (((u71) arrayList.get(i)).c == 2) {
                            dsbVar.r(ag6.M0(2131752623, null), f5, true, R.drawable.msg_filled_menu_channels, -1007845, -1996271, true);
                        } else if (((u71) arrayList.get(i)).c == 3) {
                            dsbVar.r(ag6.M0(2131752619, null), f5, false, R.drawable.msg_filled_stories, -765355, -2148011, false);
                        }
                    }
                    dsbVar.setSubtitle(G);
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
                            ii2 ii2Var = (ii2) view;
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
                            spannableString.setSpan(new ofc(pl.o()), 0, spannableString.length(), 33);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                            spannableStringBuilder.append((CharSequence) "  ");
                            spannableStringBuilder.append((CharSequence) spannableString);
                            ii2Var.e(spannableStringBuilder, pl.j0(u71Var.g, false, false), o0, u71Var.f >= 0 ? !u71Var.j : !y71Var.M, false);
                            int i8 = u71Var.h;
                            int i9 = lvb.k7;
                            di2 di2Var = ii2Var.r;
                            if (di2Var != null) {
                                di2Var.b(i8, i8, i9);
                            }
                            ii2Var.setCollapsed(u71Var.f < 0 ? Boolean.valueOf(y71Var.M) : null);
                            if (u71Var.f == -1) {
                                ii2Var.d(new k1(this, (byte) 28), new t(this, ii2Var, (byte) 27));
                            } else {
                                ii2Var.d(null, null);
                            }
                            ii2Var.setPad(u71Var.i ? 1 : 0);
                            break;
                    }
                }
                break;
            default:
                ArrayList arrayList2 = ((NotificationsCustomSettingsActivity) eVar).J;
                if (i >= 0 && i < arrayList2.size()) {
                    yv7 yv7Var = (yv7) arrayList2.get(i);
                    int i10 = i + 1;
                    boolean z3 = i10 < arrayList2.size() && ((yv7) arrayList2.get(i10)).a != 4;
                    int i11 = ue9Var.f;
                    View view3 = ue9Var.a;
                    switch (i11) {
                        case 0:
                            ((pj5) view3).setText(yv7Var.e);
                            break;
                        case 1:
                            ((hsb) view3).f(String.valueOf(yv7Var.e), yv7Var.i, z3);
                            break;
                        case 2:
                            ((kic) view3).f(yv7Var.g, null, z3);
                            break;
                        case 3:
                            ((jsb) view3).b(yv7Var.h, String.valueOf(yv7Var.e), z3);
                            break;
                        case 4:
                            tsb tsbVar = (tsb) view3;
                            if (yv7Var.e != null) {
                                tsbVar.setFixedSize(0);
                                tsbVar.setText(yv7Var.e);
                                break;
                            } else {
                                tsbVar.setFixedSize(12);
                                tsbVar.setText(null);
                                break;
                            }
                        case 5:
                            ((bub) view3).c(yv7Var.e, yv7Var.f, false, z3);
                            break;
                        case 6:
                            cv7 cv7Var = (cv7) view3;
                            cv7Var.setDrawLine(true);
                            cv7Var.setChecked(yv7Var.i);
                            cv7Var.b(yv7Var.e, yv7Var.f, yv7Var.d, yv7Var.i, 0, false, z3, true);
                            break;
                        case 7:
                            dsb dsbVar3 = (dsb) view3;
                            if (yv7Var.d != 0) {
                                dsbVar3.g(lvb.v6, lvb.u6);
                                dsbVar3.o(yv7Var.d, String.valueOf(yv7Var.e), z3);
                                break;
                            } else {
                                dsbVar3.g(-1, lvb.p7);
                                dsbVar3.k(String.valueOf(yv7Var.e), z3);
                                break;
                            }
                        case 8:
                            xv7 xv7Var = (xv7) view3;
                            xv7Var.g(lvb.v6, lvb.u6);
                            String str2 = yv7Var.e;
                            xq8.t(xv7Var.a0.animate().rotation(yv7Var.d == 1 ? 0.0f : 180.0f), j63.h, 340L);
                            xv7Var.k(str2, z3);
                            break;
                    }
                }
                break;
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        hvb hvbVar;
        FrameLayout cv7Var;
        byte b = this.d;
        Context context = this.e;
        e eVar = this.f;
        switch (b) {
            case 0:
                y71 y71Var = (y71) eVar;
                if (i != 0) {
                    switch (i) {
                        case 2:
                            ocb ocbVar = new ocb(context);
                            Paint paint = new Paint(1);
                            ocbVar.a = paint;
                            Paint paint2 = new Paint(1);
                            Paint paint3 = new Paint(1);
                            ocbVar.b = paint3;
                            Paint paint4 = new Paint(1);
                            ocbVar.c = paint4;
                            ocbVar.d = new Paint();
                            gf1 gf1Var = new gf1(rt7.w3, rt7.d4);
                            ocbVar.M = gf1Var;
                            ocbVar.setWillNotDraw(false);
                            gf1Var.k = false;
                            paint.setStrokeWidth(pl.M(6.0f));
                            paint2.setStrokeWidth(pl.M(6.0f));
                            paint3.setStrokeWidth(pl.M(6.0f));
                            paint4.setStrokeWidth(pl.M(6.0f));
                            Paint.Cap cap = Paint.Cap.ROUND;
                            paint.setStrokeCap(cap);
                            paint2.setStrokeCap(cap);
                            paint3.setStrokeCap(cap);
                            paint4.setStrokeCap(cap);
                            fx8 fx8Var = new fx8((byte) 11, context, ocbVar);
                            ocbVar.f = fx8Var;
                            ocbVar.addView(fx8Var, j0f.c(-2.0f, -1));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            ocbVar.addView(linearLayout, j0f.c(-2.0f, -1));
                            yx8 yx8Var = new yx8(context, (byte) 14);
                            linearLayout.addView(yx8Var, j0f.k(21.0f, 40.0f, 21.0f, 16.0f, -1, -2));
                            TextView textView = new TextView(context);
                            ocbVar.w = textView;
                            int i2 = lvb.y6;
                            jwb.X(textView, i2, null);
                            String M0 = ag6.M0(2131752616, "CalculatingSize");
                            int indexOf = M0.indexOf("...");
                            if (indexOf >= 0) {
                                SpannableString spannableString = new SpannableString(M0);
                                bl4 bl4Var = new bl4(textView);
                                ocbVar.J = bl4Var;
                                bl4Var.M(spannableString, indexOf);
                                textView.setText(spannableString);
                            } else {
                                textView.setText(M0);
                            }
                            TextView textView2 = new TextView(context);
                            ocbVar.h = textView2;
                            textView2.setCompoundDrawablePadding(pl.M(6.0f));
                            jwb.X(textView2, i2, null);
                            TextView textView3 = new TextView(context);
                            ocbVar.n = textView3;
                            textView3.setCompoundDrawablePadding(pl.M(6.0f));
                            jwb.X(textView3, i2, null);
                            TextView textView4 = new TextView(context);
                            ocbVar.r = textView4;
                            textView4.setCompoundDrawablePadding(pl.M(6.0f));
                            jwb.X(textView4, i2, null);
                            TextView textView5 = new TextView(context);
                            ocbVar.s = textView5;
                            textView5.setCompoundDrawablePadding(pl.M(6.0f));
                            jwb.X(textView5, i2, null);
                            ocbVar.y = lvb.w0(null, lvb.Mj, false);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(lvb.K(pl.M(10.0f), ocbVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView2.setCompoundDrawablePadding(pl.M(6.0f));
                            textView4.setCompoundDrawablesWithIntrinsicBounds(lvb.K(pl.M(10.0f), mo2.o(ocbVar.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView4.setCompoundDrawablePadding(pl.M(6.0f));
                            textView5.setCompoundDrawablesWithIntrinsicBounds(lvb.K(pl.M(10.0f), mo2.o(ocbVar.y, rt7.K1)), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView5.setCompoundDrawablePadding(pl.M(6.0f));
                            textView3.setCompoundDrawablesWithIntrinsicBounds(lvb.K(pl.M(10.0f), ocbVar.y), (Drawable) null, (Drawable) null, (Drawable) null);
                            textView3.setCompoundDrawablePadding(pl.M(6.0f));
                            yx8Var.addView(textView, j0f.c(-2.0f, -2));
                            yx8Var.addView(textView3, j0f.c(-2.0f, -2));
                            yx8Var.addView(textView2, j0f.c(-2.0f, -2));
                            yx8Var.addView(textView5, j0f.c(-2.0f, -2));
                            yx8Var.addView(textView4, j0f.c(-2.0f, -2));
                            View view3 = new View(ocbVar.getContext());
                            ocbVar.x = view3;
                            linearLayout.addView(view3, j0f.t(-1, -2, 0, 21, 0, 0, 0));
                            view3.getLayoutParams().height = 1;
                            jwb.h(lvb.d7, null, view3);
                            bub bubVar = new bub(ocbVar.getContext());
                            ocbVar.E = bubVar;
                            linearLayout.addView(bubVar, j0f.o(-1, -2));
                            view = ocbVar;
                            break;
                        case 3:
                            view = new pj5(context);
                            break;
                        case 4:
                            eua euaVar = new eua(context, null);
                            euaVar.setCallback(new pn0((byte) 15));
                            int i3 = tla.E;
                            euaVar.b(i3 == 3 ? 0 : i3 + 1, null, ag6.G(3, "Days", new Object[0]), ag6.G(1, "Weeks", new Object[0]), ag6.G(1, "Months", new Object[0]), ag6.M0(2131748805, null));
                            view = euaVar;
                            break;
                        case 5:
                            view = new x71(y71Var.getParentActivity(), y71Var.getResourceProvider());
                            break;
                        case 6:
                            vn4 vn4Var = new vn4(y71Var.getParentActivity(), null);
                            vn4Var.setIsSingleCell(true);
                            vn4Var.setItemsCount(3);
                            vn4Var.setIgnoreHeightCheck(true);
                            vn4Var.setViewType(25);
                            view = vn4Var;
                            break;
                        case 7:
                            view = new dsb(context);
                            break;
                        case 8:
                            tra traVar = y71Var.c0;
                            traVar.getClass();
                            View fx8Var2 = new fx8((byte) 8, context, traVar);
                            fx8Var2.setTag(-33024);
                            fx8Var2.setLayoutParams(new ge9(-1, -1));
                            view2 = fx8Var2;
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
                            view2 = new ii2(this.e, 4, 21, false, y71Var.getResourceProvider());
                            view = view2;
                            break;
                        case 12:
                            vn4 vn4Var2 = new vn4(y71Var.getParentActivity(), null);
                            vn4Var2.setIsSingleCell(true);
                            vn4Var2.setItemsCount(1);
                            vn4Var2.setIgnoreHeightCheck(true);
                            vn4Var2.setViewType(26);
                            view = vn4Var2;
                            break;
                        case 13:
                            q71 q71Var = new q71(y71Var, context);
                            y71Var.Z = q71Var;
                            view = q71Var;
                            break;
                        case 14:
                            eua euaVar2 = new eua(context, null);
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
                                    strArr[i4] = ag6.M0(2131747880, null);
                                } else {
                                    strArr[i4] = String.format("%d GB", arrayList.get(i4));
                                }
                            }
                            euaVar2.setCallback(new bh0(arrayList, (byte) 24));
                            int indexOf2 = arrayList.indexOf(Integer.valueOf(tla.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID)));
                            if (indexOf2 < 0) {
                                indexOf2 = arrayList.size() - 1;
                            }
                            euaVar2.b(indexOf2, null, strArr);
                            view = euaVar2;
                            break;
                        default:
                            view = new tsb(context);
                            break;
                    }
                } else {
                    view = new bub(context);
                }
                return new dd9(view);
            default:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) eVar;
                switch (i) {
                    case 0:
                        cv7Var = new pj5(context);
                        break;
                    case 1:
                        cv7Var = new hsb(context);
                        break;
                    case 2:
                        cv7Var = new kic(context, 6, 0, false);
                        break;
                    case 3:
                        cv7Var = new jsb(context, null);
                        break;
                    case 4:
                        cv7Var = new tsb(context);
                        break;
                    case 5:
                        cv7Var = new bub(context);
                        break;
                    case 6:
                        hvbVar = ((e) notificationsCustomSettingsActivity).resourceProvider;
                        cv7Var = new cv7(this.e, 21, 64, true, hvbVar);
                        break;
                    case 7:
                    default:
                        cv7Var = new dsb(context);
                        break;
                    case 8:
                        xv7 xv7Var = new xv7(context);
                        ImageView imageView = new ImageView(context);
                        xv7Var.a0 = imageView;
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        jwb.s(imageView, lvb.v6, notificationsCustomSettingsActivity.getResourceProvider(), PorterDuff.Mode.SRC_IN);
                        imageView.setImageResource(R.drawable.msg_expand);
                        xv7Var.addView(imageView, j0f.d(24, 24.0f, (ag6.a0 ? 3 : 5) | 16, 17.0f, 0.0f, 17.0f, 0.0f));
                        cv7Var = xv7Var;
                        break;
                }
                return new dd9(cv7Var);
        }
    }

    @Override // yd9
    public final void y(ue9 ue9Var) {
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
                    int b = ue9Var.b();
                    View view = ue9Var.a;
                    yv7 yv7Var = (b < 0 || b >= arrayList3.size()) ? null : (yv7) arrayList3.get(b);
                    if (yv7Var == null || yv7Var.c != 102) {
                        int i2 = ue9Var.f;
                        if (i2 == 0) {
                            ((pj5) view).a(null, v);
                            break;
                        } else if (i2 == 1) {
                            ((hsb) view).e(null, v);
                            break;
                        } else if (i2 == 3) {
                            ((jsb) view).a(null, v);
                            break;
                        } else if (i2 == 5) {
                            ((bub) view).a(null, v);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
