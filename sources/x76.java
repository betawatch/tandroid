// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.util.SparseArray;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.gms.tasks.CancellationTokenSource;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x76(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0742 A[Catch: all -> 0x07de, InterruptedException -> 0x0820, TryCatch #4 {InterruptedException -> 0x0820, all -> 0x07de, blocks: (B:134:0x062d, B:136:0x0631, B:138:0x063b, B:139:0x0645, B:141:0x064d, B:143:0x0663, B:145:0x066a, B:148:0x0670, B:151:0x0676, B:153:0x067e, B:155:0x0691, B:157:0x0695, B:158:0x06a4, B:159:0x06aa, B:166:0x06e0, B:167:0x06e2, B:172:0x06eb, B:174:0x06ef, B:176:0x06f8, B:178:0x0703, B:180:0x070b, B:182:0x072a, B:184:0x0739, B:185:0x073e, B:187:0x0742, B:192:0x074e, B:194:0x0759, B:195:0x0760, B:204:0x06b5, B:206:0x06ce, B:214:0x0766, B:216:0x0770, B:219:0x0775, B:221:0x077b, B:225:0x078f, B:230:0x07a4, B:232:0x07a8, B:234:0x07b0, B:227:0x07b7, B:241:0x07ba), top: B:133:0x062d }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        byte[] bArr;
        float sqrt;
        long j;
        byte[] bArr2;
        String nativeSessionPush;
        String nativeSessionPush2;
        VoIPService sharedInstance;
        ng6 ng6Var;
        int i2;
        int i3;
        byte b = 5;
        byte b2 = 12;
        byte b3 = 2;
        byte b4 = 0;
        switch (this.a) {
            case 0:
                u11 u11Var = (u11) this.b;
                de deVar = (de) this.c;
                String str = LaunchActivity.D1;
                if (u11Var != null) {
                    u11Var.b();
                }
                deVar.dismiss();
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                String str2 = (String) this.c;
                String str3 = LaunchActivity.D1;
                if (launchActivity.p0.getFragmentStack().isEmpty()) {
                    return;
                }
                launchActivity.p0.getFragmentStack().get(0).presentFragment(new PremiumPreviewFragment(0, Uri.parse(str2).getQueryParameter("ref")));
                return;
            case 2:
                za6 za6Var = (za6) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList = za6Var.Z1;
                ag9 ag9Var = za6Var.j1;
                if (tLObject != null) {
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_messages_chats) tLObject).chats);
                    za6Var.z2 = false;
                    za6Var.A2.b(za6Var.e2 + 4);
                    int i4 = 0;
                    while (true) {
                        if (i4 >= ag9Var.getChildCount()) {
                            i = 0;
                        } else if (ag9Var.getChildAt(i4) instanceof xa6) {
                            i = ag9Var.getChildAt(i4).getTop();
                        } else {
                            i4++;
                        }
                    }
                    za6Var.s1();
                    if (za6Var.c2 >= 0 && i != 0) {
                        ((lb6) ag9Var.getLayoutManager()).g1(za6Var.c2 + 1, i);
                    }
                }
                int max = Math.max(arrayList.size(), za6Var.D2.e);
                za6Var.o2.j(max, false);
                za6Var.o2.setBagePosition(max / za6Var.D2.f);
                wa6 wa6Var = za6Var.o2;
                wa6Var.I = true;
                wa6Var.requestLayout();
                return;
            case 3:
                ((za6) this.b).T0((ah6) this.c, true);
                return;
            case 4:
                sc6 sc6Var = (sc6) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                sc6Var.c();
                if (tLObject2 != null) {
                    sc6Var.a.k0((TL_account.Password) tLObject2);
                    return;
                }
                return;
            case 5:
                sc6 sc6Var2 = (sc6) this.b;
                if (((j95) this.c).f()) {
                    zu2.u(null, 2131742484, sc6.d(), R.raw.error, 36);
                    return;
                } else {
                    sc6Var2.v(new z4d(false), false);
                    return;
                }
            case 6:
                ((FiltersSetupActivity) this.c).d0(((sc6) this.b).a.N());
                return;
            case 7:
                yc6 yc6Var = (yc6) this.b;
                if (yc6Var.Q0 == ((ed6) this.c)) {
                    yc6Var.performLongClick();
                    yc6Var.Q0 = null;
                    yc6Var.O0.e(true);
                    return;
                }
                return;
            case 8:
                ((ad6) this.b).m((lh6) this.c, false);
                return;
            case 9:
                if6 if6Var = (if6) this.b;
                jp3 jp3Var = (jp3) this.c;
                if6Var.getClass();
                DictationAsr.a0();
                SparseArray sparseArray = new SparseArray();
                int i5 = 0;
                while (if6Var.d) {
                    try {
                        byte[] readIncomingAudio = NativeInstance.readIncomingAudio();
                        long currentTimeMillis = System.currentTimeMillis();
                        if (readIncomingAudio != null) {
                            ByteBuffer order = ByteBuffer.wrap(readIncomingAudio).order(ByteOrder.LITTLE_ENDIAN);
                            while (true) {
                                char c = '\b';
                                if (order.remaining() >= 8) {
                                    int i6 = order.getInt();
                                    int i7 = order.getInt() << 1;
                                    int position = order.position();
                                    if (i7 <= order.remaining()) {
                                        order.position(position + i7);
                                        if (i6 != 0 || ((sharedInstance = VoIPService.getSharedInstance()) != null && !sharedInstance.isMicMute())) {
                                            hf6 hf6Var = (hf6) sparseArray.get(i6);
                                            if (hf6Var == null) {
                                                hf6Var = new hf6(if6Var, i6);
                                                long j2 = if6Var.f;
                                                bArr = readIncomingAudio;
                                                if6Var.f = j2 + 1;
                                                hf6Var.f = j2;
                                                if (i6 == 0 && if6Var.c) {
                                                    ExecutorService executorService = DictationLid.a;
                                                    hf6Var.k = ij7.e1().getString("tinylid_lang", null);
                                                }
                                                sparseArray.put(i6, hf6Var);
                                            } else {
                                                bArr = readIncomingAudio;
                                            }
                                            int i8 = i7 / 2;
                                            if (i8 == 0) {
                                                sqrt = 0.0f;
                                            } else {
                                                double d = 0.0d;
                                                int i9 = 0;
                                                while (i9 < i8) {
                                                    int i10 = (i9 << 1) + position;
                                                    double d2 = (short) ((bArr[i10] & 255) | (bArr[i10 + 1] << 8));
                                                    d += d2 * d2;
                                                    i9++;
                                                    c = c;
                                                }
                                                sqrt = (float) Math.sqrt(d / i8);
                                            }
                                            boolean z = sqrt >= 400.0f;
                                            if (z) {
                                                hf6Var.e = currentTimeMillis;
                                            }
                                            if (hf6Var.d == null) {
                                                if (z && i5 < 4) {
                                                    String str4 = hf6Var.k;
                                                    jp3 m0 = str4 != null ? DictationAsr.m0(str4, jp3Var, false) : null;
                                                    if (m0 == null || !DictationAsr.G((hp3) m0.b)) {
                                                        m0 = jp3Var;
                                                    }
                                                    np3 c2 = np3.c(m0, hf6Var);
                                                    hf6Var.d = c2;
                                                    if (c2 != null) {
                                                        i5++;
                                                        hf6Var.h = 0;
                                                        hf6Var.g = 0;
                                                        hf6Var.e();
                                                        hf6Var.c(0, hf6Var.c, hf6Var.b);
                                                        np3 np3Var = hf6Var.d;
                                                        byte[] bArr3 = hf6Var.b;
                                                        int i11 = hf6Var.c;
                                                        long j3 = np3Var.c;
                                                        if (j3 != 0) {
                                                            j = 0;
                                                            nativeSessionPush2 = DictationAsr.nativeSessionPush(j3, bArr3, 0, i11);
                                                            np3Var.b(nativeSessionPush2);
                                                        } else {
                                                            j = 0;
                                                        }
                                                        hf6Var.c = 0;
                                                        if (hf6Var.d == null) {
                                                            bArr2 = bArr;
                                                            hf6Var.d(position, i7, bArr2);
                                                            readIncomingAudio = bArr2;
                                                        }
                                                    }
                                                }
                                                j = 0;
                                                if (hf6Var.d == null) {
                                                }
                                            } else {
                                                j = 0;
                                            }
                                            bArr2 = bArr;
                                            hf6Var.c(position, i7, bArr2);
                                            np3 np3Var2 = hf6Var.d;
                                            long j4 = np3Var2.c;
                                            if (j4 != j) {
                                                nativeSessionPush = DictationAsr.nativeSessionPush(j4, bArr2, position, i7);
                                                np3Var2.b(nativeSessionPush);
                                            }
                                            hf6Var.a();
                                            readIncomingAudio = bArr2;
                                        }
                                    }
                                }
                            }
                        }
                        while (true) {
                            Runnable runnable = (Runnable) if6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                for (int i12 = 0; i12 < sparseArray.size(); i12++) {
                                    hf6 hf6Var2 = (hf6) sparseArray.valueAt(i12);
                                    long j5 = currentTimeMillis - hf6Var2.e;
                                    np3 np3Var3 = hf6Var2.d;
                                    if (np3Var3 != null) {
                                        if (j5 > 6000) {
                                            np3Var3.a();
                                            hf6Var2.d = null;
                                            i5--;
                                            hf6Var2.b();
                                            hf6Var2.e();
                                        } else if (j5 > 1600 && hf6Var2.i && !hf6Var2.j.isEmpty()) {
                                            hf6Var2.b();
                                            hf6Var2.g = hf6Var2.h;
                                        }
                                    }
                                }
                                Thread.sleep(60L);
                            }
                        }
                    } catch (InterruptedException unused) {
                        for (int i13 = 0; i13 < sparseArray.size(); i13++) {
                            hf6 hf6Var3 = (hf6) sparseArray.valueAt(i13);
                            np3 np3Var4 = hf6Var3.d;
                            if (np3Var4 != null) {
                                np3Var4.a();
                                hf6Var3.d = null;
                            }
                            hf6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            zf4.e("Dictation: live captions", th);
                            for (int i14 = 0; i14 < sparseArray.size(); i14++) {
                                hf6 hf6Var4 = (hf6) sparseArray.valueAt(i14);
                                np3 np3Var5 = hf6Var4.d;
                                if (np3Var5 != null) {
                                    np3Var5.a();
                                    hf6Var4.d = null;
                                }
                                hf6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i15 = 0; i15 < sparseArray.size(); i15++) {
                                hf6 hf6Var5 = (hf6) sparseArray.valueAt(i15);
                                np3 np3Var6 = hf6Var5.d;
                                if (np3Var6 != null) {
                                    np3Var6.a();
                                    hf6Var5.d = null;
                                }
                                hf6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i16 = 0; i16 < sparseArray.size(); i16++) {
                    hf6 hf6Var6 = (hf6) sparseArray.valueAt(i16);
                    np3 np3Var7 = hf6Var6.d;
                    if (np3Var7 != null) {
                        np3Var7.a();
                        hf6Var6.d = null;
                    }
                    hf6Var6.b();
                }
                return;
            case 10:
                ((gmb) this.b).L(ProfileActivity.b3(((dg6) this.c).c));
                return;
            case 11:
                pd8 pd8Var = (pd8) this.b;
                bm.g(((yf6) this.c).w);
                if (bm.F3()) {
                    Toast.makeText(pd8Var.getContext(), fi6.M0(2131743750, null), 0).show();
                    return;
                }
                return;
            case 12:
                pd8 pd8Var2 = (pd8) this.b;
                dg6 dg6Var = (dg6) this.c;
                long j6 = dg6Var.c;
                bf8 bf8Var = pd8Var2.j0;
                if (j6 != wkc.h(bf8Var.d2).e() && ((ng6Var = pd8Var2.i0.B0) == null || j6 != ri3.n(ng6Var.l()))) {
                    if (bf8Var.o3 != null) {
                        for (int i17 = 0; i17 < bf8Var.o3.peers.size(); i17++) {
                            if (j6 != ri3.n(bf8Var.o3.peers.get(i17).peer)) {
                            }
                        }
                    }
                    Context context = pd8Var2.getContext();
                    long j7 = dg6Var.c;
                    zp0 zp0Var = new zp0(pd8Var2, dg6Var, b);
                    r83 r83Var = new r83(b3);
                    vy0 vy0Var = new vy0(1, (rxb) r83Var, context, false);
                    vy0Var.G();
                    LinearLayout i18 = ms9.i(context, 1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 20.0f);
                    xyb.X(textView, vxb.d5, r83Var);
                    textView.setTypeface(bm.o());
                    textView.setText(fi6.M0(2131751455, null));
                    i18.addView(textView, x2f.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    tl5 tl5Var = new tl5(context, r83Var);
                    tl5Var.setText(fi6.M0(2131751552, null));
                    i18.addView(tl5Var, x2f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    dj2 dj2Var = new dj2(context, 4, 21, true, r83Var);
                    yi2 checkBoxRound = dj2Var.getCheckBoxRound();
                    int i19 = vxb.P6;
                    int i20 = vxb.a7;
                    int i21 = vxb.e7;
                    checkBoxRound.b(i19, i20, i21);
                    dj2Var.e(fi6.M0(2131751461, null), null, false, true, false);
                    dj2Var.setOnClickListener(new le(dj2Var, b3));
                    int i22 = vxb.c6;
                    tv9 c0 = vxb.c0(vxb.u0(i22, r83Var), 2, -1);
                    tyb M = xyb.M(i22);
                    dj2Var.setBackground(c0);
                    xyb.j(dj2Var, c0, null, M, r83Var);
                    i18.addView(dj2Var, x2f.o(-1, -2));
                    dj2 dj2Var2 = new dj2(context, 4, 21, true, r83Var);
                    dj2Var2.getCheckBoxRound().b(i19, i20, i21);
                    dj2Var2.e(fi6.a0(null, null, 2131751546, ri3.k(wkc.t0, j7)), null, false, true, false);
                    dj2Var2.setOnClickListener(new le(dj2Var2, (byte) 3));
                    tv9 c02 = vxb.c0(vxb.u0(i22, r83Var), 2, -1);
                    tyb M2 = xyb.M(i22);
                    dj2Var2.setBackground(c02);
                    xyb.j(dj2Var2, c02, null, M2, r83Var);
                    i18.addView(dj2Var2, x2f.o(-1, -2));
                    dj2 dj2Var3 = new dj2(context, 4, 21, true, r83Var);
                    dj2Var3.getCheckBoxRound().b(i19, i20, i21);
                    dj2Var3.e(fi6.a0(null, null, 2131751527, ri3.k(wkc.t0, j7)), null, false, false, false);
                    dj2Var3.setOnClickListener(new le(dj2Var3, (byte) 4));
                    tv9 c03 = vxb.c0(vxb.u0(i22, r83Var), 2, -1);
                    tyb M3 = xyb.M(i22);
                    dj2Var3.setBackground(c03);
                    xyb.j(dj2Var3, c03, null, M3, r83Var);
                    i18.addView(dj2Var3, x2f.o(-1, -2));
                    fvb fvbVar = new fvb(context, r83Var);
                    fvbVar.setBackgroundColor(-16777216);
                    fvbVar.setFixedSize(12);
                    i18.addView(fvbVar, x2f.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    o61 o61Var = new o61(r83Var, context, true);
                    o61Var.i(fi6.M0(2131751472, null), false, true);
                    o61Var.setOnClickListener(new hi(dj2Var, dj2Var2, dj2Var3, zp0Var, vy0Var, (byte) 9));
                    frameLayout.addView(o61Var, x2f.d(-1, 48.0f, ov7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    i18.addView(frameLayout, x2f.o(-1, -2));
                    vy0Var.N = i18;
                    vy0Var.show();
                    return;
                }
                TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                deletegroupcallmessages.call = pd8Var2.P;
                deletegroupcallmessages.messages.add(Integer.valueOf(dg6Var.a));
                ConnectionsManager.getInstance(pd8Var2.O).sendRequest(deletegroupcallmessages, null);
                pd8Var2.b(dg6Var.a);
                return;
            case 13:
                ng6 ng6Var2 = (ng6) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                int size = arrayList2.size();
                int i23 = 0;
                while (i23 < size) {
                    Object obj = arrayList2.get(i23);
                    i23++;
                    TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) obj;
                    ov7.f(ng6Var2.e).k(ov7.I2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.TRUE);
                }
                return;
            case 14:
                lj6 lj6Var = (lj6) this.b;
                GLSurfaceView gLSurfaceView = (GLSurfaceView) this.c;
                if (gLSurfaceView.getWidth() == 0 || gLSurfaceView.getHeight() == 0) {
                    return;
                }
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect((gLSurfaceView.getHeight() * gLSurfaceView.getWidth()) << 2);
                GLES20.glReadPixels(0, 0, gLSurfaceView.getWidth(), gLSurfaceView.getHeight(), 6408, 5121, allocateDirect);
                Bitmap createBitmap = Bitmap.createBitmap(gLSurfaceView.getWidth(), gLSurfaceView.getHeight(), Bitmap.Config.ARGB_8888);
                createBitmap.copyPixelsFromBuffer(allocateDirect);
                Matrix matrix = new Matrix();
                matrix.preScale(1.0f, -1.0f);
                Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap, 0, 0, createBitmap.getWidth(), createBitmap.getHeight(), matrix, false);
                createBitmap.recycle();
                bm.f3(new pz5(lj6Var, createBitmap2, gLSurfaceView, (byte) 18));
                return;
            case 15:
                lj6 lj6Var2 = (lj6) this.b;
                yj6 yj6Var = (yj6) this.c;
                lj6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                lj6Var2.i0(yj6Var.f);
                lj6Var2.y = false;
                return;
            case 16:
                ((EditText) this.b).removeTextChangedListener((b00) this.c);
                return;
            case 17:
                vl6 vl6Var = (vl6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                tl6 tl6Var = vl6Var.a;
                int i24 = 0;
                while (true) {
                    zm2[] zm2VarArr = tl6Var.f;
                    if (i24 >= zm2VarArr.length) {
                        runnable2.run();
                        tl6Var.e = false;
                        return;
                    } else {
                        zm2VarArr[i24].E(0.0f);
                        i24++;
                    }
                }
            case 18:
                dm6 dm6Var = (dm6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                io6 io6Var = dm6Var.E;
                io6Var.z1(false, false);
                bm.w1(dm6Var.a);
                io6Var.D1((TLRPC.TL_auth_authorization) tLObject3, false);
                return;
            case 19:
                dm6 dm6Var2 = (dm6) this.b;
                String str5 = (String) this.c;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = dm6Var2.n.current_algo;
                boolean z2 = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow;
                byte[] c3 = z2 ? y0a.c(bm.j1(str5), (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
                bm6 bm6Var = new bm6(dm6Var2, b3);
                if (z2) {
                    TL_account.Password password = dm6Var2.n;
                    TLRPC.TL_inputCheckPasswordSRP d3 = y0a.d(c3, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                    if (d3 == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "PASSWORD_HASH_INVALID";
                        bm6Var.run(null, tL_error);
                        return;
                    } else {
                        TLRPC.TL_auth_checkPassword tL_auth_checkPassword = new TLRPC.TL_auth_checkPassword();
                        tL_auth_checkPassword.password = d3;
                        i2 = ((e) dm6Var2.E).currentAccount;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_auth_checkPassword, bm6Var, 10);
                        return;
                    }
                }
                return;
            case 20:
                vm6 vm6Var = (vm6) this.b;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) this.c;
                vm6Var.Q.z1(false, false);
                bm.w1(vm6Var.Q.fragmentView.findFocus());
                vm6Var.Q.D1((TLRPC.TL_auth_authorization) auth_authorization, true);
                TLRPC.FileLocation fileLocation = vm6Var.P;
                if (fileLocation != null) {
                    Utilities.f.b(new x76(vm6Var, fileLocation, (byte) 21));
                    return;
                }
                return;
            case 21:
                vm6 vm6Var2 = (vm6) this.b;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) this.c;
                i3 = ((e) vm6Var2.Q).currentAccount;
                ij7 s1 = ij7.s1(i3);
                if (fileLocation2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(uf4.A(4));
                    sb.append("/");
                    sb.append(fileLocation2.volume_id);
                    sb.append("_");
                    s1.I2 = ms9.k(sb, fileLocation2.local_id, ".jpg");
                    s1.getFileLoader().j0(false, 16777216, s1.I2, true);
                    return;
                }
                return;
            case 22:
                wm6 wm6Var = (wm6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                io6 io6Var2 = wm6Var.H;
                io6Var2.z1(false, true);
                if (tL_error2 != null) {
                    if (tL_error2.text.equals("2FA_RECENT_CONFIRM")) {
                        io6Var2.A1(fi6.M0(2131745710, null), fi6.M0(2131745754, "ResetAccountCancelledAlert"));
                        return;
                    } else {
                        io6Var2.A1(fi6.M0(2131745710, null), tL_error2.text);
                        return;
                    }
                }
                if (wm6Var.r == null || wm6Var.s == null || wm6Var.w == null) {
                    io6Var2.L1(0, true, null, true);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", wm6Var.r);
                bundle.putString("phoneHash", wm6Var.s);
                bundle.putString("code", wm6Var.w);
                io6Var2.L1(5, true, bundle, false);
                return;
            case 23:
                mn6 mn6Var = (mn6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = fi6.M0(2131752554, null);
                alertDialog$Builder.a.U = fi6.a0("CancelLinkSuccess", null, 2131752555, c4c.k(new StringBuilder("+"), mn6Var.b, sf8.g()));
                alertDialog$Builder.j(fi6.M0(2131752000, null), null);
                alertDialog$Builder.a.setOnDismissListener(new hn6(mn6Var, b4));
                alertDialog$Builder.o();
                return;
            case 24:
                ((mn6) this.b).h0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 25:
                ((mn6) this.b).v0.D1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                return;
            case 26:
                mn6 mn6Var2 = (mn6) this.b;
                Runnable runnable3 = (Runnable) this.c;
                lm2 lm2Var = mn6Var2.f;
                int i25 = 0;
                while (true) {
                    zm2[] zm2VarArr2 = lm2Var.f;
                    if (i25 >= zm2VarArr2.length) {
                        runnable3.run();
                        lm2Var.e = false;
                        return;
                    } else {
                        zm2VarArr2[i25].E(0.0f);
                        i25++;
                    }
                }
            case 27:
                ((sm3) this.b).a((String) this.c);
                return;
            case 28:
                ho6 ho6Var = (ho6) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                io6 io6Var3 = ho6Var.h0;
                SharedPreferences e1 = ij7.e1();
                if (!e1.getBoolean("firstloginshow", true) && !io6Var3.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    io6Var3.f0++;
                    try {
                        io6Var3.getParentActivity().requestPermissions((String[]) arrayList3.toArray(new String[0]), 7);
                        return;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        io6Var3.G1();
                        return;
                    }
                }
                e1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(io6Var3.getParentActivity());
                int i26 = vxb.F5;
                alertDialog$Builder2.l(R.raw.incoming_calls, 46, vxb.v0(null, i26, false), null);
                alertDialog$Builder2.m(i26, null);
                alertDialog$Builder2.j(fi6.M0(2131751730, "Continue"), null);
                String M0 = fi6.M0(2131754263, "AllowFillNumber");
                de deVar2 = alertDialog$Builder2.a;
                deVar2.U = M0;
                io6Var3.n = io6Var3.showDialog(deVar2, true, null);
                io6Var3.d0 = true;
                return;
            default:
                ho6 ho6Var2 = (ho6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (ho6Var2.o()) {
                    de deVar3 = new de(3, null, ho6Var2.getContext());
                    deVar3.setOnCancelListener(new lt0(cancellationTokenSource, b2));
                    deVar3.show();
                    ho6Var2.c0 = deVar3;
                    return;
                }
                return;
        }
    }
}
