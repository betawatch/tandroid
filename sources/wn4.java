// default package

import android.content.Context;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class wn4 implements nbf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ wn4(int i, c cVar, String str, byte[] bArr, byte[] bArr2, bfe bfeVar, hd5 hd5Var) {
        this.b = i;
        this.c = cVar;
        this.d = str;
        this.e = bArr;
        this.f = bArr2;
        this.g = bfeVar;
        this.h = hd5Var;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        String str;
        t0d t0dVar;
        String str2;
        int i;
        switch (this.a) {
            case 0:
                CancellationToken cancellationToken = (CancellationToken) this.c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
                Runnable[] runnableArr = (Runnable[]) this.e;
                e43 e43Var = (e43) this.f;
                Context context = (Context) this.g;
                dn6 dn6Var = (dn6) this.h;
                int i2 = this.b;
                h8d h8dVar = (h8d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (!cancellationToken.isCancellationRequested()) {
                    if (h8dVar == null || tL_error != null) {
                        taskCompletionSource.trySetException(new ConnectionsManager.RequestException(tL_error));
                        break;
                    } else {
                        try {
                            str = hx0.x(new JSONArray().put(hx0.y("protocol", "openid4vp-v1-unsigned", "data", hx0.z("response_type", "vp_token", "response_mode", "dc_api", "nonce", h8dVar.nonce, "dcql_query", hx0.x(new JSONArray().put(new JSONObject(h8dVar.digital_credential_payload)), "credentials")))), "requests").toString();
                        } catch (Exception unused) {
                            str = null;
                        }
                        if (str == null) {
                            taskCompletionSource.trySetException(new Exception("Failed to create Firebase PNV payload"));
                            break;
                        } else {
                            v05 v05Var = new v05(str);
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(v05Var);
                            t05 t05Var = new t05(nn2.k(arrayList), false);
                            CancellationSignal cancellationSignal = new CancellationSignal();
                            runnableArr[0] = new al4(cancellationSignal, (byte) 6);
                            if (cancellationToken.isCancellationRequested()) {
                                cancellationSignal.cancel();
                                break;
                            } else {
                                e43Var.d(context, t05Var, cancellationSignal, new lc((byte) 0), new xn4(cancellationToken, taskCompletionSource, dn6Var, i2, runnableArr));
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                int i3 = this.b;
                c cVar = (c) this.c;
                String str3 = (String) this.d;
                byte[] bArr = (byte[]) this.e;
                byte[] bArr2 = (byte[]) this.f;
                bfe bfeVar = (bfe) this.g;
                hd5 hd5Var = (hd5) this.h;
                y1d y1dVar = (y1d) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                byte b = 2;
                if (y1dVar != null) {
                    rvc rvcVar = y1dVar.update;
                    t0dVar = rvcVar instanceof t0d ? (t0d) rvcVar : null;
                    ArrayList<rvc> arrayList2 = y1dVar.updates;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        rvc rvcVar2 = arrayList2.get(i4);
                        i4++;
                        rvc rvcVar3 = rvcVar2;
                        if (rvcVar3 instanceof t0d) {
                            t0dVar = (t0d) rvcVar3;
                        }
                    }
                    Utilities.d.b(new gg(i3, y1dVar, b));
                } else {
                    t0dVar = null;
                }
                if (tL_error2 != null && "WALLET_KEY_MISMATCH".equals(tL_error2.text)) {
                    cVar.O();
                }
                byte b2 = 1;
                if (t0dVar != null && !TextUtils.isEmpty(t0dVar.msg_hash)) {
                    p5d p5dVar = new p5d();
                    r3d r3dVar = new r3d();
                    r3dVar.address = str3;
                    r3dVar.balance = cVar.C();
                    if (bArr2 != null) {
                        r3dVar.public_key = bArr;
                        r3dVar.state_init = bArr2;
                    }
                    p5dVar.wallet = r3dVar;
                    String str4 = t0dVar.msg_hash;
                    byte[] bArr3 = bfeVar.data_normal;
                    try {
                        ByteBuffer wrap = ByteBuffer.wrap(bArr3);
                        if (wrap.getInt() == -1242653582) {
                            byte b3 = wrap.get();
                            int i5 = b3 & 7;
                            int i6 = wrap.get() & 255;
                            if (i5 >= 1) {
                                int i7 = 4;
                                if (i5 <= 4 && i6 >= 1) {
                                    char c = '\b';
                                    if (i6 <= 8) {
                                        int d = (int) c6i.d(i5, wrap);
                                        long d2 = c6i.d(i5, wrap);
                                        c6i.d(i5, wrap);
                                        c6i.d(i6, wrap);
                                        if (d2 == 1 && d >= 1 && d <= bArr3.length) {
                                            int d3 = (int) c6i.d(i5, wrap);
                                            if ((b3 & 128) != 0) {
                                                wrap.position((i6 * d) + wrap.position());
                                            }
                                            byte[][] bArr4 = new byte[d][];
                                            int[][] iArr = new int[d][];
                                            int[] iArr2 = new int[d];
                                            int i8 = 0;
                                            while (true) {
                                                if (i8 < d) {
                                                    int i9 = wrap.get() & 255;
                                                    char c2 = c;
                                                    int i10 = wrap.get() & 255;
                                                    if (i9 <= i7) {
                                                        iArr2[i8] = i10;
                                                        byte[] bArr5 = new byte[(i10 + 1) / 2];
                                                        bArr4[i8] = bArr5;
                                                        wrap.get(bArr5);
                                                        iArr[i8] = new int[i9];
                                                        while (i < i9) {
                                                            int i11 = i;
                                                            iArr[i8][i11] = (int) c6i.d(i5, wrap);
                                                            int i12 = iArr[i8][i11];
                                                            i = (i12 > i8 && i12 < d) ? i11 + 1 : 0;
                                                        }
                                                        i8++;
                                                        i7 = 4;
                                                        c = c2;
                                                    }
                                                } else {
                                                    int[] iArr3 = new int[d];
                                                    byte[][] bArr6 = new byte[d][];
                                                    int i13 = d - 1;
                                                    while (i13 >= 0) {
                                                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                                        messageDigest.update((byte) iArr[i13].length);
                                                        messageDigest.update((byte) iArr2[i13]);
                                                        messageDigest.update(bArr4[i13]);
                                                        int[] iArr4 = iArr[i13];
                                                        int length = iArr4.length;
                                                        int i14 = 0;
                                                        while (i14 < length) {
                                                            int i15 = iArr4[i14];
                                                            iArr3[i13] = Math.max(iArr3[i13], iArr3[i15] + 1);
                                                            messageDigest.update((byte) (iArr3[i15] >> 8));
                                                            messageDigest.update((byte) iArr3[i15]);
                                                            i14++;
                                                            b2 = b2;
                                                        }
                                                        byte b4 = b2;
                                                        for (int i16 : iArr[i13]) {
                                                            messageDigest.update(bArr6[i16]);
                                                        }
                                                        bArr6[i13] = messageDigest.digest();
                                                        i13--;
                                                        b2 = b4;
                                                    }
                                                    byte b5 = b2;
                                                    int b6 = c6i.b(bArr4[d3], iArr[d3]);
                                                    if (b6 >= 0) {
                                                        byte[] bArr7 = new byte[35];
                                                        c6i.c(0, bArr7);
                                                        for (int i17 = 0; i17 < 267; i17++) {
                                                            int i18 = i17 + 4;
                                                            if (c6i.a(i18, bArr4[d3])) {
                                                                c6i.c(i18, bArr7);
                                                            }
                                                        }
                                                        c6i.c(ex7.y4, bArr7);
                                                        c6i.c(ex7.z4, bArr7);
                                                        MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                                                        messageDigest2.update(b5);
                                                        messageDigest2.update((byte) 69);
                                                        messageDigest2.update(bArr7);
                                                        messageDigest2.update((byte) (iArr3[b6] >> 8));
                                                        messageDigest2.update((byte) iArr3[b6]);
                                                        messageDigest2.update(bArr6[b6]);
                                                        str2 = Utilities.f(messageDigest2.digest()).toLowerCase(Locale.ROOT);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } catch (RuntimeException | NoSuchAlgorithmException unused2) {
                    }
                    str2 = null;
                    if (str2 != null) {
                        str4 = Base64.encodeToString(Utilities.w(str2), 2);
                    }
                    p5dVar.msg_hash = str4;
                    hd5Var.d = false;
                    if (!hd5Var.f) {
                        hd5Var.f = true;
                        hd5Var.b.d(p5dVar);
                    }
                    if (!hd5Var.e) {
                        hd5Var.a.dismiss();
                        break;
                    }
                } else {
                    v41.c0(uc5.z(tL_error2, "widget sendTransfer"));
                    ao0 ao0Var = (tL_error2 == null || tL_error2.code != 400) ? new ao0((byte) 14) : new ao0((byte) 13);
                    hd5Var.d = false;
                    if (!hd5Var.f) {
                        hd5Var.f = true;
                        ao0Var.a(hd5Var.b);
                    }
                    if (!hd5Var.e) {
                        hd5Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ wn4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, Runnable[] runnableArr, e43 e43Var, Context context, dn6 dn6Var, int i) {
        this.c = cancellationToken;
        this.d = taskCompletionSource;
        this.e = runnableArr;
        this.f = e43Var;
        this.g = context;
        this.h = dn6Var;
        this.b = i;
    }
}
