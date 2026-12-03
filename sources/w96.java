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
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.MediaController;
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
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w96(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:213:0x07e6 A[Catch: all -> 0x0881, InterruptedException -> 0x08c3, TryCatch #4 {InterruptedException -> 0x08c3, all -> 0x0881, blocks: (B:161:0x06c6, B:163:0x06ca, B:165:0x06d4, B:166:0x06de, B:168:0x06e6, B:170:0x06fc, B:172:0x0703, B:175:0x0709, B:178:0x070f, B:180:0x0717, B:182:0x072d, B:184:0x0731, B:185:0x073f, B:186:0x0748, B:193:0x078a, B:194:0x078c, B:199:0x0795, B:201:0x0799, B:203:0x07a2, B:205:0x07ad, B:207:0x07b5, B:209:0x07d4, B:210:0x07dc, B:211:0x07e2, B:213:0x07e6, B:217:0x07ec, B:219:0x07f7, B:220:0x07fe, B:228:0x0755, B:230:0x0773, B:238:0x0806, B:240:0x0810, B:243:0x0816, B:245:0x081c, B:249:0x0830, B:254:0x0845, B:256:0x0849, B:258:0x0851, B:251:0x0858, B:265:0x085b), top: B:160:0x06c6 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ByteBuffer byteBuffer;
        float sqrt;
        long j;
        String nativeSessionPush;
        String nativeSessionPush2;
        VoIPService sharedInstance;
        wd6 wd6Var;
        int i2;
        int i3;
        ce7 ce7Var;
        byte b = 16;
        byte b2 = 5;
        byte b3 = 12;
        byte b4 = 10;
        byte b5 = 2;
        String str = null;
        byte b6 = 0;
        switch (this.a) {
            case 0:
                ba6 ba6Var = (ba6) this.b;
                TLObject tLObject = (TLObject) this.c;
                ba6Var.c();
                if (tLObject != null) {
                    ba6Var.a.k0((TL_account.Password) tLObject);
                    return;
                }
                return;
            case 1:
                ((FiltersSetupActivity) this.c).c0(((ba6) this.b).a.N());
                return;
            case 2:
                ha6 ha6Var = (ha6) this.b;
                if (ha6Var.P0 == ((na6) this.c)) {
                    ha6Var.performLongClick();
                    ha6Var.P0 = null;
                    ha6Var.N0.e(true);
                    return;
                }
                return;
            case 3:
                ((ja6) this.b).m((ue6) this.c, false);
                return;
            case 4:
                sc6 sc6Var = (sc6) this.b;
                no3 no3Var = (no3) this.c;
                sc6Var.getClass();
                DictationAsr.V();
                SparseArray sparseArray = new SparseArray();
                int i4 = 0;
                while (sc6Var.d) {
                    try {
                        byte[] readIncomingAudio = NativeInstance.readIncomingAudio();
                        long currentTimeMillis = System.currentTimeMillis();
                        if (readIncomingAudio != null) {
                            ByteBuffer order = ByteBuffer.wrap(readIncomingAudio).order(ByteOrder.LITTLE_ENDIAN);
                            while (order.remaining() >= 8) {
                                int i5 = order.getInt();
                                int i6 = order.getInt() << 1;
                                int position = order.position();
                                if (i6 <= order.remaining()) {
                                    order.position(position + i6);
                                    if (i5 != 0 || ((sharedInstance = VoIPService.getSharedInstance()) != null && !sharedInstance.isMicMute())) {
                                        rc6 rc6Var = (rc6) sparseArray.get(i5);
                                        if (rc6Var == null) {
                                            rc6Var = new rc6(sc6Var, i5);
                                            i = i6;
                                            long j2 = sc6Var.f;
                                            sc6Var.f = j2 + 1;
                                            rc6Var.f = j2;
                                            if (i5 == 0 && sc6Var.c) {
                                                ExecutorService executorService = DictationLid.a;
                                                rc6Var.k = yg7.e1().getString("tinylid_lang", str);
                                            }
                                            sparseArray.put(i5, rc6Var);
                                        } else {
                                            i = i6;
                                        }
                                        int i7 = i / 2;
                                        if (i7 == 0) {
                                            byteBuffer = order;
                                            sqrt = 0.0f;
                                        } else {
                                            double d = 0.0d;
                                            int i8 = 0;
                                            while (i8 < i7) {
                                                int i9 = position + (i8 << 1);
                                                short s = (short) ((readIncomingAudio[i9] & 255) | (readIncomingAudio[i9 + 1] << 8));
                                                ByteBuffer byteBuffer2 = order;
                                                double d2 = s;
                                                d = (d2 * d2) + d;
                                                i8++;
                                                order = byteBuffer2;
                                            }
                                            byteBuffer = order;
                                            sqrt = (float) Math.sqrt(d / i7);
                                        }
                                        boolean z = sqrt >= 400.0f;
                                        if (z) {
                                            rc6Var.e = currentTimeMillis;
                                        }
                                        if (rc6Var.d == null) {
                                            if (z && i4 < 4) {
                                                String str2 = rc6Var.k;
                                                no3 f0 = str2 != null ? DictationAsr.f0(str2, no3Var, false) : null;
                                                if (f0 == null || !DictationAsr.D((lo3) f0.b)) {
                                                    f0 = no3Var;
                                                }
                                                ro3 c = ro3.c(f0, rc6Var);
                                                rc6Var.d = c;
                                                if (c != null) {
                                                    i4++;
                                                    rc6Var.h = 0;
                                                    rc6Var.g = 0;
                                                    rc6Var.e();
                                                    rc6Var.c(0, rc6Var.c, rc6Var.b);
                                                    ro3 ro3Var = rc6Var.d;
                                                    byte[] bArr = rc6Var.b;
                                                    int i10 = rc6Var.c;
                                                    j = 0;
                                                    long j3 = ro3Var.c;
                                                    if (j3 != 0) {
                                                        nativeSessionPush2 = DictationAsr.nativeSessionPush(j3, bArr, 0, i10);
                                                        ro3Var.b(nativeSessionPush2);
                                                    }
                                                    rc6Var.c = 0;
                                                    if (rc6Var.d == null) {
                                                        rc6Var.d(position, i, readIncomingAudio);
                                                        order = byteBuffer;
                                                        str = null;
                                                    }
                                                }
                                            }
                                            j = 0;
                                            if (rc6Var.d == null) {
                                            }
                                        } else {
                                            j = 0;
                                        }
                                        rc6Var.c(position, i, readIncomingAudio);
                                        ro3 ro3Var2 = rc6Var.d;
                                        long j4 = ro3Var2.c;
                                        if (j4 != j) {
                                            nativeSessionPush = DictationAsr.nativeSessionPush(j4, readIncomingAudio, position, i);
                                            ro3Var2.b(nativeSessionPush);
                                        }
                                        rc6Var.a();
                                        order = byteBuffer;
                                        str = null;
                                    }
                                }
                            }
                        }
                        while (true) {
                            Runnable runnable = (Runnable) sc6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                int i11 = i4;
                                for (int i12 = 0; i12 < sparseArray.size(); i12++) {
                                    rc6 rc6Var2 = (rc6) sparseArray.valueAt(i12);
                                    long j5 = currentTimeMillis - rc6Var2.e;
                                    ro3 ro3Var3 = rc6Var2.d;
                                    if (ro3Var3 != null) {
                                        if (j5 > 6000) {
                                            ro3Var3.a();
                                            rc6Var2.d = null;
                                            i11--;
                                            rc6Var2.b();
                                            rc6Var2.e();
                                        } else if (j5 > 1600 && rc6Var2.i && !rc6Var2.j.isEmpty()) {
                                            rc6Var2.b();
                                            rc6Var2.g = rc6Var2.h;
                                        }
                                    }
                                }
                                Thread.sleep(60L);
                                i4 = i11;
                                str = null;
                            }
                        }
                    } catch (InterruptedException unused) {
                        for (int i13 = 0; i13 < sparseArray.size(); i13++) {
                            rc6 rc6Var3 = (rc6) sparseArray.valueAt(i13);
                            ro3 ro3Var4 = rc6Var3.d;
                            if (ro3Var4 != null) {
                                ro3Var4.a();
                                rc6Var3.d = null;
                            }
                            rc6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            ue4.e("Dictation: live captions", th);
                            for (int i14 = 0; i14 < sparseArray.size(); i14++) {
                                rc6 rc6Var4 = (rc6) sparseArray.valueAt(i14);
                                ro3 ro3Var5 = rc6Var4.d;
                                if (ro3Var5 != null) {
                                    ro3Var5.a();
                                    rc6Var4.d = null;
                                }
                                rc6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i15 = 0; i15 < sparseArray.size(); i15++) {
                                rc6 rc6Var5 = (rc6) sparseArray.valueAt(i15);
                                ro3 ro3Var6 = rc6Var5.d;
                                if (ro3Var6 != null) {
                                    ro3Var6.a();
                                    rc6Var5.d = null;
                                }
                                rc6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i16 = 0; i16 < sparseArray.size(); i16++) {
                    rc6 rc6Var6 = (rc6) sparseArray.valueAt(i16);
                    ro3 ro3Var7 = rc6Var6.d;
                    if (ro3Var7 != null) {
                        ro3Var7.a();
                        rc6Var6.d = null;
                    }
                    rc6Var6.b();
                }
                return;
            case 5:
                ((gib) this.b).L(ProfileActivity.Q2(((md6) this.c).c));
                return;
            case 6:
                aa8 aa8Var = (aa8) this.b;
                ol.g(((hd6) this.c).w);
                if (ol.D3()) {
                    Toast.makeText(aa8Var.getContext(), of6.M0(2131743833, null), 0).show();
                    return;
                }
                return;
            case 7:
                aa8 aa8Var2 = (aa8) this.b;
                md6 md6Var = (md6) this.c;
                long j6 = md6Var.c;
                nb8 nb8Var = aa8Var2.j0;
                if (j6 != xgc.h(nb8Var.w2).e() && ((wd6Var = aa8Var2.i0.B0) == null || j6 != uh3.n(wd6Var.l()))) {
                    if (nb8Var.H3 != null) {
                        for (int i17 = 0; i17 < nb8Var.H3.peers.size(); i17++) {
                            if (j6 != uh3.n(nb8Var.H3.peers.get(i17).peer)) {
                            }
                        }
                    }
                    Context context = aa8Var2.getContext();
                    long j7 = md6Var.c;
                    np0 np0Var = new np0(aa8Var2, md6Var, b2);
                    v73 v73Var = new v73(b5);
                    ky0 ky0Var = new ky0(1, (rtb) v73Var, context, false);
                    ky0Var.F();
                    LinearLayout j8 = cn9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 20.0f);
                    uub.X(textView, wtb.j5, v73Var);
                    textView.setTypeface(ol.o());
                    textView.setText(of6.M0(2131751453, null));
                    j8.addView(textView, sye.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    fj5 fj5Var = new fj5(context, v73Var);
                    fj5Var.setText(of6.M0(2131751550, null));
                    j8.addView(fj5Var, sye.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    ii2 ii2Var = new ii2(context, 4, 21, true, v73Var);
                    di2 checkBoxRound = ii2Var.getCheckBoxRound();
                    int i18 = wtb.V6;
                    int i19 = wtb.g7;
                    int i20 = wtb.k7;
                    checkBoxRound.b(i18, i19, i20);
                    ii2Var.e(of6.M0(2131751459, null), null, false, true, false);
                    ii2Var.setOnClickListener(new xd(ii2Var, b5));
                    int i21 = wtb.i6;
                    eg0 f02 = wtb.f0(wtb.v0(i21, v73Var), 2, -1);
                    qub M = uub.M(i21);
                    ii2Var.setBackground(f02);
                    uub.j(ii2Var, f02, null, M, v73Var);
                    j8.addView(ii2Var, sye.o(-1, -2));
                    ii2 ii2Var2 = new ii2(context, 4, 21, true, v73Var);
                    ii2Var2.getCheckBoxRound().b(i18, i19, i20);
                    ii2Var2.e(of6.a0(null, null, 2131751544, uh3.k(xgc.t0, j7)), null, false, true, false);
                    ii2Var2.setOnClickListener(new xd(ii2Var2, (byte) 3));
                    eg0 f03 = wtb.f0(wtb.v0(i21, v73Var), 2, -1);
                    qub M2 = uub.M(i21);
                    ii2Var2.setBackground(f03);
                    uub.j(ii2Var2, f03, null, M2, v73Var);
                    j8.addView(ii2Var2, sye.o(-1, -2));
                    ii2 ii2Var3 = new ii2(context, 4, 21, true, v73Var);
                    ii2Var3.getCheckBoxRound().b(i18, i19, i20);
                    ii2Var3.e(of6.a0(null, null, 2131751525, uh3.k(xgc.t0, j7)), null, false, false, false);
                    ii2Var3.setOnClickListener(new xd(ii2Var3, (byte) 4));
                    eg0 f04 = wtb.f0(wtb.v0(i21, v73Var), 2, -1);
                    qub M3 = uub.M(i21);
                    ii2Var3.setBackground(f04);
                    uub.j(ii2Var3, f04, null, M3, v73Var);
                    j8.addView(ii2Var3, sye.o(-1, -2));
                    frb frbVar = new frb(context, v73Var);
                    frbVar.setBackgroundColor(-16777216);
                    frbVar.setFixedSize(12);
                    j8.addView(frbVar, sye.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    a61 a61Var = new a61(v73Var, context, true);
                    a61Var.i(of6.M0(2131751470, null), false, true);
                    a61Var.setOnClickListener(new uh(ii2Var, ii2Var2, ii2Var3, np0Var, ky0Var, (byte) 8));
                    frameLayout.addView(a61Var, sye.d(-1, 48.0f, ds7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    j8.addView(frameLayout, sye.o(-1, -2));
                    ky0Var.N = j8;
                    ky0Var.show();
                    return;
                }
                TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                deletegroupcallmessages.call = aa8Var2.P;
                deletegroupcallmessages.messages.add(Integer.valueOf(md6Var.a));
                ConnectionsManager.getInstance(aa8Var2.O).sendRequest(deletegroupcallmessages, null);
                aa8Var2.b(md6Var.a);
                return;
            case 8:
                wd6 wd6Var2 = (wd6) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                int i22 = 0;
                while (i22 < size) {
                    Object obj = arrayList.get(i22);
                    i22++;
                    TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) obj;
                    ds7.f(wd6Var2.e).k(ds7.G2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.TRUE);
                }
                return;
            case 9:
                ug6 ug6Var = (ug6) this.b;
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
                ol.d3(new ow5(ug6Var, createBitmap2, gLSurfaceView, b));
                return;
            case 10:
                ug6 ug6Var2 = (ug6) this.b;
                hh6 hh6Var = (hh6) this.c;
                ug6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                ug6Var2.h0(hh6Var.f);
                ug6Var2.y = false;
                return;
            case 11:
                ((EditText) this.b).removeTextChangedListener((pz) this.c);
                return;
            case 12:
                ej6 ej6Var = (ej6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                cj6 cj6Var = ej6Var.a;
                int i23 = 0;
                while (true) {
                    em2[] em2VarArr = cj6Var.f;
                    if (i23 >= em2VarArr.length) {
                        runnable2.run();
                        cj6Var.e = false;
                        return;
                    } else {
                        em2VarArr[i23].E(0.0f);
                        i23++;
                    }
                }
            case 13:
                mj6 mj6Var = (mj6) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                rl6 rl6Var = mj6Var.E;
                rl6Var.y1(false, false);
                ol.u1(mj6Var.a);
                rl6Var.C1((TLRPC.TL_auth_authorization) tLObject2, false);
                return;
            case 14:
                mj6 mj6Var2 = (mj6) this.b;
                String str3 = (String) this.c;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = mj6Var2.n.current_algo;
                boolean z2 = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow;
                byte[] c2 = z2 ? nx9.c(ol.h1(str3), (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
                kj6 kj6Var = new kj6(mj6Var2, b5);
                if (z2) {
                    TL_account.Password password = mj6Var2.n;
                    TLRPC.TL_inputCheckPasswordSRP d3 = nx9.d(c2, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                    if (d3 == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "PASSWORD_HASH_INVALID";
                        kj6Var.run(null, tL_error);
                        return;
                    } else {
                        TLRPC.TL_auth_checkPassword tL_auth_checkPassword = new TLRPC.TL_auth_checkPassword();
                        tL_auth_checkPassword.password = d3;
                        i2 = ((e) mj6Var2.E).currentAccount;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_auth_checkPassword, kj6Var, 10);
                        return;
                    }
                }
                return;
            case 15:
                dk6 dk6Var = (dk6) this.b;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) this.c;
                dk6Var.Q.y1(false, false);
                ol.u1(dk6Var.Q.fragmentView.findFocus());
                dk6Var.Q.C1((TLRPC.TL_auth_authorization) auth_authorization, true);
                TLRPC.FileLocation fileLocation = dk6Var.P;
                if (fileLocation != null) {
                    Utilities.f.c(new w96(dk6Var, fileLocation, b));
                    return;
                }
                return;
            case 16:
                dk6 dk6Var2 = (dk6) this.b;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) this.c;
                i3 = ((e) dk6Var2.Q).currentAccount;
                yg7 s1 = yg7.s1(i3);
                if (fileLocation2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(pe4.A(4));
                    sb.append("/");
                    sb.append(fileLocation2.volume_id);
                    sb.append("_");
                    s1.G2 = cn9.l(sb, fileLocation2.local_id, ".jpg");
                    s1.getFileLoader().j0(false, 16777216, s1.G2, true);
                    return;
                }
                return;
            case 17:
                ek6 ek6Var = (ek6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                rl6 rl6Var2 = ek6Var.H;
                rl6Var2.y1(false, true);
                if (tL_error2 != null) {
                    if (tL_error2.text.equals("2FA_RECENT_CONFIRM")) {
                        rl6Var2.z1(of6.M0(2131745785, null), of6.M0(2131745829, "ResetAccountCancelledAlert"));
                        return;
                    } else {
                        rl6Var2.z1(of6.M0(2131745785, null), tL_error2.text);
                        return;
                    }
                }
                if (ek6Var.r == null || ek6Var.s == null || ek6Var.w == null) {
                    rl6Var2.J1(0, true, null, true);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", ek6Var.r);
                bundle.putString("phoneHash", ek6Var.s);
                bundle.putString("code", ek6Var.w);
                rl6Var2.J1(5, true, bundle, false);
                return;
            case 18:
                uk6 uk6Var = (uk6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = of6.M0(2131752552, null);
                alertDialog$Builder.a.U = of6.a0("CancelLinkSuccess", null, 2131752553, ttb.k(new StringBuilder("+"), uk6Var.b, ec8.g()));
                alertDialog$Builder.j(of6.M0(2131751998, null), null);
                alertDialog$Builder.a.setOnDismissListener(new pk6(uk6Var, b6));
                alertDialog$Builder.o();
                return;
            case 19:
                ((uk6) this.b).h0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 20:
                ((uk6) this.b).v0.C1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                return;
            case 21:
                uk6 uk6Var2 = (uk6) this.b;
                Runnable runnable3 = (Runnable) this.c;
                ql2 ql2Var = uk6Var2.f;
                int i24 = 0;
                while (true) {
                    em2[] em2VarArr2 = ql2Var.f;
                    if (i24 >= em2VarArr2.length) {
                        runnable3.run();
                        ql2Var.e = false;
                        return;
                    } else {
                        em2VarArr2[i24].E(0.0f);
                        i24++;
                    }
                }
            case 22:
                ((wl3) this.b).a((String) this.c);
                return;
            case 23:
                ql6 ql6Var = (ql6) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                rl6 rl6Var3 = ql6Var.h0;
                SharedPreferences e1 = yg7.e1();
                if (!e1.getBoolean("firstloginshow", true) && !rl6Var3.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    rl6Var3.getParentActivity().requestPermissions((String[]) arrayList2.toArray(new String[0]), 7);
                    return;
                }
                e1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rl6Var3.getParentActivity());
                int i25 = wtb.L5;
                alertDialog$Builder2.l(R.raw.incoming_calls, 46, wtb.w0(null, i25, false), null);
                alertDialog$Builder2.m(i25, null);
                alertDialog$Builder2.j(of6.M0(2131751728, "Continue"), null);
                String M0 = of6.M0(2131754263, "AllowFillNumber");
                pd pdVar = alertDialog$Builder2.a;
                pdVar.U = M0;
                rl6Var3.n = rl6Var3.showDialog(pdVar, true, null);
                rl6Var3.d0 = true;
                return;
            case 24:
                ql6 ql6Var2 = (ql6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (ql6Var2.o()) {
                    pd pdVar2 = new pd(3, null, ql6Var2.getContext());
                    pdVar2.setOnCancelListener(new at0(cancellationTokenSource, b3));
                    pdVar2.show();
                    ql6Var2.c0 = pdVar2;
                    return;
                }
                return;
            case 25:
                ((ul6) this.b).a0((pd) this.c);
                return;
            case 26:
                bo6 bo6Var = (bo6) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                bo6Var.d0 = false;
                if (tL_error3 == null) {
                    tn6 l0 = bo6Var.l0();
                    bo6Var.k0.clear();
                    bo6Var.n0(l0);
                    return;
                }
                return;
            case 27:
                sn6 sn6Var = (sn6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                bo6 bo6Var2 = sn6Var.a;
                tn6 l02 = bo6Var2.l0();
                bo6Var2.j0.add(0, (TLRPC.TL_chatInviteExported) tLObject3);
                TLRPC.ChatFull chatFull = bo6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    bo6Var2.getMessagesStorage().x1(bo6Var2.d.invitesCount, bo6Var2.n);
                }
                bo6Var2.n0(l02);
                return;
            case 28:
                cq6 cq6Var = (cq6) this.b;
                if (!((boolean[]) this.c)[0] && (ce7Var = cq6Var.R) != null) {
                    ce7Var.run();
                }
                cq6Var.R = null;
                return;
            default:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    int i26 = mediaController.l0 + 1;
                    mediaController.l0 = i26;
                    llc llcVar = mediaController.k0;
                    if (llcVar != null) {
                        llcVar.l0();
                    }
                    llc llcVar2 = new llc(false, false);
                    mediaController.k0 = llcVar2;
                    llcVar2.K = new ld(mediaController, i26, b4);
                    llcVar2.i0(Uri.fromFile(file), "other");
                    mediaController.k0.w0(3);
                    mediaController.k0.g0();
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    llc llcVar3 = mediaController.k0;
                    if (llcVar3 != null) {
                        llcVar3.l0();
                        mediaController.k0 = null;
                        return;
                    }
                    return;
                }
        }
    }
}
