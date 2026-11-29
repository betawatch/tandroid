// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.util.Log;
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
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x56 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x56(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:199:0x079b A[Catch: all -> 0x083f, InterruptedException -> 0x0883, TryCatch #3 {InterruptedException -> 0x0883, all -> 0x083f, blocks: (B:147:0x0686, B:149:0x068a, B:151:0x0694, B:152:0x069e, B:154:0x06a6, B:156:0x06bc, B:158:0x06c3, B:161:0x06c9, B:164:0x06cf, B:166:0x06d7, B:168:0x06ec, B:170:0x06f0, B:171:0x06ff, B:172:0x0707, B:179:0x073d, B:180:0x073f, B:185:0x074a, B:187:0x074e, B:189:0x0757, B:191:0x0762, B:193:0x076a, B:195:0x0789, B:196:0x0791, B:197:0x0797, B:199:0x079b, B:204:0x07a7, B:206:0x07b2, B:207:0x07b9, B:215:0x0713, B:217:0x072a, B:225:0x07c4, B:227:0x07ce, B:230:0x07d4, B:232:0x07da, B:236:0x07ee, B:241:0x0803, B:243:0x0807, B:245:0x080f, B:238:0x0816, B:252:0x0819), top: B:146:0x0686 }] */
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
        wb6 wb6Var;
        int i2;
        int i3;
        ec7 ec7Var;
        byte b = 17;
        byte b2 = 5;
        float f = 0.0f;
        byte b3 = 2;
        byte b4 = 0;
        switch (this.a) {
            case 0:
                ((j66) this.b).Z0((jc6) this.c, true);
                return;
            case 1:
                c86 c86Var = (c86) this.b;
                TLObject tLObject = (TLObject) this.c;
                c86Var.c();
                if (tLObject != null) {
                    c86Var.a.k0((TL_account.Password) tLObject);
                    return;
                }
                return;
            case 2:
                ((FiltersSetupActivity) this.c).c0(((c86) this.b).a.N());
                return;
            case 3:
                i86 i86Var = (i86) this.b;
                if (i86Var.P0 == ((o86) this.c)) {
                    i86Var.performLongClick();
                    i86Var.P0 = null;
                    i86Var.N0.e(true);
                    return;
                }
                return;
            case 4:
                ((k86) this.b).m((uc6) this.c, false);
                return;
            case 5:
                sa6 sa6Var = (sa6) this.b;
                wn3 wn3Var = (wn3) this.c;
                sa6Var.getClass();
                DictationAsr.Q();
                SparseArray sparseArray = new SparseArray();
                int i4 = 0;
                while (sa6Var.d) {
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
                                        ra6 ra6Var = (ra6) sparseArray.get(i5);
                                        if (ra6Var == null) {
                                            ra6Var = new ra6(sa6Var, i5);
                                            long j2 = sa6Var.f;
                                            i = i6;
                                            sa6Var.f = j2 + 1;
                                            ra6Var.f = j2;
                                            if (i5 == 0 && sa6Var.c) {
                                                ExecutorService executorService = DictationLid.a;
                                                ra6Var.k = ye7.f1().getString("tinylid_lang", null);
                                            }
                                            sparseArray.put(i5, ra6Var);
                                        } else {
                                            i = i6;
                                        }
                                        int i7 = i / 2;
                                        if (i7 == 0) {
                                            byteBuffer = order;
                                            sqrt = f;
                                        } else {
                                            double d = 0.0d;
                                            int i8 = 0;
                                            while (i8 < i7) {
                                                int i9 = (i8 << 1) + position;
                                                short s = (short) ((readIncomingAudio[i9] & 255) | (readIncomingAudio[i9 + 1] << 8));
                                                ByteBuffer byteBuffer2 = order;
                                                double d2 = s;
                                                d += d2 * d2;
                                                i8++;
                                                order = byteBuffer2;
                                            }
                                            byteBuffer = order;
                                            sqrt = (float) Math.sqrt(d / i7);
                                        }
                                        boolean z = sqrt >= 400.0f;
                                        if (z) {
                                            ra6Var.e = currentTimeMillis;
                                        }
                                        if (ra6Var.d == null) {
                                            if (z && i4 < 4) {
                                                String str = ra6Var.k;
                                                wn3 Z = str != null ? DictationAsr.Z(str, wn3Var, false) : null;
                                                if (Z == null || !DictationAsr.B((un3) Z.b)) {
                                                    Z = wn3Var;
                                                }
                                                yn3 c = yn3.c(Z, ra6Var);
                                                ra6Var.d = c;
                                                if (c != null) {
                                                    i4++;
                                                    ra6Var.h = 0;
                                                    ra6Var.g = 0;
                                                    ra6Var.e();
                                                    ra6Var.c(0, ra6Var.c, ra6Var.b);
                                                    yn3 yn3Var = ra6Var.d;
                                                    byte[] bArr = ra6Var.b;
                                                    int i10 = ra6Var.c;
                                                    j = currentTimeMillis;
                                                    long j3 = yn3Var.c;
                                                    if (j3 != 0) {
                                                        nativeSessionPush2 = DictationAsr.nativeSessionPush(j3, bArr, 0, i10);
                                                        yn3Var.b(nativeSessionPush2);
                                                    }
                                                    ra6Var.c = 0;
                                                    if (ra6Var.d == null) {
                                                        ra6Var.d(position, i, readIncomingAudio);
                                                        order = byteBuffer;
                                                        currentTimeMillis = j;
                                                        f = 0.0f;
                                                    }
                                                }
                                            }
                                            j = currentTimeMillis;
                                            if (ra6Var.d == null) {
                                            }
                                        } else {
                                            j = currentTimeMillis;
                                        }
                                        int i11 = i;
                                        ra6Var.c(position, i11, readIncomingAudio);
                                        yn3 yn3Var2 = ra6Var.d;
                                        long j4 = yn3Var2.c;
                                        if (j4 != 0) {
                                            nativeSessionPush = DictationAsr.nativeSessionPush(j4, readIncomingAudio, position, i11);
                                            yn3Var2.b(nativeSessionPush);
                                        }
                                        ra6Var.a();
                                        order = byteBuffer;
                                        currentTimeMillis = j;
                                        f = 0.0f;
                                    }
                                }
                            }
                        }
                        long j5 = currentTimeMillis;
                        while (true) {
                            Runnable runnable = (Runnable) sa6Var.b.poll();
                            if (runnable != null) {
                                runnable.run();
                            } else {
                                int i12 = i4;
                                for (int i13 = 0; i13 < sparseArray.size(); i13++) {
                                    ra6 ra6Var2 = (ra6) sparseArray.valueAt(i13);
                                    long j6 = j5 - ra6Var2.e;
                                    yn3 yn3Var3 = ra6Var2.d;
                                    if (yn3Var3 != null) {
                                        if (j6 > 6000) {
                                            yn3Var3.a();
                                            ra6Var2.d = null;
                                            i12--;
                                            ra6Var2.b();
                                            ra6Var2.e();
                                        } else if (j6 > 1600 && ra6Var2.i && !ra6Var2.j.isEmpty()) {
                                            ra6Var2.b();
                                            ra6Var2.g = ra6Var2.h;
                                        }
                                    }
                                }
                                Thread.sleep(60L);
                                i4 = i12;
                                f = 0.0f;
                            }
                        }
                    } catch (InterruptedException unused) {
                        for (int i14 = 0; i14 < sparseArray.size(); i14++) {
                            ra6 ra6Var3 = (ra6) sparseArray.valueAt(i14);
                            yn3 yn3Var4 = ra6Var3.d;
                            if (yn3Var4 != null) {
                                yn3Var4.a();
                                ra6Var3.d = null;
                            }
                            ra6Var3.b();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            Log.e("Dictation", "live captions", th);
                            for (int i15 = 0; i15 < sparseArray.size(); i15++) {
                                ra6 ra6Var4 = (ra6) sparseArray.valueAt(i15);
                                yn3 yn3Var5 = ra6Var4.d;
                                if (yn3Var5 != null) {
                                    yn3Var5.a();
                                    ra6Var4.d = null;
                                }
                                ra6Var4.b();
                            }
                            return;
                        } catch (Throwable th2) {
                            for (int i16 = 0; i16 < sparseArray.size(); i16++) {
                                ra6 ra6Var5 = (ra6) sparseArray.valueAt(i16);
                                yn3 yn3Var6 = ra6Var5.d;
                                if (yn3Var6 != null) {
                                    yn3Var6.a();
                                    ra6Var5.d = null;
                                }
                                ra6Var5.b();
                            }
                            throw th2;
                        }
                    }
                }
                for (int i17 = 0; i17 < sparseArray.size(); i17++) {
                    ra6 ra6Var6 = (ra6) sparseArray.valueAt(i17);
                    yn3 yn3Var7 = ra6Var6.d;
                    if (yn3Var7 != null) {
                        yn3Var7.a();
                        ra6Var6.d = null;
                    }
                    ra6Var6.b();
                }
                return;
            case 6:
                ((lfb) this.b).L(ProfileActivity.S2(((mb6) this.c).c));
                return;
            case 7:
                k78 k78Var = (k78) this.b;
                hm.g(((hb6) this.c).w);
                if (hm.C3()) {
                    Toast.makeText(k78Var.getContext(), nd6.M0(2131743815, null), 0).show();
                    return;
                }
                return;
            case 8:
                k78 k78Var2 = (k78) this.b;
                mb6 mb6Var = (mb6) this.c;
                long j7 = mb6Var.c;
                x88 x88Var = k78Var2.j0;
                if (j7 != aec.h(x88Var.s2).e() && ((wb6Var = k78Var2.i0.B0) == null || j7 != fh3.n(wb6Var.l()))) {
                    if (x88Var.D3 != null) {
                        for (int i18 = 0; i18 < x88Var.D3.peers.size(); i18++) {
                            if (j7 != fh3.n(x88Var.D3.peers.get(i18).peer)) {
                            }
                        }
                    }
                    Context context = k78Var2.getContext();
                    long j8 = mb6Var.c;
                    qp0 qp0Var = new qp0(k78Var2, mb6Var, b2);
                    e73 e73Var = new e73(b3);
                    my0 my0Var = new my0(1, (wqb) e73Var, context, false);
                    my0Var.J();
                    LinearLayout j9 = mk9.j(context, 1);
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 20.0f);
                    asb.X(textView, brb.j5, e73Var);
                    textView.setTypeface(hm.o());
                    textView.setText(nd6.M0(2131751429, null));
                    j9.addView(textView, dve.k(22.0f, 12.0f, 22.0f, 0.0f, -1, -2));
                    fh5 fh5Var = new fh5(context, e73Var);
                    fh5Var.setText(nd6.M0(2131751526, null));
                    j9.addView(fh5Var, dve.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                    ai2 ai2Var = new ai2(context, 4, 21, true, e73Var);
                    vh2 checkBoxRound = ai2Var.getCheckBoxRound();
                    int i19 = brb.V6;
                    int i20 = brb.g7;
                    int i21 = brb.k7;
                    checkBoxRound.b(i19, i20, i21);
                    ai2Var.e(nd6.M0(2131751435, null), null, false, true, false);
                    ai2Var.setOnClickListener(new qe(ai2Var, b3));
                    int i22 = brb.i6;
                    hg0 f0 = brb.f0(brb.v0(i22, e73Var), 2, -1);
                    wrb M = asb.M(i22);
                    ai2Var.setBackground(f0);
                    asb.j(ai2Var, f0, null, M, e73Var);
                    j9.addView(ai2Var, dve.o(-1, -2));
                    ai2 ai2Var2 = new ai2(context, 4, 21, true, e73Var);
                    ai2Var2.getCheckBoxRound().b(i19, i20, i21);
                    ai2Var2.e(nd6.a0(null, null, 2131751520, fh3.k(aec.t0, j8)), null, false, true, false);
                    ai2Var2.setOnClickListener(new qe(ai2Var2, (byte) 3));
                    hg0 f02 = brb.f0(brb.v0(i22, e73Var), 2, -1);
                    wrb M2 = asb.M(i22);
                    ai2Var2.setBackground(f02);
                    asb.j(ai2Var2, f02, null, M2, e73Var);
                    j9.addView(ai2Var2, dve.o(-1, -2));
                    ai2 ai2Var3 = new ai2(context, 4, 21, true, e73Var);
                    ai2Var3.getCheckBoxRound().b(i19, i20, i21);
                    ai2Var3.e(nd6.a0(null, null, 2131751501, fh3.k(aec.t0, j8)), null, false, false, false);
                    ai2Var3.setOnClickListener(new qe(ai2Var3, (byte) 4));
                    hg0 f03 = brb.f0(brb.v0(i22, e73Var), 2, -1);
                    wrb M3 = asb.M(i22);
                    ai2Var3.setBackground(f03);
                    asb.j(ai2Var3, f03, null, M3, e73Var);
                    j9.addView(ai2Var3, dve.o(-1, -2));
                    job jobVar = new job(context, e73Var);
                    jobVar.setBackgroundColor(-16777216);
                    jobVar.setFixedSize(12);
                    j9.addView(jobVar, dve.o(-1, -2));
                    FrameLayout frameLayout = new FrameLayout(context);
                    c61 c61Var = new c61(e73Var, context, true);
                    c61Var.i(nd6.M0(2131751446, null), false, true);
                    c61Var.setOnClickListener(new ni(ai2Var, ai2Var2, ai2Var3, qp0Var, my0Var, (byte) 8));
                    frameLayout.addView(c61Var, dve.d(-1, 48.0f, op7.D1, 16.0f, 16.0f, 16.0f, 16.0f));
                    j9.addView(frameLayout, dve.o(-1, -2));
                    my0Var.O = j9;
                    my0Var.show();
                    return;
                }
                TL_phone.deleteGroupCallMessages deletegroupcallmessages = new TL_phone.deleteGroupCallMessages();
                deletegroupcallmessages.call = k78Var2.P;
                deletegroupcallmessages.messages.add(Integer.valueOf(mb6Var.a));
                ConnectionsManager.getInstance(k78Var2.O).sendRequest(deletegroupcallmessages, null);
                k78Var2.b(mb6Var.a);
                return;
            case 9:
                wb6 wb6Var2 = (wb6) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                int i23 = 0;
                while (i23 < size) {
                    Object obj = arrayList.get(i23);
                    i23++;
                    TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) obj;
                    op7.f(wb6Var2.e).k(op7.G2, Long.valueOf(tL_updateGroupCallMessage.call.id), tL_updateGroupCallMessage, Boolean.TRUE);
                }
                return;
            case 10:
                te6 te6Var = (te6) this.b;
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
                hm.c3(new gu5(te6Var, createBitmap2, gLSurfaceView, b));
                return;
            case 11:
                te6 te6Var2 = (te6) this.b;
                gf6 gf6Var = (gf6) this.c;
                te6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                te6Var2.h0(gf6Var.f);
                te6Var2.y = false;
                return;
            case 12:
                ((EditText) this.b).removeTextChangedListener((qz) this.c);
                return;
            case 13:
                dh6 dh6Var = (dh6) this.b;
                Runnable runnable2 = (Runnable) this.c;
                bh6 bh6Var = dh6Var.a;
                int i24 = 0;
                while (true) {
                    vl2[] vl2VarArr = bh6Var.f;
                    if (i24 >= vl2VarArr.length) {
                        runnable2.run();
                        bh6Var.e = false;
                        return;
                    } else {
                        vl2VarArr[i24].D(0.0f);
                        i24++;
                    }
                }
            case 14:
                mh6 mh6Var = (mh6) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                rj6 rj6Var = mh6Var.E;
                rj6Var.y1(false, false);
                hm.t1(mh6Var.a);
                rj6Var.C1((TLRPC.TL_auth_authorization) tLObject2, false);
                return;
            case 15:
                mh6 mh6Var2 = (mh6) this.b;
                String str2 = (String) this.c;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = mh6Var2.n.current_algo;
                boolean z2 = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow;
                byte[] c2 = z2 ? xu9.c(hm.g1(str2), (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
                jh6 jh6Var = new jh6(mh6Var2, b3);
                if (z2) {
                    TL_account.Password password = mh6Var2.n;
                    TLRPC.TL_inputCheckPasswordSRP d3 = xu9.d(c2, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                    if (d3 == null) {
                        TLRPC.TL_error tL_error = new TLRPC.TL_error();
                        tL_error.text = "PASSWORD_HASH_INVALID";
                        jh6Var.run(null, tL_error);
                        return;
                    } else {
                        TLRPC.TL_auth_checkPassword tL_auth_checkPassword = new TLRPC.TL_auth_checkPassword();
                        tL_auth_checkPassword.password = d3;
                        i2 = ((e) mh6Var2.E).currentAccount;
                        ConnectionsManager.getInstance(i2).sendRequest(tL_auth_checkPassword, jh6Var, 10);
                        return;
                    }
                }
                return;
            case 16:
                di6 di6Var = (di6) this.b;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) this.c;
                di6Var.Q.y1(false, false);
                hm.t1(di6Var.Q.fragmentView.findFocus());
                di6Var.Q.C1((TLRPC.TL_auth_authorization) auth_authorization, true);
                TLRPC.FileLocation fileLocation = di6Var.P;
                if (fileLocation != null) {
                    Utilities.f.c(new x56(di6Var, fileLocation, b));
                    return;
                }
                return;
            case 17:
                di6 di6Var2 = (di6) this.b;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) this.c;
                i3 = ((e) di6Var2.Q).currentAccount;
                ye7 t1 = ye7.t1(i3);
                if (fileLocation2 != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(ad4.z(4));
                    sb.append("/");
                    sb.append(fileLocation2.volume_id);
                    sb.append("_");
                    t1.G2 = mk9.l(sb, fileLocation2.local_id, ".jpg");
                    t1.getFileLoader().h0(false, 16777216, t1.G2, true);
                    return;
                }
                return;
            case 18:
                ei6 ei6Var = (ei6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                rj6 rj6Var2 = ei6Var.H;
                rj6Var2.y1(false, true);
                if (tL_error2 != null) {
                    if (tL_error2.text.equals("2FA_RECENT_CONFIRM")) {
                        rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131745810, "ResetAccountCancelledAlert"));
                        return;
                    } else {
                        rj6Var2.z1(nd6.M0(2131745766, null), tL_error2.text);
                        return;
                    }
                }
                if (ei6Var.r == null || ei6Var.s == null || ei6Var.w == null) {
                    rj6Var2.J1(0, true, null, true);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("phoneFormated", ei6Var.r);
                bundle.putString("phoneHash", ei6Var.s);
                bundle.putString("code", ei6Var.w);
                rj6Var2.J1(5, true, bundle, false);
                return;
            case 19:
                vi6 vi6Var = (vi6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.S = nd6.M0(2131752528, null);
                alertDialog$Builder.a.U = nd6.a0("CancelLinkSuccess", null, 2131752529, yqb.k(new StringBuilder("+"), vi6Var.b, o98.f()));
                alertDialog$Builder.j(nd6.M0(2131751974, null), null);
                alertDialog$Builder.a.setOnDismissListener(new pi6(vi6Var, b4));
                alertDialog$Builder.o();
                return;
            case 20:
                ((vi6) this.b).h0 = ((TLRPC.TL_error) this.c).text;
                return;
            case 21:
                ((vi6) this.b).v0.C1((TLRPC.TL_auth_authorization) ((TLObject) this.c), false);
                return;
            case 22:
                vi6 vi6Var2 = (vi6) this.b;
                Runnable runnable3 = (Runnable) this.c;
                il2 il2Var = vi6Var2.f;
                int i25 = 0;
                while (true) {
                    vl2[] vl2VarArr2 = il2Var.f;
                    if (i25 >= vl2VarArr2.length) {
                        runnable3.run();
                        il2Var.e = false;
                        return;
                    } else {
                        vl2VarArr2[i25].D(0.0f);
                        i25++;
                    }
                }
            case 23:
                ((gl3) this.b).a((String) this.c);
                return;
            case 24:
                qj6 qj6Var = (qj6) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                rj6 rj6Var3 = qj6Var.h0;
                SharedPreferences f1 = ye7.f1();
                if (!f1.getBoolean("firstloginshow", true) && !rj6Var3.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    rj6Var3.getParentActivity().requestPermissions((String[]) arrayList2.toArray(new String[0]), 7);
                    return;
                }
                f1.edit().putBoolean("firstloginshow", false).commit();
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rj6Var3.getParentActivity());
                int i26 = brb.L5;
                alertDialog$Builder2.l(R.raw.incoming_calls, 46, brb.w0(null, i26, false), null);
                alertDialog$Builder2.m(i26, null);
                alertDialog$Builder2.j(nd6.M0(2131751704, "Continue"), null);
                String M0 = nd6.M0(2131754239, "AllowFillNumber");
                ie ieVar = alertDialog$Builder2.a;
                ieVar.U = M0;
                rj6Var3.n = rj6Var3.showDialog(ieVar, true, null);
                rj6Var3.d0 = true;
                return;
            case 25:
                qj6 qj6Var2 = (qj6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (qj6Var2.o()) {
                    ie ieVar2 = new ie(3, null, qj6Var2.getContext());
                    ieVar2.setOnCancelListener(new dt0(cancellationTokenSource, (byte) 11));
                    ieVar2.show();
                    qj6Var2.c0 = ieVar2;
                    return;
                }
                return;
            case 26:
                ((uj6) this.b).a0((ie) this.c);
                return;
            case 27:
                cm6 cm6Var = (cm6) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                cm6Var.d0 = false;
                if (tL_error3 == null) {
                    ul6 l0 = cm6Var.l0();
                    cm6Var.k0.clear();
                    cm6Var.n0(l0);
                    return;
                }
                return;
            case 28:
                tl6 tl6Var = (tl6) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                cm6 cm6Var2 = tl6Var.a;
                ul6 l02 = cm6Var2.l0();
                cm6Var2.j0.add(0, (TLRPC.TL_chatInviteExported) tLObject3);
                TLRPC.ChatFull chatFull = cm6Var2.d;
                if (chatFull != null) {
                    chatFull.invitesCount++;
                    cm6Var2.getMessagesStorage().x1(cm6Var2.d.invitesCount, cm6Var2.n);
                }
                cm6Var2.n0(l02);
                return;
            default:
                co6 co6Var = (co6) this.b;
                if (!((boolean[]) this.c)[0] && (ec7Var = co6Var.R) != null) {
                    ec7Var.run();
                }
                co6Var.R = null;
                return;
        }
    }
}
