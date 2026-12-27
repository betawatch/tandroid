// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import j$.util.DesugarCollections;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zo4 implements fo9, xje, xv5, rwa, mo8, ie9, j45, ky6, uga, nda, uyb, no4, ud8, n42, sp9, y2f, ple {
    public final /* synthetic */ byte a;
    public Object b;

    public zo4(byte b) {
        this.a = b;
        switch (b) {
            case 12:
                this.b = t06.p();
                break;
            case 20:
                this.b = new te8();
                break;
            case 28:
                this.b = new Paint(2);
                break;
            default:
                this.b = new t05(5, 1.0f, false, (byte) 0);
                break;
        }
    }

    public static zo4 D(Object obj) {
        if (obj != null) {
            return new zo4(obj, (byte) 10);
        }
        yaf.i("instance cannot be null");
        return null;
    }

    @Override // j45
    public final void A() {
        jt1 jt1Var = (jt1) this.b;
        View view = jt1Var.a;
        if (view != null) {
            view.setPressed(false);
            jt1Var.a.setSelected(false);
        }
        View view2 = jt1Var.n;
        if (view2 == null || jt1Var.d) {
            return;
        }
        view2.callOnClick();
        jt1Var.d = true;
    }

    @Override // sp9
    public final boolean B(int i) {
        bq8 bq8Var = (bq8) this.b;
        j17 j17Var = bq8Var.N;
        return bq8Var.b.containsKey(j17Var != null ? Integer.valueOf(((t17) j17Var.e.get(i)).C) : ((x17) bq8Var.f.get(i)).B);
    }

    public final i77 C() {
        i77 i77Var = (i77) this.b;
        if (i77Var.a == null) {
            po6.j("media cannot be null.");
            return null;
        }
        if (!Double.isNaN(i77Var.d) && i77Var.d < 0.0d) {
            po6.j("startTime cannot be negative or NaN.");
            return null;
        }
        if (Double.isNaN(i77Var.e)) {
            po6.j("playbackDuration cannot be NaN.");
            return null;
        }
        if (!Double.isNaN(i77Var.f) && i77Var.f >= 0.0d) {
            return i77Var;
        }
        po6.j("preloadTime cannot be negative or Nan.");
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0355, code lost:
    
        if (r7.equals("HOME") == false) goto L167;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ViewGroup E(Activity activity, int i) {
        boolean z;
        String str;
        go8 go8Var;
        zm zmVar;
        int i2;
        String str2;
        io8 io8Var = (io8) this.b;
        ArrayList arrayList = io8Var.E1;
        ArrayList arrayList2 = io8Var.F1;
        boolean z2 = i != 0;
        if (z2) {
            go8 go8Var2 = new go8(activity);
            TextView textView = new TextView(activity);
            go8Var2.a = textView;
            int i3 = ord.A6;
            int i4 = io8.H1;
            krd krdVar = io8Var.K0;
            boolean z3 = io8Var.C1;
            qsd.X(textView, i3, krdVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((qo6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z4 = qo6.a0;
            go8Var2.addView(textView, tzg.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? z3 ? 17 : 64 : 72.0f, 10.0f, z4 ? 72.0f : z3 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            go8Var2.b = textView2;
            qsd.X(textView2, ord.t6, io8Var.K0);
            g19.x(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(qo6.a0 ? 5 : 3);
            boolean z5 = qo6.a0;
            go8Var2.addView(textView2, tzg.d(-2, -2.0f, z5 ? 5 : 3, z5 ? z3 ? 17 : 64 : 72.0f, 35.0f, z5 ? 72.0f : z3 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            go8Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            qsd.s(imageView, ord.g6, io8Var.K0, PorterDuff.Mode.MULTIPLY);
            boolean z6 = qo6.a0;
            go8Var2.addView(imageView, tzg.d(-2, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 20.0f, 20.0f, z6 ? 20.0f : 0.0f, 0.0f));
            go8Var = go8Var2;
            if (!z3) {
                Switch r8 = new Switch(activity, null);
                go8Var2.d = r8;
                int i5 = ord.G6;
                int i6 = ord.H6;
                int i7 = ord.X5;
                r8.d(i5, i6, i7, i7);
                go8Var2.addView(r8, tzg.d(37, 40.0f, (qo6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                go8Var = go8Var2;
            }
        } else {
            ?? ho8Var = new ho8(activity);
            ho8Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = io8Var.G1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((zm) arrayList2.get(0)).c(true);
                z = false;
            } else {
                TLRPC.UserStatus userStatus = tL_userContact_old2.status;
                if (userStatus == null || userStatus.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = qo6.d0(io8Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            je0 je0Var = new je0((krd) null);
            je0Var.s(an.M(30.0f));
            je0Var.q(tL_userContact_old2);
            vg0 vg0Var = new vg0(activity);
            vg0Var.setRoundRadius(an.M(40.0f));
            vg0Var.g(tL_userContact_old2, je0Var);
            ho8Var.addView(vg0Var, tzg.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            g19.w(textView3, 1, 17.0f);
            qsd.X(textView3, ord.d5, io8Var.K0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(b03.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            ho8Var.addView(textView3, tzg.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            go8Var = ho8Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                qsd.X(textView4, ord.l5, io8Var.K0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                ho8Var.addView(textView4, tzg.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                go8Var = ho8Var;
            }
        }
        if (z2) {
            go8 go8Var3 = go8Var;
            int i8 = io8Var.y1;
            char c = 2;
            if (i < i8 || i >= io8Var.z1) {
                zmVar = (zm) arrayList.get(i - io8Var.A1);
                int i9 = zmVar.c;
                if (i9 == 1) {
                    i2 = R.drawable.msg_mention;
                } else if (i9 == 2) {
                    i2 = R.drawable.msg_location;
                } else if (i9 == 3) {
                    i2 = R.drawable.msg_link;
                } else {
                    if (i9 != 4) {
                        if (i9 == 5) {
                            i2 = R.drawable.msg_calendar2;
                        } else if (i9 == 6) {
                            i2 = "ORG".equalsIgnoreCase(zmVar.a(true)) ? R.drawable.msg_work : R.drawable.msg_jobtitle;
                        }
                    }
                    i2 = R.drawable.msg_info;
                }
            } else {
                zmVar = (zm) arrayList2.get(i - i8);
                i2 = R.drawable.msg_calls;
            }
            boolean z7 = i != io8Var.x1 - 1;
            go8Var3.a.setText(zmVar.c(true));
            TextView textView5 = go8Var3.b;
            int i10 = zmVar.c;
            if (i10 == 4) {
                str2 = qo6.M0(2131751710, null);
            } else if (i10 == 3) {
                str2 = qo6.M0(2131751704, null);
            } else if (i10 == 5) {
                str2 = qo6.M0(2131751726, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(zmVar.a(true)) ? qo6.M0(2131751715, null) : qo6.M0(2131751714, null);
            } else {
                int indexOf = zmVar.b.indexOf(58);
                if (indexOf < 0) {
                    str2 = "";
                } else {
                    String substring = zmVar.b.substring(0, indexOf);
                    if (zmVar.c != 20) {
                        String[] split = substring.split(";");
                        for (int i11 = 0; i11 < split.length; i11++) {
                            if (split[i11].indexOf(61) < 0) {
                                substring = split[i11];
                            }
                        }
                        if (substring.startsWith("X-")) {
                            substring = substring.substring(2);
                        }
                        switch (substring.hashCode()) {
                            case -2015525726:
                                if (substring.equals("MOBILE")) {
                                    c = 0;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2064738:
                                if (substring.equals("CELL")) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2223327:
                                break;
                            case 2464291:
                                if (substring.equals("PREF")) {
                                    c = 3;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2670353:
                                if (substring.equals("WORK")) {
                                    c = 4;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 75532016:
                                if (substring.equals("OTHER")) {
                                    c = 5;
                                    break;
                                }
                                c = 65535;
                                break;
                            default:
                                c = 65535;
                                break;
                        }
                        switch (c) {
                            case 0:
                            case 1:
                                substring = qo6.M0(2131746856, null);
                                break;
                            case 2:
                                substring = qo6.M0(2131746858, null);
                                break;
                            case 3:
                                substring = qo6.M0(2131746857, null);
                                break;
                            case 4:
                                substring = qo6.M0(2131746846, null);
                                break;
                            case 5:
                                substring = qo6.M0(2131746847, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = go8Var3.d;
            if (r2 != null) {
                r2.c(zmVar.d, false);
            }
            go8Var3.c.setImageResource(i2);
            go8Var3.e = z7;
            go8Var3.setWillNotDraw(!z7);
        }
        return go8Var;
    }

    @Override // nda
    public final fv6 F() {
        return null;
    }

    public final zo4 G(cw5 cw5Var) {
        lc6 lc6Var = (lc6) this.b;
        LatLng latLng = new LatLng(cw5Var.a, cw5Var.b);
        lc6Var.getClass();
        double d = lc6Var.b;
        double d2 = latLng.a;
        lc6Var.b = Math.min(d, d2);
        lc6Var.c = Math.max(lc6Var.c, d2);
        boolean isNaN = Double.isNaN(lc6Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            lc6Var.d = d3;
            lc6Var.e = d3;
            return this;
        }
        double d4 = lc6Var.d;
        double d5 = lc6Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                lc6Var.d = d3;
                return this;
            }
            lc6Var.e = d3;
        }
        return this;
    }

    @Override // nda
    public final fv6 H() {
        return null;
    }

    @Override // n42
    public final boolean I() {
        return false;
    }

    @Override // nda
    public final boolean J(int i) {
        return true;
    }

    @Override // n42
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        t42 t42Var;
        rh8 rh8Var = (rh8) this.b;
        if (rh8Var.getParentActivity() == null || (t42Var = rh8Var.V0) == null) {
            return;
        }
        if (i != 8) {
            if (i != 7) {
                t42Var.X(i);
                rh8Var.Q1(i);
                return;
            }
            t42Var.V(true);
        }
        HashMap<Object, Object> selectedPhotos = rh8Var.V0.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = rh8Var.V0.s1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            t17 t17Var = (t17) selectedPhotos.get(selectedPhotosOrder.get(i4));
            vpa vpaVar = new vpa();
            String str = t17Var.h;
            if (str != null) {
                vpaVar.c = str;
            } else {
                vpaVar.c = t17Var.I;
            }
            arrayList.add(vpaVar);
            t17Var.e();
        }
        rh8Var.R1(arrayList);
    }

    public final void K() {
        ((ay4) this.b).d.R();
    }

    @Override // n42
    public final boolean K0() {
        return false;
    }

    @Override // nda
    public final void L(ArrayList arrayList) {
        ue7 ue7Var = (ue7) this.b;
        String str = ue7Var.d0;
        if (str != null) {
            ue7Var.U(str, ue7Var.g0, ue7Var.h0, ue7Var.f0, ue7Var.e0);
        }
    }

    @Override // ud8
    public final void N1(float f) {
        qub qubVar = (qub) this.b;
        rn8.e(qubVar.l1).k(String.valueOf(p31.a.indexOf(qubVar.s0.getCurrentBrush())), f);
        l0c l0cVar = qubVar.g1;
        l0cVar.c = f;
        qubVar.y0(l0cVar, null, false);
    }

    @Override // no4
    public final boolean b() {
        return !((y08) this.b).Q;
    }

    @Override // ky6
    public final Object c(Object obj, Object obj2) {
        return ((g15) this.b).apply(obj2);
    }

    @Override // fo9
    public final boolean d(float f, float f2, int i, View view) {
        op4 op4Var = (op4) this.b;
        if (view instanceof rxa) {
            op4Var.f(((rxa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof uxa) {
            op4Var.f(((uxa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof nxa) {
            op4Var.f(((nxa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof l13) {
            op4Var.f(((l13) view).getMessageObject(), view, 0);
            return true;
        }
        if (view instanceof vl3) {
            if (!op4Var.s0.z()) {
                vl3 vl3Var = (vl3) view;
                if (vl3Var.W(f)) {
                    op4Var.m0.D(vl3Var);
                    return true;
                }
            }
            op4Var.f(((vl3) view).getMessage(), view, 0);
        }
        return true;
    }

    @Override // sp9
    public final void e(boolean z) {
        yw5 yw5Var;
        bq8 bq8Var = (bq8) this.b;
        bq8Var.a0 = z ? (byte) 1 : (byte) 0;
        if (z) {
            yw5Var = ((e) bq8Var).parentLayout;
            yw5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        bq8Var.O.j1(true);
    }

    @Override // no4
    public final void f() {
        ((y08) this.b).x();
    }

    @Override // fo9
    public final void g() {
        ((op4) this.b).m0.finish();
    }

    @Override // ud8
    public final float get() {
        qub qubVar = (qub) this.b;
        p31 currentBrush = qubVar.s0.getCurrentBrush();
        int i = qubVar.l1;
        return currentBrush == null ? rn8.e(i).i : rn8.e(i).f(String.valueOf(p31.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // uga
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        kb3 kb3Var = (kb3) this.b;
        sb.append((Object) kb3Var.a.getText());
        sb.append(" ");
        sb.append((Object) kb3Var.b.getText());
        return sb.toString();
    }

    @Override // mo8
    public final void h(ArrayList arrayList) {
        ((e06) this.b).e(arrayList, false);
    }

    @Override // uga
    public final int h0() {
        return 0;
    }

    @Override // no4
    public final boolean i(qo4 qo4Var) {
        return false;
    }

    @Override // xje
    public final void invalidate() {
        ((mu4) this.b).p.invalidate();
    }

    @Override // fo9
    public final void j(float f) {
        ((op4) this.b).m0.l(f);
    }

    @Override // y2f
    public final void j0(Canvas canvas, m2f m2fVar) {
        Paint paint = (Paint) this.b;
        paint.setAlpha(m2fVar.a);
        canvas.save();
        canvas.concat(m2fVar.c);
        canvas.drawBitmap(m2fVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override // nda
    public final void k(int i) {
        ((ue7) this.b).f();
    }

    @Override // no4
    public final boolean l() {
        return false;
    }

    @Override // sp9
    public final boolean m(int i) {
        return ((bq8) this.b).P.d(i) == 0;
    }

    @Override // n42
    public final void m0() {
        an.x1(((rh8) this.b).fragmentView.findFocus());
    }

    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    @Override // uga
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(boolean z, float f) {
        int i;
        float B;
        int i2;
        int i3;
        kb3 kb3Var = (kb3) this.b;
        if (f <= 0.25f) {
            B = w50.B(f, 0.25f, 536576.0f, 512000.0f);
        } else {
            float f2 = f - 0.25f;
            if (f2 < 0.25f) {
                B = w50.B(f2, 0.25f, 9437184.0f, 1048576.0f);
            } else {
                float f3 = f2 - 0.25f;
                if (f3 > 0.25f) {
                    i = (int) ((((f3 - 0.25f) / 0.25f) * 1.9922944E9f) + 1.048576E8f);
                    long j = i;
                    kb3Var.b.setText(qo6.a0("AutodownloadSizeLimitUpTo", null, 2131753726, an.j0(j, false, false)));
                    kb3Var.d = j;
                    lod[] lodVarArr = kb3Var.h;
                    AnimatorSet[] animatorSetArr = kb3Var.n;
                    i2 = kb3Var.e;
                    i3 = kb3Var.r.videosRow;
                    if (i2 != i3) {
                        kb3Var.f.setText(qo6.a0("AutoDownloadPreloadVideoInfo", null, 2131753764, an.j0(j, false, false)));
                        boolean z2 = i > 2097152;
                        if (z2 != lodVarArr[0].isEnabled()) {
                            ArrayList arrayList = new ArrayList();
                            lodVarArr[0].e(arrayList, z2);
                            AnimatorSet animatorSet = animatorSetArr[0];
                            if (animatorSet != null) {
                                animatorSet.cancel();
                                animatorSetArr[0] = null;
                            }
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSetArr[0] = animatorSet2;
                            animatorSet2.playTogether(arrayList);
                            animatorSetArr[0].addListener(new qi2((Object) kb3Var, (byte) 9));
                            animatorSetArr[0].setDuration(150L);
                            animatorSetArr[0].start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                B = w50.B(f3, 0.25f, 9.437184E7f, 1.048576E7f);
            }
        }
        i = (int) B;
        long j2 = i;
        kb3Var.b.setText(qo6.a0("AutodownloadSizeLimitUpTo", null, 2131753726, an.j0(j2, false, false)));
        kb3Var.d = j2;
        lod[] lodVarArr2 = kb3Var.h;
        AnimatorSet[] animatorSetArr2 = kb3Var.n;
        i2 = kb3Var.e;
        i3 = kb3Var.r.videosRow;
        if (i2 != i3) {
        }
    }

    @Override // j45
    public final boolean onDown(MotionEvent motionEvent) {
        jt1 jt1Var = (jt1) this.b;
        View view = jt1Var.a;
        if (view != null) {
            view.setPressed(true);
            jt1Var.a.setSelected(true);
            jt1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override // j45
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // j45
    public final void onLongPress(MotionEvent motionEvent) {
        jt1 jt1Var = (jt1) this.b;
        rx1 rx1Var = jt1Var.x;
        if (jt1Var.a != null) {
            rx1Var.p9 = xf0.b(rx1Var, jt1Var.w, rx1Var.q6, rx1Var.c(), rx1Var.Na);
            o8 o8Var = rx1Var.p9;
            if (o8Var != null) {
                jt1Var.b = o8Var;
                o8Var.setOnDismissListener(new z6(jt1Var, (byte) 3));
                rx1Var.E0.I0();
                rx1Var.G0.R = false;
                ImageView imageView = jt1Var.w;
                rx1Var.ac(imageView);
                rx1Var.F6(false, imageView != rx1Var.C1, 0.3f);
                rx1Var.P7(false);
                bv1 bv1Var = rx1Var.S3;
                if (bv1Var != null) {
                    bv1Var.d(1, true);
                }
                UndoView undoView = rx1Var.R3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                eu1 eu1Var = rx1Var.e0;
                if (eu1Var == null || eu1Var.getEditField() == null) {
                    return;
                }
                rx1Var.e0.getEditField().setAllowDrawCursor(false);
            }
        }
    }

    @Override // j45
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // j45
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        jt1 jt1Var = (jt1) this.b;
        if (jt1Var.e || (view = jt1Var.a) == null) {
            return false;
        }
        view.callOnClick();
        jt1Var.e = true;
        return true;
    }

    @Override // ple
    public final void onStateChanged(boolean z, int i) {
        n39 n39Var = (n39) this.b;
        m39 m39Var = n39Var.P;
        an.r(m39Var);
        rle rleVar = n39Var.H;
        if (rleVar == null || !rleVar.c0()) {
            return;
        }
        an.h3(m39Var);
    }

    @Override // ple
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // ple
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((n39) this.b).h();
    }

    @Override // uyb
    public final /* synthetic */ jyb p(int i, int i2, byte[] bArr) {
        return ayb.d(this, bArr, i2);
    }

    @Override // no4
    public final int r(int i) {
        return 0;
    }

    @Override // n42
    public final void s(o1 o1Var) {
        o1Var.run();
    }

    @Override // rwa
    public final boolean s0() {
        if (!an.H3()) {
            return true;
        }
        ((pl5) this.b).Y0().k(0L, 33, null, null, null, null);
        return true;
    }

    @Override // no4
    public final void t(oo4 oo4Var, boolean z) {
        zt1 zt1Var = ((y08) this.b).x;
        if (zt1Var != null) {
            zt1Var.E(oo4Var.a);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 11:
                rwb rwbVar = rwb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((la) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            default:
                return super.toString();
        }
    }

    @Override // uyb
    public final void u(byte[] bArr, int i, int i2, tyb tybVar, fy2 fy2Var) {
        f93 a;
        te8 te8Var = (te8) this.b;
        te8Var.L(i2 + i, bArr);
        te8Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (te8Var.a() > 0) {
            i4h.e("Incomplete Mp4Webvtt Top Level box header found.", te8Var.a() >= 8);
            int m = te8Var.m() - 8;
            if (te8Var.m() == 1987343459) {
                CharSequence charSequence = null;
                e93 e93Var = null;
                while (m > 0) {
                    i4h.e("Incomplete vtt cue box header found.", m >= 8);
                    int m2 = te8Var.m();
                    int m3 = te8Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = te8Var.a;
                    int i4 = te8Var.b;
                    String str = ghe.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    te8Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        y6f y6fVar = new y6f();
                        z6f.e(str2, y6fVar);
                        e93Var = y6fVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = z6f.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (e93Var != null) {
                    e93Var.a = charSequence;
                    e93Var.b = null;
                    a = e93Var.a();
                } else {
                    Pattern pattern = z6f.a;
                    y6f y6fVar2 = new y6f();
                    y6fVar2.c = charSequence;
                    a = y6fVar2.a().a();
                }
                arrayList.add(a);
            } else {
                te8Var.O(m);
            }
        }
        fy2Var.accept(new i93(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // sp9
    public final void v(View view, boolean z) {
        if (z == ((bq8) this.b).b0 && (view instanceof uo8)) {
            uo8 uo8Var = (uo8) view;
            uo8Var.y.c(uo8Var);
        }
    }

    @Override // uyb
    public final int w() {
        return 2;
    }

    @Override // mo8
    public final void x0() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((e06) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final jc5 y() {
        lc6 lc6Var = (lc6) this.b;
        g4h.j("no included points", !Double.isNaN(lc6Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(lc6Var.b, lc6Var.d), new LatLng(lc6Var.c, lc6Var.e));
        jc5 jc5Var = new jc5();
        jc5Var.a = latLngBounds;
        return jc5Var;
    }

    @Override // ple
    public final void onRenderedFirstFrame() {
    }

    @Override // n42
    public final void N() {
    }

    @Override // uyb
    public final void reset() {
    }

    @Override // uga
    public final void x() {
    }

    @Override // rwa
    public final void z() {
    }

    @Override // n42
    public final void E0(TLRPC.User user) {
    }

    @Override // no4
    public final void a(float f) {
    }

    @Override // no4
    public final void n(int i) {
    }

    @Override // ple
    public final void onRenderedFirstFrame(nl nlVar) {
    }

    @Override // ple
    public final void onSeekFinished(nl nlVar) {
    }

    @Override // ple
    public final void onSeekStarted(nl nlVar) {
    }

    @Override // n42
    public final void z0(Object obj) {
    }

    @Override // je9
    public final Object get() {
        return this.b;
    }

    @Override // ple
    public final void onError(rle rleVar, Exception exc) {
    }

    @Override // no4
    public final void q(int i, int i2) {
    }

    public /* synthetic */ zo4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public zo4(MediaInfo mediaInfo) {
        this.a = (byte) 18;
        i77 i77Var = new i77(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = i77Var;
        } else {
            po6.j("media cannot be null.");
            throw null;
        }
    }

    public zo4(JSONObject jSONObject) {
        this.a = (byte) 18;
        this.b = new i77(jSONObject);
    }

    public /* synthetic */ zo4(byte b, boolean z) {
        this.a = b;
    }

    public zo4(Context context, sa7 sa7Var) {
        this.a = (byte) 17;
        ra7 ra7Var = ((ia7) sa7Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new e27(context, ra7Var);
        } else {
            this.b = new d27(context, ra7Var);
        }
    }

    @Override // ple
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // n42
    public final void A0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
