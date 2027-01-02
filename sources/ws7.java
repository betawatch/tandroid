// default package

import android.app.Activity;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.webrtc.AudioSource;
import org.webrtc.MediaConstraints;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnectionFactory;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ws7 implements q79, te, nu7, vjf, xff, ed1, wv4, NativeLifecycleLock.NativePointerCallable, r66, yb8, ab8, OnSuccessListener, pm0, s84, n8, vu7, rjf, hl6, o06 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ws7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        nj8 nj8Var = (nj8) this.b;
        nka nkaVar = nj8Var.f;
        jq4.d(nkaVar, nj8Var.L.e);
        int i2 = eve.u6;
        ku1 ku1Var = nj8Var.d;
        nkaVar.setTextColor(im2.f(nj8Var.M.e, eve.u0(i2, ku1Var.getResourceProvider()), eve.u0(eve.j7, ku1Var.getResourceProvider())));
    }

    @Override // hl6
    public final boolean b(il6 il6Var, boolean z) {
        st stVar = (st) this.b;
        if (!z) {
            return true;
        }
        ((up8) stVar.e).e0((Long) il6Var.getTag(), il6Var);
        return true;
    }

    @Override // n8
    public final void c() {
        ((tk8) this.b).e();
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        AudioSource lambda$createAudioSource$5;
        lambda$createAudioSource$5 = PeerConnectionFactory.lambda$createAudioSource$5((MediaConstraints) this.b, j);
        return lambda$createAudioSource$5;
    }

    @Override // ab8
    public final void d(int i, int i2) {
        ob8 ob8Var = (ob8) ((st) this.b).e;
        if (i == ob8Var.b) {
            ob8Var.K = i2;
        } else if (i == ob8Var.r) {
            ob8Var.T = i2;
        } else if (i == ob8Var.d) {
            ob8Var.M = i2;
        } else if (i == ob8Var.c) {
            ob8Var.L = i2;
        } else if (i == ob8Var.f) {
            ob8Var.N = i2;
        } else if (i == ob8Var.e) {
            ob8Var.O = i2;
        } else if (i == ob8Var.w) {
            ob8Var.V = i2;
        } else if (i == ob8Var.s) {
            ob8Var.U = i2;
        } else if (i == ob8Var.x) {
            ob8Var.W = i2;
        } else if (i == ob8Var.y) {
            ob8Var.b0 = i2;
        } else if (i == ob8Var.h) {
            ob8Var.P = i2;
        } else if (i == ob8Var.n) {
            ob8Var.Q = i2;
        }
        jg4 jg4Var = ob8Var.p0;
        if (jg4Var != null) {
            jg4Var.b(true, false, false);
        }
        ob8Var.d();
    }

    @Override // q79
    public final boolean f(int i, View view) {
        zs7 zs7Var = (zs7) this.b;
        if (view instanceof ys7) {
            ys7 ys7Var = (ys7) view;
            zs7Var.i0(ys7Var.e);
            ys7Var.performHapticFeedback(0);
        }
        return false;
    }

    @Override // ed1
    public final long get() {
        return ((d08) this.b).s();
    }

    @Override // rjf
    public final Object h(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        PrivacyControlActivity privacyControlActivity = ((qp8) this.b).d;
        if (num.intValue() != 0) {
            return md6.E(num2.intValue(), ',');
        }
        if (privacyControlActivity.getUserConfig().p()) {
            return md6.H(',', "Stars", num2.intValue());
        }
        if (privacyControlActivity.E0 == null) {
            SpannableString spannableString = new SpannableString("l");
            jm2 jm2Var = new jm2(R.drawable.msg_mini_lock3, 0);
            float M = pm.M(2.0f);
            float M2 = pm.M(1.0f);
            jm2Var.r = M;
            jm2Var.s = M2;
            spannableString.setSpan(jm2Var, 0, 1, 33);
            privacyControlActivity.E0 = spannableString;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) privacyControlActivity.E0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) md6.H(',', "Stars", num2.intValue()));
        return spannableStringBuilder;
    }

    @Override // wv4
    public final Object j(Object obj) {
        return Float.valueOf(((jl4) this.b).a / 100.0f);
    }

    @Override // o06
    public final void k(Exception exc) {
        cv cvVar = (cv) this.b;
        RectF rectF = ProfileActivity.o7;
        xc4.e("mlkit: failed to detect language in selection", exc);
        cvVar.run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        byte b = this.a;
        Bundle bundle = null;
        final byte b2 = 1;
        Object[] objArr = 0;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                hx7 hx7Var = (hx7) obj3;
                zef zefVar = (zef) obj;
                View view = (View) obj2;
                float floatValue = ((Float) serializable).floatValue();
                int i2 = zefVar.d;
                if (i2 == -1) {
                    boolean z = !hx7Var.f;
                    hx7Var.f = z;
                    ((ase) view).setChecked(z);
                    hx7Var.b.j3.O(true);
                    hx7Var.g0(true);
                    break;
                } else if (i2 == -2) {
                    hx7 hx7Var2 = new hx7(bundle);
                    hx7Var2.r = hx7Var.e;
                    hx7Var2.n = new m55((Object) hx7Var, (Object) view, (byte) 18);
                    hx7Var.presentFragment(hx7Var2);
                    break;
                } else if (zefVar.a == 5 && i2 >= 0 && i2 < ((ArrayList[]) hx7Var.r).length) {
                    if (!md6.a0 ? floatValue < view.getMeasuredWidth() - pm.M(76.0f) : floatValue > pm.M(76.0f)) {
                        byte b3 = 7;
                        int i3 = (zefVar.d + 6) % 7;
                        int i4 = 0;
                        for (int i5 = 0; i5 < ((ArrayList[]) hx7Var.r)[i3].size(); i5++) {
                            if (((gx7) ((ArrayList[]) hx7Var.r)[i3].get(i5)).b > i4) {
                                i4 = ((gx7) ((ArrayList[]) hx7Var.r)[i3].get(i5)).b;
                            }
                        }
                        int max = Math.max(0, i4 - 1439);
                        int i6 = (zefVar.d + 1) % 7;
                        int i7 = 1440;
                        for (int i8 = 0; i8 < ((ArrayList[]) hx7Var.r)[i6].size(); i8++) {
                            if (((gx7) ((ArrayList[]) hx7Var.r)[i6].get(i8)).a < i7) {
                                i7 = ((gx7) ((ArrayList[]) hx7Var.r)[i6].get(i8)).a;
                            }
                        }
                        int i9 = i7 + 1439;
                        CharSequence charSequence = zefVar.m;
                        ArrayList arrayList = ((ArrayList[]) hx7Var.r)[zefVar.d];
                        int i10 = 0;
                        for (int i11 = 0; i11 < 7; i11++) {
                            ArrayList arrayList2 = ((ArrayList[]) hx7Var.r)[i11];
                            if (arrayList2 != null) {
                                i10 = Math.max(1, arrayList2.size()) + i10;
                            }
                        }
                        jx7 jx7Var = new jx7(charSequence, arrayList, max, i9, 28 - i10);
                        jx7Var.f = new xp7(hx7Var, b3);
                        jx7Var.h = new qo7(hx7Var, zefVar, (byte) 17);
                        hx7Var.presentFragment(jx7Var);
                        break;
                    } else {
                        if (((ArrayList[]) hx7Var.r)[zefVar.d].isEmpty()) {
                            ((vr7) view).setChecked(true);
                            ((ArrayList[]) hx7Var.r)[zefVar.d].add(new gx7(0, 1439));
                            hx7Var.e0(zefVar.d);
                        } else {
                            ((ArrayList[]) hx7Var.r)[zefVar.d].clear();
                            ((vr7) view).setChecked(false);
                        }
                        ((vr7) view).setValue(hx7.k0(((ArrayList[]) hx7Var.r)[zefVar.d]));
                        hx7Var.g0(true);
                        break;
                    }
                }
                break;
            case 4:
                final jx7 jx7Var2 = (jx7) obj3;
                zef zefVar2 = (zef) obj;
                final View view2 = (View) obj2;
                int i12 = jx7Var2.c;
                int i13 = jx7Var2.d;
                ArrayList arrayList3 = jx7Var2.b;
                int i14 = zefVar2.d;
                if (i14 == -1) {
                    jx7Var2.r = !jx7Var2.r;
                    arrayList3.clear();
                    if (jx7Var2.r) {
                        arrayList3.add(new gx7(0, 1439));
                    }
                    ase aseVar = (ase) view2;
                    boolean z2 = jx7Var2.r;
                    zefVar2.e = z2;
                    aseVar.setChecked(z2);
                    boolean z3 = jx7Var2.r;
                    aseVar.b(eve.v0(null, z3 ? eve.Z5 : eve.Y5, false), z3);
                    jx7Var2.n.j3.O(true);
                    xp7 xp7Var = jx7Var2.f;
                    if (xp7Var != null) {
                        xp7Var.run();
                        break;
                    }
                } else if (i14 == -2) {
                    if (arrayList3.isEmpty() || jx7Var2.e0()) {
                        if (jx7Var2.e0()) {
                            arrayList3.clear();
                        }
                        int j = Utilities.j(480, i13 - 1, i12);
                        arrayList3.add(new gx7(j, Utilities.j(1200, i13, j + 1)));
                    } else {
                        int i15 = ((gx7) b50.g(1, arrayList3)).b;
                        int j2 = Utilities.j(i15 + 30, i13 - 1, i12);
                        arrayList3.add(new gx7(j2, Utilities.j((i15 + 1560) / 2, i13, j2 + 1)));
                    }
                    xp7 xp7Var2 = jx7Var2.f;
                    if (xp7Var2 != null) {
                        xp7Var2.run();
                    }
                    jx7Var2.n.j3.O(true);
                    break;
                } else if (zefVar2.a == 3 && (i = i14 / 3) >= 0 && i < arrayList3.size()) {
                    int i16 = i - 1;
                    gx7 gx7Var = i16 >= 0 ? (gx7) arrayList3.get(i16) : null;
                    final gx7 gx7Var2 = (gx7) arrayList3.get(i);
                    int i17 = i + 1;
                    gx7 gx7Var3 = i17 < arrayList3.size() ? (gx7) arrayList3.get(i17) : null;
                    int i18 = zefVar2.d % 3;
                    if (i18 == 0) {
                        Activity parentActivity = jx7Var2.getParentActivity();
                        String M0 = md6.M0(2131752693, null);
                        int i19 = gx7Var2.a;
                        if (gx7Var != null) {
                            i12 = gx7Var.b + 1;
                        }
                        int i20 = gx7Var2.b - 1;
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        sk.U(parentActivity, M0, i19, i12, i20, new xjf() { // from class: ix7
                            @Override // xjf
                            public final void a(Object obj4) {
                                byte b4 = objArr2;
                                gx7 gx7Var4 = gx7Var2;
                                View view3 = view2;
                                jx7 jx7Var3 = jx7Var2;
                                Integer num = (Integer) obj4;
                                switch (b4) {
                                    case 0:
                                        boolean g0 = jx7Var3.g0();
                                        int intValue = num.intValue();
                                        gx7Var4.a = intValue;
                                        ((wre) view3).w(gx7.a(intValue), true);
                                        if (g0 != jx7Var3.g0()) {
                                            jx7Var3.n.j3.O(true);
                                        }
                                        xp7 xp7Var3 = jx7Var3.f;
                                        if (xp7Var3 != null) {
                                            xp7Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean g02 = jx7Var3.g0();
                                        int intValue2 = num.intValue();
                                        gx7Var4.b = intValue2;
                                        ((wre) view3).w(gx7.a(intValue2), true);
                                        if (g02 != jx7Var3.g0()) {
                                            jx7Var3.n.j3.O(true);
                                        }
                                        xp7 xp7Var4 = jx7Var3.f;
                                        if (xp7Var4 != null) {
                                            xp7Var4.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else if (i18 == 1) {
                        Activity parentActivity2 = jx7Var2.getParentActivity();
                        String M02 = md6.M0(2131752699, null);
                        int i21 = gx7Var2.b;
                        int i22 = gx7Var2.a + 1;
                        if (gx7Var3 != null) {
                            i13 = gx7Var3.a - 1;
                        }
                        sk.U(parentActivity2, M02, i21, i22, i13, new xjf() { // from class: ix7
                            @Override // xjf
                            public final void a(Object obj4) {
                                byte b4 = b2;
                                gx7 gx7Var4 = gx7Var2;
                                View view3 = view2;
                                jx7 jx7Var3 = jx7Var2;
                                Integer num = (Integer) obj4;
                                switch (b4) {
                                    case 0:
                                        boolean g0 = jx7Var3.g0();
                                        int intValue = num.intValue();
                                        gx7Var4.a = intValue;
                                        ((wre) view3).w(gx7.a(intValue), true);
                                        if (g0 != jx7Var3.g0()) {
                                            jx7Var3.n.j3.O(true);
                                        }
                                        xp7 xp7Var3 = jx7Var3.f;
                                        if (xp7Var3 != null) {
                                            xp7Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        boolean g02 = jx7Var3.g0();
                                        int intValue2 = num.intValue();
                                        gx7Var4.b = intValue2;
                                        ((wre) view3).w(gx7.a(intValue2), true);
                                        if (g02 != jx7Var3.g0()) {
                                            jx7Var3.n.j3.O(true);
                                        }
                                        xp7 xp7Var4 = jx7Var3.f;
                                        if (xp7Var4 != null) {
                                            xp7Var4.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else if (i18 == 2) {
                        arrayList3.remove(i);
                        if (arrayList3.isEmpty()) {
                            arrayList3.add(new gx7(0, 1439));
                        }
                        jx7Var2.n.j3.O(true);
                        xp7 xp7Var3 = jx7Var2.f;
                        if (xp7Var3 != null) {
                            xp7Var3.run();
                            break;
                        }
                    }
                }
                break;
            case 10:
                ((PasskeysActivity) obj3).j0((zef) obj, (View) obj2);
                break;
            default:
                ul8 ul8Var = (ul8) obj3;
                Object obj4 = ((zef) obj).H;
                if (obj4 instanceof n57) {
                    n57 n57Var = (n57) obj4;
                    Bundle bundle2 = new Bundle();
                    long E0 = n57.E0(n57Var.k);
                    a9c a9cVar = n57Var.k;
                    if (E0 >= 0) {
                        bundle2.putLong("user_id", n57.E0(a9cVar));
                    } else {
                        bundle2.putLong("chat_id", -n57.E0(a9cVar));
                    }
                    bundle2.putInt("message_id", n57Var.j1());
                    ku1 ku1Var = new ku1(bundle2);
                    e eVar = ul8Var.a;
                    dk3.J3(ku1Var, n57Var);
                    eVar.presentFragment(ku1Var);
                    break;
                }
                break;
        }
    }

    @Override // pm0
    public final void n(Canvas canvas, int i) {
        ((lg8) this.b).j(canvas, i);
    }

    @Override // xff
    public final void o() {
        j8b j8bVar = (j8b) this.b;
        TextView textView = j8bVar.U0;
        boolean a = j8bVar.h0.a();
        ImageView imageView = j8bVar.R0;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ic8 ic8Var = (ic8) this.b;
        ic8Var.H0 = true;
        ic8Var.G0 = false;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        jm9 jm9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                zs7 zs7Var = (zs7) ((wq1) obj).c;
                SparseArray sparseArray = zs7Var.M;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    xs7 xs7Var = (xs7) sparseArray.valueAt(i2);
                    dsb dsbVar = xs7Var.e;
                    if (dsbVar != null) {
                        arrayList.add(dsbVar);
                        im9 im9Var = zs7Var.getMediaDataController().D0;
                        dsb dsbVar2 = xs7Var.e;
                        ArrayList arrayList2 = im9Var.e;
                        if (dsbVar2 != null) {
                            if (!im9Var.f) {
                                im9Var.f(true);
                                im9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((hm9) arrayList2.get(i3)).a == null || ((hm9) arrayList2.get(i3)).a.id != dsbVar2.id) {
                                        i3++;
                                    } else {
                                        arrayList2.remove(i3);
                                    }
                                }
                            }
                        }
                    }
                    if (xs7Var.g != null && (jm9Var = (jm9) zs7Var.getMediaDataController().d0.get(xs7Var.g)) != null) {
                        jm9Var.c = true;
                        jm9Var.a();
                        int i4 = jm9Var.a;
                        sc4 I = sc4.I(i4);
                        String str = jm9Var.b;
                        I.b(str, false);
                        ut6.e0(i4).l1(str, null, true);
                    }
                    if (xs7Var == zs7Var.K) {
                        zs7Var.Q = null;
                        zs7Var.K = (xs7) zs7Var.b.get(0);
                        zs7Var.L = true;
                    }
                    zs7Var.a.remove(xs7Var);
                    zs7Var.c.remove(xs7Var);
                }
                zs7Var.getMediaDataController().D0.h();
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    dsb dsbVar3 = (dsb) arrayList.get(i5);
                    eyd eydVar = new eyd();
                    izb izbVar = new izb((byte) 0);
                    eydVar.id = izbVar;
                    izbVar.id = dsbVar3.id;
                    izbVar.access_hash = dsbVar3.access_hash;
                    byte[] bArr = dsbVar3.file_reference;
                    izbVar.file_reference = bArr;
                    if (bArr == null) {
                        izbVar.file_reference = new byte[0];
                    }
                    eydVar.unsave = true;
                    zs7Var.getConnectionsManager().sendRequest(eydVar, new gf1((byte) 2));
                }
                zs7Var.j0();
                zs7Var.p0();
                zs7Var.e.f();
                bfVar.dismiss();
                break;
            case 7:
                ((q08) ((vm7) obj).b).Z1.p();
                break;
            case 8:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                yda.q = "";
                yda.v = false;
                yda.z();
                passcodeActivity.getMediaDataController().p();
                int childCount = passcodeActivity.c.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i6);
                        if (childAt instanceof tte) {
                            fwe.X(((tte) childAt).getTextView(), eve.y6, null);
                        } else {
                            i6++;
                        }
                    }
                }
                jq7.e().k(53, new Object[0]);
                passcodeActivity.finishFragment();
                break;
            case 16:
                PhotoViewer photoViewer = (PhotoViewer) ((n41) obj).c;
                try {
                    pm.v2(photoViewer.V4, photoViewer.H, photoViewer.z2, true);
                    photoViewer.A(false, false);
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 19:
                ((gk8) obj).finishFragment();
                break;
            case 20:
                ((gk8) ((dk8) obj).b).V.p();
                break;
            case 22:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj;
                int i7 = PopupNotificationActivity.f0;
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    popupNotificationActivity.startActivity(intent);
                    break;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
            default:
                RectF rectF = ProfileActivity.o7;
                ((er8) obj).a(1);
                break;
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.b;
        wr5 J0 = pm.J0(mbgVar, false);
        premiumPreviewFragment.s0 = J0;
        premiumPreviewFragment.a.setPadding(0, J0.b, 0, pm.M(48.0f) + premiumPreviewFragment.s0.d);
        a89 a89Var = premiumPreviewFragment.a;
        wr5 wr5Var = premiumPreviewFragment.s0;
        pm.A3(a89Var, wr5Var.a, 0, wr5Var.c, 0);
        yn8 yn8Var = premiumPreviewFragment.Y;
        wr5 wr5Var2 = premiumPreviewFragment.s0;
        yn8Var.setPadding(wr5Var2.a, 0, wr5Var2.c, 0);
        FrameLayout frameLayout = premiumPreviewFragment.N;
        if (frameLayout != null) {
            int i = premiumPreviewFragment.s0.a;
            int M = pm.M(14.0f);
            wr5 wr5Var3 = premiumPreviewFragment.s0;
            frameLayout.setPadding(i, M, wr5Var3.c, wr5Var3.d);
        }
        return mbg.b;
    }

    @Override // r66
    public final void s() {
        ((n98) this.b).z0(true);
    }

    @Override // r66
    public final void C() {
    }

    @Override // r66
    public final void Q() {
    }

    @Override // r66
    public final void p() {
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
