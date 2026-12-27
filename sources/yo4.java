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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yo4 implements gn9, iie, vv5, rva, mn8, id9, i45, wx6, vfa, oca, nxb, mo4, uc8, m42, to9, j1f, ake {
    public final /* synthetic */ byte a;
    public Object b;

    public yo4(byte b) {
        this.a = b;
        switch (b) {
            case 12:
                this.b = r06.p();
                break;
            case 20:
                this.b = new td8();
                break;
            case 28:
                this.b = new Paint(2);
                break;
            default:
                this.b = new s05(5, 1.0f, false, (byte) 0);
                break;
        }
    }

    public static yo4 D(Object obj) {
        if (obj != null) {
            return new yo4(obj, (byte) 10);
        }
        j9f.i("instance cannot be null");
        return null;
    }

    @Override // i45
    public final void A() {
        it1 it1Var = (it1) this.b;
        View view = it1Var.a;
        if (view != null) {
            view.setPressed(false);
            it1Var.a.setSelected(false);
        }
        View view2 = it1Var.n;
        if (view2 == null || it1Var.d) {
            return;
        }
        view2.callOnClick();
        it1Var.d = true;
    }

    @Override // to9
    public final boolean B(int i) {
        bp8 bp8Var = (bp8) this.b;
        v07 v07Var = bp8Var.N;
        return bp8Var.b.containsKey(v07Var != null ? Integer.valueOf(((f17) v07Var.e.get(i)).C) : ((j17) bp8Var.f.get(i)).B);
    }

    public final u67 C() {
        u67 u67Var = (u67) this.b;
        if (u67Var.a == null) {
            no6.j("media cannot be null.");
            return null;
        }
        if (!Double.isNaN(u67Var.d) && u67Var.d < 0.0d) {
            no6.j("startTime cannot be negative or NaN.");
            return null;
        }
        if (Double.isNaN(u67Var.e)) {
            no6.j("playbackDuration cannot be NaN.");
            return null;
        }
        if (!Double.isNaN(u67Var.f) && u67Var.f >= 0.0d) {
            return u67Var;
        }
        no6.j("preloadTime cannot be negative or Nan.");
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
        gn8 gn8Var;
        zm zmVar;
        int i2;
        String str2;
        in8 in8Var = (in8) this.b;
        ArrayList arrayList = in8Var.E1;
        ArrayList arrayList2 = in8Var.F1;
        boolean z2 = i != 0;
        if (z2) {
            gn8 gn8Var2 = new gn8(activity);
            TextView textView = new TextView(activity);
            gn8Var2.a = textView;
            int i3 = fqd.A6;
            int i4 = in8.H1;
            bqd bqdVar = in8Var.K0;
            boolean z3 = in8Var.C1;
            hrd.X(textView, i3, bqdVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((oo6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z4 = oo6.a0;
            gn8Var2.addView(textView, hyg.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? z3 ? 17 : 64 : 72.0f, 10.0f, z4 ? 72.0f : z3 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            gn8Var2.b = textView2;
            hrd.X(textView2, fqd.t6, in8Var.K0);
            g09.x(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(oo6.a0 ? 5 : 3);
            boolean z5 = oo6.a0;
            gn8Var2.addView(textView2, hyg.d(-2, -2.0f, z5 ? 5 : 3, z5 ? z3 ? 17 : 64 : 72.0f, 35.0f, z5 ? 72.0f : z3 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            gn8Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            hrd.s(imageView, fqd.g6, in8Var.K0, PorterDuff.Mode.MULTIPLY);
            boolean z6 = oo6.a0;
            gn8Var2.addView(imageView, hyg.d(-2, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 20.0f, 20.0f, z6 ? 20.0f : 0.0f, 0.0f));
            gn8Var = gn8Var2;
            if (!z3) {
                Switch r8 = new Switch(activity, null);
                gn8Var2.d = r8;
                int i5 = fqd.G6;
                int i6 = fqd.H6;
                int i7 = fqd.X5;
                r8.d(i5, i6, i7, i7);
                gn8Var2.addView(r8, hyg.d(37, 40.0f, (oo6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                gn8Var = gn8Var2;
            }
        } else {
            ?? hn8Var = new hn8(activity);
            hn8Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = in8Var.G1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((zm) arrayList2.get(0)).c(true);
                z = false;
            } else {
                TLRPC.UserStatus userStatus = tL_userContact_old2.status;
                if (userStatus == null || userStatus.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = oo6.d0(in8Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            je0 je0Var = new je0((bqd) null);
            je0Var.s(an.M(30.0f));
            je0Var.q(tL_userContact_old2);
            vg0 vg0Var = new vg0(activity);
            vg0Var.setRoundRadius(an.M(40.0f));
            vg0Var.g(tL_userContact_old2, je0Var);
            hn8Var.addView(vg0Var, hyg.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            g09.w(textView3, 1, 17.0f);
            hrd.X(textView3, fqd.d5, in8Var.K0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(a03.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            hn8Var.addView(textView3, hyg.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            gn8Var = hn8Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                hrd.X(textView4, fqd.l5, in8Var.K0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                hn8Var.addView(textView4, hyg.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                gn8Var = hn8Var;
            }
        }
        if (z2) {
            gn8 gn8Var3 = gn8Var;
            int i8 = in8Var.y1;
            char c = 2;
            if (i < i8 || i >= in8Var.z1) {
                zmVar = (zm) arrayList.get(i - in8Var.A1);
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
            boolean z7 = i != in8Var.x1 - 1;
            gn8Var3.a.setText(zmVar.c(true));
            TextView textView5 = gn8Var3.b;
            int i10 = zmVar.c;
            if (i10 == 4) {
                str2 = oo6.M0(2131751710, null);
            } else if (i10 == 3) {
                str2 = oo6.M0(2131751704, null);
            } else if (i10 == 5) {
                str2 = oo6.M0(2131751726, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(zmVar.a(true)) ? oo6.M0(2131751715, null) : oo6.M0(2131751714, null);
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
                                substring = oo6.M0(2131746856, null);
                                break;
                            case 2:
                                substring = oo6.M0(2131746858, null);
                                break;
                            case 3:
                                substring = oo6.M0(2131746857, null);
                                break;
                            case 4:
                                substring = oo6.M0(2131746846, null);
                                break;
                            case 5:
                                substring = oo6.M0(2131746847, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = gn8Var3.d;
            if (r2 != null) {
                r2.c(zmVar.d, false);
            }
            gn8Var3.c.setImageResource(i2);
            gn8Var3.e = z7;
            gn8Var3.setWillNotDraw(!z7);
        }
        return gn8Var;
    }

    @Override // oca
    public final dv6 F() {
        return null;
    }

    public final yo4 G(aw5 aw5Var) {
        jc6 jc6Var = (jc6) this.b;
        LatLng latLng = new LatLng(aw5Var.a, aw5Var.b);
        jc6Var.getClass();
        double d = jc6Var.b;
        double d2 = latLng.a;
        jc6Var.b = Math.min(d, d2);
        jc6Var.c = Math.max(jc6Var.c, d2);
        boolean isNaN = Double.isNaN(jc6Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            jc6Var.d = d3;
            jc6Var.e = d3;
            return this;
        }
        double d4 = jc6Var.d;
        double d5 = jc6Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                jc6Var.d = d3;
                return this;
            }
            jc6Var.e = d3;
        }
        return this;
    }

    @Override // oca
    public final dv6 H() {
        return null;
    }

    @Override // m42
    public final boolean I() {
        return false;
    }

    @Override // m42
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s42 s42Var;
        rg8 rg8Var = (rg8) this.b;
        if (rg8Var.getParentActivity() == null || (s42Var = rg8Var.V0) == null) {
            return;
        }
        if (i != 8) {
            if (i != 7) {
                s42Var.X(i);
                rg8Var.Q1(i);
                return;
            }
            s42Var.V(true);
        }
        HashMap<Object, Object> selectedPhotos = rg8Var.V0.s1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = rg8Var.V0.s1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            f17 f17Var = (f17) selectedPhotos.get(selectedPhotosOrder.get(i4));
            woa woaVar = new woa();
            String str = f17Var.h;
            if (str != null) {
                woaVar.c = str;
            } else {
                woaVar.c = f17Var.I;
            }
            arrayList.add(woaVar);
            f17Var.e();
        }
        rg8Var.R1(arrayList);
    }

    @Override // oca
    public final boolean J(int i) {
        return true;
    }

    @Override // m42
    public final boolean J0() {
        return false;
    }

    public final void K() {
        ((zx4) this.b).d.R();
    }

    @Override // oca
    public final void L(ArrayList arrayList) {
        ge7 ge7Var = (ge7) this.b;
        String str = ge7Var.d0;
        if (str != null) {
            ge7Var.U(str, ge7Var.g0, ge7Var.h0, ge7Var.f0, ge7Var.e0);
        }
    }

    @Override // uc8
    public final void M1(float f) {
        rtb rtbVar = (rtb) this.b;
        rm8.e(rtbVar.l1).k(String.valueOf(o31.a.indexOf(rtbVar.s0.getCurrentBrush())), f);
        ezb ezbVar = rtbVar.g1;
        ezbVar.c = f;
        rtbVar.y0(ezbVar, null, false);
    }

    @Override // mo4
    public final boolean b() {
        return !((k08) this.b).Q;
    }

    @Override // wx6
    public final Object c(Object obj, Object obj2) {
        return ((f15) this.b).apply(obj2);
    }

    @Override // gn9
    public final boolean d(float f, float f2, int i, View view) {
        np4 np4Var = (np4) this.b;
        if (view instanceof rwa) {
            np4Var.f(((rwa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof uwa) {
            np4Var.f(((uwa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof nwa) {
            np4Var.f(((nwa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof k13) {
            np4Var.f(((k13) view).getMessageObject(), view, 0);
            return true;
        }
        if (view instanceof ul3) {
            if (!np4Var.s0.z()) {
                ul3 ul3Var = (ul3) view;
                if (ul3Var.W(f)) {
                    np4Var.m0.D(ul3Var);
                    return true;
                }
            }
            np4Var.f(((ul3) view).getMessage(), view, 0);
        }
        return true;
    }

    @Override // to9
    public final void e(boolean z) {
        ww5 ww5Var;
        bp8 bp8Var = (bp8) this.b;
        bp8Var.a0 = z ? (byte) 1 : (byte) 0;
        if (z) {
            ww5Var = ((e) bp8Var).parentLayout;
            ww5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        bp8Var.O.j1(true);
    }

    @Override // mo4
    public final void f() {
        ((k08) this.b).x();
    }

    @Override // gn9
    public final void g() {
        ((np4) this.b).m0.finish();
    }

    @Override // vfa
    public final int g0() {
        return 0;
    }

    @Override // uc8
    public final float get() {
        rtb rtbVar = (rtb) this.b;
        o31 currentBrush = rtbVar.s0.getCurrentBrush();
        int i = rtbVar.l1;
        return currentBrush == null ? rm8.e(i).i : rm8.e(i).f(String.valueOf(o31.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // vfa
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        jb3 jb3Var = (jb3) this.b;
        sb.append((Object) jb3Var.a.getText());
        sb.append(" ");
        sb.append((Object) jb3Var.b.getText());
        return sb.toString();
    }

    @Override // mn8
    public final void h(ArrayList arrayList) {
        ((c06) this.b).e(arrayList, false);
    }

    @Override // mo4
    public final boolean i(po4 po4Var) {
        return false;
    }

    @Override // j1f
    public final void i0(Canvas canvas, x0f x0fVar) {
        Paint paint = (Paint) this.b;
        paint.setAlpha(x0fVar.a);
        canvas.save();
        canvas.concat(x0fVar.c);
        canvas.drawBitmap(x0fVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override // iie
    public final void invalidate() {
        ((lu4) this.b).p.invalidate();
    }

    @Override // gn9
    public final void j(float f) {
        ((np4) this.b).m0.l(f);
    }

    @Override // oca
    public final void k(int i) {
        ((ge7) this.b).f();
    }

    @Override // mo4
    public final boolean l() {
        return false;
    }

    @Override // m42
    public final void l0() {
        an.x1(((rg8) this.b).fragmentView.findFocus());
    }

    @Override // to9
    public final boolean m(int i) {
        return ((bp8) this.b).P.d(i) == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    @Override // vfa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(boolean z, float f) {
        int i;
        float B;
        int i2;
        int i3;
        jb3 jb3Var = (jb3) this.b;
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
                    jb3Var.b.setText(oo6.a0("AutodownloadSizeLimitUpTo", null, 2131753726, an.j0(j, false, false)));
                    jb3Var.d = j;
                    cnd[] cndVarArr = jb3Var.h;
                    AnimatorSet[] animatorSetArr = jb3Var.n;
                    i2 = jb3Var.e;
                    i3 = jb3Var.r.videosRow;
                    if (i2 != i3) {
                        jb3Var.f.setText(oo6.a0("AutoDownloadPreloadVideoInfo", null, 2131753764, an.j0(j, false, false)));
                        boolean z2 = i > 2097152;
                        if (z2 != cndVarArr[0].isEnabled()) {
                            ArrayList arrayList = new ArrayList();
                            cndVarArr[0].e(arrayList, z2);
                            AnimatorSet animatorSet = animatorSetArr[0];
                            if (animatorSet != null) {
                                animatorSet.cancel();
                                animatorSetArr[0] = null;
                            }
                            AnimatorSet animatorSet2 = new AnimatorSet();
                            animatorSetArr[0] = animatorSet2;
                            animatorSet2.playTogether(arrayList);
                            animatorSetArr[0].addListener(new pi2((Object) jb3Var, (byte) 9));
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
        jb3Var.b.setText(oo6.a0("AutodownloadSizeLimitUpTo", null, 2131753726, an.j0(j2, false, false)));
        jb3Var.d = j2;
        cnd[] cndVarArr2 = jb3Var.h;
        AnimatorSet[] animatorSetArr2 = jb3Var.n;
        i2 = jb3Var.e;
        i3 = jb3Var.r.videosRow;
        if (i2 != i3) {
        }
    }

    @Override // i45
    public final boolean onDown(MotionEvent motionEvent) {
        it1 it1Var = (it1) this.b;
        View view = it1Var.a;
        if (view != null) {
            view.setPressed(true);
            it1Var.a.setSelected(true);
            it1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override // i45
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // i45
    public final void onLongPress(MotionEvent motionEvent) {
        it1 it1Var = (it1) this.b;
        qx1 qx1Var = it1Var.x;
        if (it1Var.a != null) {
            qx1Var.p9 = xf0.b(qx1Var, it1Var.w, qx1Var.q6, qx1Var.c(), qx1Var.Na);
            o8 o8Var = qx1Var.p9;
            if (o8Var != null) {
                it1Var.b = o8Var;
                o8Var.setOnDismissListener(new z6(it1Var, (byte) 3));
                qx1Var.E0.I0();
                qx1Var.G0.R = false;
                ImageView imageView = it1Var.w;
                qx1Var.ac(imageView);
                qx1Var.F6(false, imageView != qx1Var.C1, 0.3f);
                qx1Var.P7(false);
                av1 av1Var = qx1Var.S3;
                if (av1Var != null) {
                    av1Var.d(1, true);
                }
                UndoView undoView = qx1Var.R3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                du1 du1Var = qx1Var.e0;
                if (du1Var == null || du1Var.getEditField() == null) {
                    return;
                }
                qx1Var.e0.getEditField().setAllowDrawCursor(false);
            }
        }
    }

    @Override // i45
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // i45
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        it1 it1Var = (it1) this.b;
        if (it1Var.e || (view = it1Var.a) == null) {
            return false;
        }
        view.callOnClick();
        it1Var.e = true;
        return true;
    }

    @Override // ake
    public final void onStateChanged(boolean z, int i) {
        n29 n29Var = (n29) this.b;
        m29 m29Var = n29Var.P;
        an.r(m29Var);
        cke ckeVar = n29Var.H;
        if (ckeVar == null || !ckeVar.c0()) {
            return;
        }
        an.h3(m29Var);
    }

    @Override // ake
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // ake
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((n29) this.b).h();
    }

    @Override // nxb
    public final /* synthetic */ dxb p(int i, int i2, byte[] bArr) {
        return uwb.d(this, bArr, i2);
    }

    @Override // mo4
    public final int r(int i) {
        return 0;
    }

    @Override // rva
    public final boolean r0() {
        if (!an.H3()) {
            return true;
        }
        ((nl5) this.b).Y0().k(0L, 33, null, null, null, null);
        return true;
    }

    @Override // m42
    public final void s(o1 o1Var) {
        o1Var.run();
    }

    @Override // mo4
    public final void t(no4 no4Var, boolean z) {
        yt1 yt1Var = ((k08) this.b).x;
        if (yt1Var != null) {
            yt1Var.E(no4Var.a);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 11:
                tvb tvbVar = tvb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((la) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            default:
                return super.toString();
        }
    }

    @Override // nxb
    public final void u(byte[] bArr, int i, int i2, mxb mxbVar, ey2 ey2Var) {
        e93 a;
        td8 td8Var = (td8) this.b;
        td8Var.L(i2 + i, bArr);
        td8Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (td8Var.a() > 0) {
            v2h.e("Incomplete Mp4Webvtt Top Level box header found.", td8Var.a() >= 8);
            int m = td8Var.m() - 8;
            if (td8Var.m() == 1987343459) {
                CharSequence charSequence = null;
                d93 d93Var = null;
                while (m > 0) {
                    v2h.e("Incomplete vtt cue box header found.", m >= 8);
                    int m2 = td8Var.m();
                    int m3 = td8Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = td8Var.a;
                    int i4 = td8Var.b;
                    String str = ufe.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    td8Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        j5f j5fVar = new j5f();
                        k5f.e(str2, j5fVar);
                        d93Var = j5fVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = k5f.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (d93Var != null) {
                    d93Var.a = charSequence;
                    d93Var.b = null;
                    a = d93Var.a();
                } else {
                    Pattern pattern = k5f.a;
                    j5f j5fVar2 = new j5f();
                    j5fVar2.c = charSequence;
                    a = j5fVar2.a().a();
                }
                arrayList.add(a);
            } else {
                td8Var.O(m);
            }
        }
        ey2Var.accept(new h93(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // to9
    public final void v(View view, boolean z) {
        if (z == ((bp8) this.b).b0 && (view instanceof un8)) {
            un8 un8Var = (un8) view;
            un8Var.y.c(un8Var);
        }
    }

    @Override // nxb
    public final int w() {
        return 2;
    }

    @Override // mn8
    public final void w0() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((c06) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final ic5 y() {
        jc6 jc6Var = (jc6) this.b;
        t2h.j("no included points", !Double.isNaN(jc6Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(jc6Var.b, jc6Var.d), new LatLng(jc6Var.c, jc6Var.e));
        ic5 ic5Var = new ic5();
        ic5Var.a = latLngBounds;
        return ic5Var;
    }

    @Override // ake
    public final void onRenderedFirstFrame() {
    }

    @Override // m42
    public final void N() {
    }

    @Override // nxb
    public final void reset() {
    }

    @Override // vfa
    public final void x() {
    }

    @Override // rva
    public final void z() {
    }

    @Override // m42
    public final void D0(TLRPC.User user) {
    }

    @Override // mo4
    public final void a(float f) {
    }

    @Override // mo4
    public final void n(int i) {
    }

    @Override // ake
    public final void onRenderedFirstFrame(nl nlVar) {
    }

    @Override // ake
    public final void onSeekFinished(nl nlVar) {
    }

    @Override // ake
    public final void onSeekStarted(nl nlVar) {
    }

    @Override // m42
    public final void y0(Object obj) {
    }

    @Override // jd9
    public final Object get() {
        return this.b;
    }

    @Override // ake
    public final void onError(cke ckeVar, Exception exc) {
    }

    @Override // mo4
    public final void q(int i, int i2) {
    }

    public /* synthetic */ yo4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public yo4(MediaInfo mediaInfo) {
        this.a = (byte) 18;
        u67 u67Var = new u67(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = u67Var;
        } else {
            no6.j("media cannot be null.");
            throw null;
        }
    }

    public yo4(JSONObject jSONObject) {
        this.a = (byte) 18;
        this.b = new u67(jSONObject);
    }

    public /* synthetic */ yo4(byte b, boolean z) {
        this.a = b;
    }

    public yo4(Context context, ea7 ea7Var) {
        this.a = (byte) 17;
        da7 da7Var = ((u97) ea7Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new q17(context, da7Var);
        } else {
            this.b = new p17(context, da7Var);
        }
    }

    @Override // ake
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // m42
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
