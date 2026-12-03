// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.time.DayOfWeek;
import j$.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class wz8 extends LinearLayout {
    public boolean E;
    public boolean F;
    public boolean G;
    public final stb a;
    public final TextView b;
    public final TextView[] c;
    public final ImageView d;
    public final FrameLayout e;
    public final ViewGroup[] f;
    public final TextView[] h;
    public final TextView[][] n;
    public final uk2 r;
    public final FrameLayout s;
    public final LinearLayout w;
    public int x;
    public int y;

    public wz8(Context context, stb stbVar) {
        super(context);
        this.c = new TextView[2];
        this.f = new ViewGroup[7];
        this.h = new TextView[7];
        this.n = new TextView[7][];
        byte b = 1;
        this.x = 1;
        this.y = 0;
        this.E = true;
        this.a = stbVar;
        setOrientation(1);
        setClipChildren(false);
        int i = 0;
        for (int i2 = 7; i < i2; i2 = 7) {
            if (i == 0) {
                ViewGroup sw8Var = new sw8(context, b);
                sw8Var.setMinimumHeight(pl.M(60.0f));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setGravity(qf6.a0 ? 5 : 3);
                textView.setTextSize(1, 16.0f);
                sw8Var.addView(textView, sye.i(-1.0f, -2.0f, 8388659, 0.0f, 9.33f, 0.0f, 0.0f));
                this.h[i] = new TextView(context);
                this.h[i].setGravity(qf6.a0 ? 5 : 3);
                this.h[i].setTextSize(1, 13.0f);
                uub.X(this.h[i], wtb.z6, stbVar);
                sw8Var.addView(this.h[i], sye.i(-2.0f, -2.0f, 8388659, 0.0f, 33.0f, 0.0f, 10.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                this.w = linearLayout;
                linearLayout.setOrientation(1);
                this.s = new FrameLayout(context);
                this.n[i] = new TextView[2];
                for (int i3 = 0; i3 < 2; i3++) {
                    this.n[i][i3] = new TextView(context);
                    this.n[i][i3].setTextSize(1, 14.0f);
                    uub.X(this.n[i][i3], wtb.z6, stbVar);
                    this.n[i][i3].setGravity(qf6.a0 ? 3 : 5);
                    this.s.addView(this.n[i][i3], sye.i(-1.0f, -1.0f, es7.D1, 0.0f, 0.0f, 20.0f, 0.0f));
                }
                for (int i4 = 0; i4 < 2; i4++) {
                    this.c[i4] = new TextView(context);
                    this.c[i4].setTextSize(1, 14.0f);
                    uub.X(this.c[i4], wtb.z6, stbVar);
                    this.c[i4].setGravity(qf6.a0 ? 3 : 5);
                    this.s.addView(this.c[i4], sye.i(-1.0f, -1.0f, es7.D1, 0.0f, 0.0f, 20.0f, 0.0f));
                }
                ImageView imageView = new ImageView(context);
                this.d = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setScaleX(0.6f);
                imageView.setScaleY(0.6f);
                imageView.setImageResource(R.drawable.arrow_more);
                uub.s(imageView, wtb.z6, stbVar, PorterDuff.Mode.SRC_IN);
                this.s.addView(imageView, sye.h(20.0f, 20.0f, 8388629));
                this.w.addView(this.s, new LinearLayout.LayoutParams(sye.z(-1.0f), sye.z(-1.0f), Gravity.getAbsoluteGravity(es7.D1, qf6.a0 ? 1 : 0)));
                uk2 uk2Var = new uk2(context);
                this.r = uk2Var;
                uk2Var.getDrawable().M = true;
                uk2Var.setTextSize(pl.M(13.0f));
                uk2Var.setPadding(pl.M(6.0f), 0, pl.M(6.0f), 0);
                uk2Var.setGravity(qf6.a0 ? 3 : 5);
                int M = pl.M(8.0f);
                int i5 = wtb.o6;
                int v0 = wtb.v0(i5, stbVar);
                RectF rectF = ProfileActivity.a7;
                int p1 = wtb.p1(0.1f, v0);
                int p12 = wtb.p1(0.22f, wtb.v0(i5, stbVar));
                uk2Var.setBackground(wtb.i0(M, M, M, M, p1, p12, p12));
                uk2Var.setTextColor(wtb.v0(i5, stbVar));
                uk2Var.getDrawable().B = 0.6f;
                uk2Var.setVisibility(8);
                this.w.addView(uk2Var, sye.u(-1.0f, 17.0f, 8388613, 0.0f, 4.0f, 18.0f, 0.0f));
                FrameLayout frameLayout = new FrameLayout(context);
                this.e = frameLayout;
                frameLayout.addView(this.w, sye.i(-1.0f, -2.0f, 8388693, 0.0f, 0.0f, 0.0f, 0.0f));
                sw8Var.addView(frameLayout, sye.i(-1.0f, -2.0f, 8388693, 0.0f, 0.0f, 0.0f, 12.0f));
                this.f[i] = sw8Var;
                addView(sw8Var, sye.i(-1.0f, -2.0f, 51, 18.0f, 0.0f, 8.0f, 0.0f));
            } else {
                ViewGroup i6 = ep9.i(context, 0);
                this.h[i] = new TextView(context);
                this.h[i].setTextSize(1, 14.0f);
                uub.X(this.h[i], wtb.G6, stbVar);
                this.h[i].setGravity(qf6.a0 ? 5 : 3);
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.n[i] = new TextView[2];
                for (int i7 = 0; i7 < 2; i7++) {
                    this.n[i][i7] = new TextView(context);
                    this.n[i][i7].setTextSize(1, 14.0f);
                    uub.X(this.n[i][i7], wtb.z6, stbVar);
                    this.n[i][i7].setGravity(qf6.a0 ? 3 : 5);
                    frameLayout2.addView(this.n[i][i7], sye.e(-1, -1, es7.D1));
                }
                if (qf6.a0) {
                    i6.addView(frameLayout2, sye.r(-2, -1, 51));
                    i6.addView(this.h[i], sye.r(-1, -1, 53));
                } else {
                    i6.addView(this.h[i], sye.r(-2, -1, 51));
                    i6.addView(frameLayout2, sye.r(-1, -1, 53));
                }
                this.f[i] = i6;
                addView(i6, sye.u(-1.0f, -2.0f, 51, 18.0f, i == 1 ? 1.0f : 11.66f, 28.0f, i == 6 ? 16.66f : 0.0f));
            }
            i++;
        }
        setWillNotDraw(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x0229, code lost:
    
        if (r4 == 1439) goto L116;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0186  */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28, types: [int] */
    /* JADX WARN: Type inference failed for: r4v71 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31, types: [int] */
    /* JADX WARN: Type inference failed for: r6v33 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(TL_account.TL_businessWorkHours tL_businessWorkHours, boolean z, boolean z2, boolean z3) {
        boolean z4;
        int i;
        boolean z5;
        float f;
        boolean z6;
        boolean z7;
        ArrayList[] arrayListArr;
        TextView[] textViewArr;
        ArrayList arrayList;
        TextView[][] textViewArr2;
        int i2;
        int i3;
        int i4;
        boolean z8;
        ArrayList[] arrayListArr2;
        int i5;
        boolean z9;
        float f2;
        boolean z10 = z;
        this.G = z10;
        this.F = z3;
        if (tL_businessWorkHours != null) {
            boolean z11 = true;
            if (!tL_businessWorkHours.weekly_open.isEmpty()) {
                int i6 = 0;
                int i7 = 0;
                while (true) {
                    if (i6 < tL_businessWorkHours.weekly_open.size()) {
                        TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen = tL_businessWorkHours.weekly_open.get(i6);
                        if (tL_businessWeeklyOpen.start_minute > i7 + 1) {
                            break;
                        }
                        i7 = tL_businessWeeklyOpen.end_minute;
                        i6++;
                    } else if (i7 >= 10079) {
                        z4 = true;
                    }
                }
            }
            z4 = false;
            int i8 = 8;
            if (z4) {
                this.G = false;
                z10 = false;
                i = 8;
            } else {
                i = 0;
            }
            ImageView imageView = this.d;
            imageView.setVisibility(i);
            this.w.setTranslationX(z4 ? pl.M(11.0f) : 0.0f);
            TLRPC.TL_timezone a = uyb.b(ygc.t0).a(tL_businessWorkHours.timezone_id);
            Calendar calendar = Calendar.getInstance();
            int offset = ((calendar.getTimeZone().getOffset(System.currentTimeMillis()) / 1000) - (a == null ? 0 : a.utc_offset)) / 60;
            if (offset != 0 && !z4) {
                i8 = 0;
            }
            uk2 uk2Var = this.r;
            uk2Var.setVisibility(i8);
            boolean z12 = offset == 0 ? false : z2;
            invalidate();
            boolean z13 = this.E;
            TextView[] textViewArr3 = this.c;
            int i9 = 60;
            TextView[][] textViewArr4 = this.n;
            if (z13) {
                textViewArr3[0].setAlpha((z10 || z12) ? 0.0f : 1.0f);
                textViewArr3[1].setAlpha((z10 || !z12) ? 0.0f : 1.0f);
                imageView.setRotation(z10 ? 180.0f : 0.0f);
                z5 = false;
            } else {
                ViewPropertyAnimator duration = textViewArr3[0].animate().alpha((z10 || z12) ? 0.0f : 1.0f).setDuration(320L);
                k63 k63Var = k63.h;
                duration.setInterpolator(k63Var).start();
                ViewPropertyAnimator animate = textViewArr3[1].animate();
                if (z10 || !z12) {
                    z5 = false;
                    f = 0.0f;
                } else {
                    z5 = false;
                    f = 1.0f;
                }
                animate.alpha(f).setDuration(320L).setInterpolator(k63Var).start();
                textViewArr4[z5 ? 1 : 0][z5 ? 1 : 0].animate().alpha(z10 ? 1.0f : 0.0f).setDuration(320L).setInterpolator(k63Var).start();
                textViewArr4[z5 ? 1 : 0][1].animate().alpha(z10 ? 1.0f : 0.0f).setDuration(320L).setInterpolator(k63Var).start();
                imageView.animate().rotation(z10 ? 180.0f : 0.0f).setDuration(320L).setInterpolator(k63Var).start();
            }
            for (?? r4 = z5; r4 < textViewArr4.length; r4++) {
                ?? r6 = z5;
                while (true) {
                    TextView[] textViewArr5 = textViewArr4[r4];
                    if (r6 < textViewArr5.length) {
                        if (r4 != 0 || z10) {
                            if ((r6 == z11 ? z11 : z5) == z12) {
                                f2 = 1.0f;
                                if (this.E) {
                                    textViewArr5[r6].animate().alpha(f2).setDuration(320L).setInterpolator(k63.h).start();
                                } else {
                                    textViewArr5[r6].setAlpha(f2);
                                }
                                z11 = true;
                                r6++;
                            }
                        }
                        f2 = 0.0f;
                        if (this.E) {
                        }
                        z11 = true;
                        r6++;
                    }
                }
                z11 = true;
            }
            uk2Var.c(qf6.M0(z12 ? 2131752703 : 2131752704, null), (qf6.a0 || this.E) ? z5 : true, true);
            this.E = z5;
            ArrayList[] c0 = ty7.c0(new ArrayList(tL_businessWorkHours.weekly_open));
            int i10 = (calendar.get(7) + 5) % 7;
            int i11 = calendar.get(11);
            int i12 = calendar.get(12);
            ArrayList arrayList2 = new ArrayList(tL_businessWorkHours.weekly_open);
            ArrayList arrayList3 = new ArrayList(arrayList2.size());
            int i13 = 0;
            boolean z14 = z4;
            while (i13 < arrayList2.size()) {
                TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen2 = (TL_account.TL_businessWeeklyOpen) arrayList2.get(i13);
                TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen3 = new TL_account.TL_businessWeeklyOpen();
                boolean z15 = z10;
                if (offset != 0) {
                    int i14 = tL_businessWeeklyOpen2.start_minute;
                    z9 = z14;
                    int i15 = i14 % 1440;
                    int i16 = tL_businessWeeklyOpen2.end_minute;
                    arrayListArr2 = c0;
                    int i17 = (i16 - i14) + i15;
                    z8 = z9;
                    if (i15 == 0) {
                        i5 = i12;
                        if (i17 != 1440) {
                            z9 = z9;
                        }
                        tL_businessWeeklyOpen3.start_minute = i14;
                        tL_businessWeeklyOpen3.end_minute = i16;
                        arrayList3.add(tL_businessWeeklyOpen3);
                        i13++;
                        z10 = z15;
                        z14 = z9;
                        i12 = i5;
                        c0 = arrayListArr2;
                    }
                } else {
                    z8 = z14;
                    arrayListArr2 = c0;
                }
                i5 = i12;
                z9 = z8;
                tL_businessWeeklyOpen3.start_minute = tL_businessWeeklyOpen2.start_minute + offset;
                tL_businessWeeklyOpen3.end_minute = tL_businessWeeklyOpen2.end_minute + offset;
                arrayList3.add(tL_businessWeeklyOpen3);
                int i18 = tL_businessWeeklyOpen3.start_minute;
                int i19 = tL_businessWeeklyOpen3.end_minute;
                if (i18 < 0) {
                    if (i19 < 0) {
                        tL_businessWeeklyOpen3.start_minute = i18 + 10080;
                        tL_businessWeeklyOpen3.end_minute = i19 + 10080;
                    } else {
                        tL_businessWeeklyOpen3.start_minute = 0;
                        TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen4 = new TL_account.TL_businessWeeklyOpen();
                        tL_businessWeeklyOpen4.start_minute = tL_businessWeeklyOpen2.start_minute + 10080 + offset;
                        tL_businessWeeklyOpen4.end_minute = 10079;
                        arrayList3.add(tL_businessWeeklyOpen4);
                    }
                } else if (i19 > 10080) {
                    if (i18 > 10080) {
                        tL_businessWeeklyOpen3.start_minute = i18 - 10080;
                        tL_businessWeeklyOpen3.end_minute = i19 - 10080;
                    } else {
                        tL_businessWeeklyOpen3.end_minute = 10079;
                        TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen5 = new TL_account.TL_businessWeeklyOpen();
                        tL_businessWeeklyOpen5.start_minute = 0;
                        tL_businessWeeklyOpen5.end_minute = (tL_businessWeeklyOpen2.end_minute + offset) - 10079;
                        arrayList3.add(tL_businessWeeklyOpen5);
                    }
                }
                i13++;
                z10 = z15;
                z14 = z9;
                i12 = i5;
                c0 = arrayListArr2;
            }
            boolean z16 = z10;
            boolean z17 = z14;
            ArrayList[] arrayListArr3 = c0;
            int i20 = i12;
            byte b = 2;
            Collections.sort(arrayList3, new pq7(b));
            int i21 = (i10 * 1440) + (i11 * 60) + i20;
            for (int i22 = 0; i22 < arrayList3.size(); i22++) {
                TL_account.TL_businessWeeklyOpen tL_businessWeeklyOpen6 = (TL_account.TL_businessWeeklyOpen) arrayList3.get(i22);
                int i23 = tL_businessWeeklyOpen6.start_minute;
                if ((i21 >= i23 && i21 <= tL_businessWeeklyOpen6.end_minute) || (((i3 = i21 + 10080) >= i23 && i3 <= tL_businessWeeklyOpen6.end_minute) || (i21 - 10080 >= i23 && i4 <= tL_businessWeeklyOpen6.end_minute))) {
                    z6 = true;
                    break;
                }
            }
            z6 = false;
            ArrayList[] c02 = ty7.c0(arrayList3);
            String M0 = qf6.M0(z6 ? 2131752715 : 2131752716, null);
            TextView textView = this.b;
            textView.setText(M0);
            uub.X(textView, z6 ? wtb.l8 : wtb.p7, this.a);
            int i24 = this.y;
            int i25 = this.x;
            this.x = 1;
            this.y = 0;
            int i26 = 0;
            while (i26 < b) {
                ArrayList[] arrayListArr4 = i26 == 0 ? arrayListArr3 : c02;
                int i27 = 0;
                while (i27 < 7) {
                    int i28 = (i10 + i27) % 7;
                    TextView[] textViewArr6 = this.h;
                    if (i27 == 0) {
                        z7 = z6;
                        textViewArr6[i27].setText(qf6.M0(2131752719, null));
                        arrayListArr = c02;
                        textViewArr = textViewArr3;
                    } else {
                        z7 = z6;
                        arrayListArr = c02;
                        String displayName = DayOfWeek.values()[i28].getDisplayName(TextStyle.FULL, qf6.D0().y);
                        StringBuilder sb = new StringBuilder();
                        textViewArr = textViewArr3;
                        sb.append(displayName.substring(0, 1).toUpperCase());
                        sb.append(displayName.substring(1));
                        textViewArr6[i27].setText(sb.toString());
                        textViewArr4[i27][0].setVisibility(z16 ? 0 : 4);
                        textViewArr4[i27][1].setVisibility(z16 ? 0 : 4);
                        textViewArr6[i27].setVisibility(z16 ? 0 : 4);
                    }
                    int i29 = 0;
                    while (true) {
                        if (i29 < (i27 == 0 ? 2 : 1)) {
                            TextView textView2 = i29 == 0 ? textViewArr4[i27][i26] : textViewArr[i26];
                            if (i27 == 0 && !z7 && i29 == 1) {
                                int i30 = 0;
                                while (true) {
                                    if (i30 >= arrayList3.size()) {
                                        i2 = -1;
                                        break;
                                    }
                                    i2 = ((TL_account.TL_businessWeeklyOpen) arrayList3.get(i30)).start_minute;
                                    if (i21 < i2) {
                                        break;
                                    } else {
                                        i30++;
                                    }
                                }
                                if (i2 == -1 && !arrayList3.isEmpty()) {
                                    i2 = ((TL_account.TL_businessWeeklyOpen) arrayList3.get(0)).start_minute;
                                }
                                if (i2 == -1) {
                                    textView2.setText(qf6.M0(2131752718, null));
                                    arrayList = arrayList3;
                                } else {
                                    int i31 = i2 < i21 ? (10080 - i21) + i2 : i2 - i21;
                                    if (i31 < i9) {
                                        arrayList = arrayList3;
                                        textView2.setText(qf6.G(i31, "BusinessHoursProfileOpensInMinutes", new Object[0]));
                                    } else {
                                        arrayList = arrayList3;
                                        if (i31 < 1440) {
                                            textViewArr2 = textViewArr4;
                                            textView2.setText(qf6.G((int) Math.ceil(i31 / 60.0f), "BusinessHoursProfileOpensInHours", new Object[0]));
                                        } else {
                                            textViewArr2 = textViewArr4;
                                            textView2.setText(qf6.G((int) Math.ceil((i31 / 60.0f) / 24.0f), "BusinessHoursProfileOpensInDays", new Object[0]));
                                        }
                                    }
                                }
                                textViewArr2 = textViewArr4;
                            } else {
                                arrayList = arrayList3;
                                textViewArr2 = textViewArr4;
                                if (z17) {
                                    textView2.setText(qf6.M0(2131752717, null));
                                } else if (arrayListArr4[i28].isEmpty()) {
                                    textView2.setText(qf6.M0(2131752718, null));
                                } else if (ty7.f0(arrayListArr4[i28])) {
                                    textView2.setText(qf6.M0(2131752714, null));
                                } else {
                                    StringBuilder sb2 = new StringBuilder();
                                    for (int i32 = 0; i32 < arrayListArr4[i28].size(); i32++) {
                                        if (i32 > 0) {
                                            sb2.append("\n");
                                        }
                                        sb2.append(arrayListArr4[i28].get(i32));
                                    }
                                    int size = arrayListArr4[i28].size();
                                    textView2.setText(sb2);
                                    if (i27 == 0) {
                                        this.x = Math.max(this.x, size);
                                        this.y = Math.max(this.y, textView2.getLineHeight() * size);
                                    }
                                }
                            }
                            i29++;
                            arrayList3 = arrayList;
                            textViewArr4 = textViewArr2;
                            i9 = 60;
                        }
                    }
                    i27++;
                    z6 = z7;
                    c02 = arrayListArr;
                    textViewArr3 = textViewArr;
                    i9 = 60;
                }
                i26++;
                textViewArr3 = textViewArr3;
                b = 2;
                i9 = 60;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.e.getLayoutParams();
            float f3 = 6.0f;
            layoutParams.topMargin = pl.M((this.x > 2 || uk2Var.getVisibility() == 0) ? 6.0f : 12.0f);
            if (this.x <= 2 && uk2Var.getVisibility() != 0) {
                f3 = 12.0f;
            }
            layoutParams.bottomMargin = pl.M(f3);
            layoutParams.gravity = ((this.x > 2 || uk2Var.getVisibility() == 0) ? 16 : 80) | (qf6.a0 ? 3 : 5);
            if (i25 == this.x && i24 == this.y) {
                return;
            }
            requestLayout();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.F) {
            Paint U0 = wtb.U0("paintDivider", this.a);
            if (U0 == null) {
                U0 = wtb.j0;
            }
            canvas.drawRect(pl.M(qf6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - pl.M(qf6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        if (!this.G) {
            int M2 = pl.M(60.0f);
            int i3 = this.x;
            uk2 uk2Var = this.r;
            if (i3 > 2 || uk2Var.getVisibility() == 0) {
                M = pl.M(uk2Var.getVisibility() == 0 ? 21.0f : 0.0f) + pl.M(15.0f) + this.y;
            } else {
                M = 0;
            }
            i2 = View.MeasureSpec.makeMeasureSpec(Math.max(M2, M) + (this.F ? 1 : 0), TLObject.FLAG_30);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        uk2 uk2Var = this.r;
        if (uk2Var == null || uk2Var.getVisibility() != 0) {
            return super.onTouchEvent(motionEvent);
        }
        float x = motionEvent.getX();
        ViewGroup[] viewGroupArr = this.f;
        float x2 = x - viewGroupArr[0].getX();
        FrameLayout frameLayout = this.e;
        float x3 = x2 - frameLayout.getX();
        FrameLayout frameLayout2 = this.s;
        return uk2Var.getClickBounds().contains((int) ((x3 - frameLayout2.getX()) - uk2Var.getX()), (int) ((((motionEvent.getY() - viewGroupArr[0].getY()) - frameLayout.getY()) - frameLayout2.getY()) - uk2Var.getY()));
    }

    public void setOnTimezoneSwitchClick(View.OnClickListener onClickListener) {
        uk2 uk2Var = this.r;
        if (uk2Var != null) {
            uk2Var.setOnClickListener(onClickListener);
        }
    }
}
