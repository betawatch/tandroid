// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class vm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vm6(d47 d47Var, c37 c37Var, Runnable runnable) {
        this.a = (byte) 25;
        this.b = d47Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        eg7 eg7Var;
        long U;
        long S;
        float f;
        float f2;
        TLRPC.StickerSet stickerSet;
        NativeByteBuffer byteBufferValue;
        mia miaVar;
        byte b = 9;
        byte b2 = 3;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = null;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                bn6 bn6Var = (bn6) this.b;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) this.c;
                i = ((e) bn6Var.U).currentAccount;
                gj7 w1 = gj7.w1(i);
                if (fileLocation != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(og4.B(4));
                    sb.append("/");
                    sb.append(fileLocation.volume_id);
                    sb.append("_");
                    w1.L2 = emb.k(sb, fileLocation.local_id, ".jpg");
                    w1.getFileLoader().k0(false, 16777216, w1.L2, true);
                    break;
                }
                break;
            case 1:
                cn6 cn6Var = (cn6) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                po6 po6Var = cn6Var.K;
                po6Var.O1(false, true);
                if (tL_error == null) {
                    if (cn6Var.r != null && cn6Var.s != null && cn6Var.w != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("phoneFormated", cn6Var.r);
                        bundle.putString("phoneHash", cn6Var.s);
                        bundle.putString("code", cn6Var.w);
                        po6Var.a2(5, true, bundle, false);
                        break;
                    } else {
                        po6Var.a2(0, true, null, true);
                        break;
                    }
                } else if (tL_error.text.equals("2FA_RECENT_CONFIRM")) {
                    po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131745676, "ResetAccountCancelledAlert"));
                    break;
                } else {
                    po6Var.P1(ki6.M0(2131745632, null), tL_error.text);
                    break;
                }
                break;
            case 2:
                ((un6) this.b).y0.S1((j5d) ((TLObject) this.c), false);
                break;
            case 3:
                ((un6) this.b).k0 = ((TLRPC.TL_error) this.c).text;
                break;
            case 4:
                un6 un6Var = (un6) this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder((Activity) this.c);
                alertDialog$Builder.a.V = ki6.M0(2131752522, null);
                alertDialog$Builder.a.X = ki6.a0("CancelLinkSuccess", null, 2131752523, emb.l(new StringBuilder("+"), un6Var.b, sf8.g()));
                alertDialog$Builder.j(ki6.M0(2131751964, null), null);
                alertDialog$Builder.a.setOnDismissListener(new qn6(un6Var, b2));
                alertDialog$Builder.o();
                break;
            case 5:
                un6 un6Var2 = (un6) this.b;
                Runnable runnable = (Runnable) this.c;
                ul2 ul2Var = un6Var2.f;
                int i2 = 0;
                while (true) {
                    hm2[] hm2VarArr = ul2Var.f;
                    if (i2 >= hm2VarArr.length) {
                        runnable.run();
                        ul2Var.e = false;
                        break;
                    } else {
                        hm2VarArr[i2].E(0.0f);
                        i2++;
                    }
                }
            case 6:
                ((en3) this.b).a((String) this.c);
                break;
            case 7:
                oo6 oo6Var = (oo6) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                po6 po6Var2 = oo6Var.m0;
                SharedPreferences g1 = gj7.g1();
                if (g1.getBoolean("firstloginshow", true) || po6Var2.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                    g1.edit().putBoolean("firstloginshow", false).commit();
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(po6Var2.getParentActivity());
                    int i3 = aje.F5;
                    alertDialog$Builder2.l(R.raw.incoming_calls, 46, aje.v0(null, i3, false), null);
                    alertDialog$Builder2.m(i3, null);
                    alertDialog$Builder2.j(ki6.M0(2131751694, "Continue"), null);
                    String M0 = ki6.M0(2131754231, "AllowFillNumber");
                    ze zeVar = alertDialog$Builder2.a;
                    zeVar.X = M0;
                    po6Var2.n = po6Var2.showDialog(zeVar, true, null);
                    po6Var2.g0 = true;
                    break;
                } else {
                    po6Var2.i0++;
                    try {
                        po6Var2.getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 7);
                        break;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        po6Var2.V1();
                        return;
                    }
                }
                break;
            case 8:
                oo6 oo6Var2 = (oo6) this.b;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.c;
                if (oo6Var2.o()) {
                    ze zeVar2 = new ze(3, null, oo6Var2.getContext());
                    zeVar2.setOnCancelListener(new vt0(cancellationTokenSource, (byte) 12));
                    zeVar2.show();
                    oo6Var2.h0 = zeVar2;
                    break;
                }
                break;
            case 9:
                ((so6) this.b).i0((ze) this.c);
                break;
            case 10:
                xq6 xq6Var = (xq6) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                xq6Var.g0 = false;
                if (tL_error2 == null) {
                    rq6 t0 = xq6Var.t0();
                    xq6Var.n0.clear();
                    xq6Var.v0(t0);
                    break;
                }
                break;
            case 11:
                mk4 mk4Var = (mk4) this.b;
                TLObject tLObject = (TLObject) this.c;
                xq6 xq6Var2 = (xq6) mk4Var.a;
                rq6 t02 = xq6Var2.t0();
                xq6Var2.m0.add(0, (xzb) tLObject);
                vub vubVar = xq6Var2.d;
                if (vubVar != null) {
                    vubVar.invitesCount++;
                    xq6Var2.getMessagesStorage().B1(xq6Var2.d.invitesCount, xq6Var2.n);
                }
                xq6Var2.v0(t02);
                break;
            case 12:
                zs6 zs6Var = (zs6) this.b;
                if (!((boolean[]) this.c)[0] && (eg7Var = zs6Var.U) != null) {
                    eg7Var.run();
                }
                zs6Var.U = null;
                break;
            case 13:
                MediaController mediaController = (MediaController) this.b;
                File file = (File) this.c;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    int i4 = mediaController.o0 + 1;
                    mediaController.o0 = i4;
                    ccf ccfVar = mediaController.n0;
                    if (ccfVar != null) {
                        ccfVar.l0();
                    }
                    ccf ccfVar2 = new ccf(false, false);
                    mediaController.n0 = ccfVar2;
                    ccfVar2.N = new ne(mediaController, i4, b);
                    ccfVar2.i0(Uri.fromFile(file), "other");
                    mediaController.n0.w0(3);
                    mediaController.n0.g0();
                    break;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    ccf ccfVar3 = mediaController.n0;
                    if (ccfVar3 != null) {
                        ccfVar3.l0();
                        mediaController.n0 = null;
                        return;
                    }
                    return;
                }
            case 14:
                j5 j5Var = (j5) this.b;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.c;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                og4.I(j5Var.a).a0(tL_document, null, 1, 1);
                break;
            case 15:
                ze zeVar3 = (ze) this.b;
                Float f3 = (Float) this.c;
                ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                try {
                    zeVar3.o((int) (f3.floatValue() * 100.0f));
                    break;
                } catch (Exception e3) {
                    tg4.g(e3, true);
                    return;
                }
            case 16:
                MediaController mediaController2 = (MediaController) this.b;
                xa7 xa7Var = (xa7) this.c;
                ConcurrentHashMap concurrentHashMap4 = MediaController.N1;
                mediaController2.P(xa7Var, true);
                break;
            case 17:
                d03 d03Var = (d03) this.b;
                xa7 xa7Var2 = (xa7) this.c;
                MediaController mediaController3 = (MediaController) d03Var.c;
                ccf ccfVar4 = mediaController3.m0;
                if ((ccfVar4 != null || mediaController3.I0 != null) && !mediaController3.k0) {
                    try {
                        ccf ccfVar5 = mediaController3.I0;
                        if (ccfVar5 != null) {
                            U = ccfVar5.U();
                            S = ((MediaController) d03Var.c).I0.S();
                            if (S >= 0 && U > 0) {
                                float f4 = U;
                                f2 = ((MediaController) d03Var.c).I0.J() / f4;
                                f = S / f4;
                                if (f >= 1.0f) {
                                    break;
                                }
                            }
                        } else {
                            U = ccfVar4.U();
                            S = ((MediaController) d03Var.c).m0.S();
                            f = U >= 0 ? S / U : 0.0f;
                            float J = ((MediaController) d03Var.c).m0.J() / U;
                            if (U != -9223372036854775807L && S >= 0 && ((MediaController) d03Var.c).x0 == 0.0f) {
                                f2 = J;
                            }
                        }
                        MediaController mediaController4 = (MediaController) d03Var.c;
                        xa7Var2.j0 = (int) (U / 1000);
                        xa7Var2.b0 = f;
                        xa7Var2.i0 = (int) (S / 1000);
                        xa7Var2.e0 = S;
                        xa7Var2.f0 = U;
                        xa7Var2.g0 = f2;
                        if (f >= 0.0f && mediaController4.r0 != null) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            MediaController mediaController5 = (MediaController) d03Var.c;
                            if (elapsedRealtime - mediaController5.s0 >= 1000) {
                                String str = mediaController5.r0;
                                mediaController5.s0 = SystemClock.elapsedRealtime();
                                Utilities.e.b(new ju6(str, f, (byte) 0));
                            }
                        }
                        yv7.f(xa7Var2.K1).k(yv7.g2, Integer.valueOf(xa7Var2.j1()), Float.valueOf(f));
                        break;
                    } catch (Exception e4) {
                        tg4.g(e4, true);
                        return;
                    }
                }
                break;
            case 18:
                ru6 ru6Var = (ru6) this.b;
                xa7 xa7Var3 = (xa7) this.c;
                TLRPC.Document I0 = xa7Var3.I0();
                TLRPC.Document document = xa7Var3.n3;
                if (document != null) {
                    I0 = document;
                }
                if (I0 != null) {
                    ru6Var.d.put(og4.t(null, I0), xa7Var3);
                    og4.I(ru6Var.a.a).a0(I0, xa7Var3, 3, xa7.g6(xa7Var3.k) ? 2 : 0);
                    break;
                }
                break;
            case 19:
                sy6 sy6Var = (sy6) this.b;
                q7d q7dVar = (q7d) this.c;
                try {
                    sy6Var.getMessagesStorage().b.executeFast("DELETE FROM chat_hints WHERE 1").stepThis().dispose();
                    sy6Var.getMessagesStorage().b.beginTransaction();
                    sy6Var.getMessagesStorage().r1(q7dVar.users, q7dVar.chats, false, false);
                    SQLitePreparedStatement executeFast = sy6Var.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
                    for (int i5 = 0; i5 < q7dVar.categories.size(); i5++) {
                        wsc wscVar = q7dVar.categories.get(i5);
                        usc uscVar = wscVar.category;
                        int i6 = uscVar == usc.c ? 1 : uscVar == usc.a ? 2 : uscVar == usc.b ? 3 : 0;
                        for (int i7 = 0; i7 < wscVar.peers.size(); i7++) {
                            tsc tscVar = wscVar.peers.get(i7);
                            executeFast.requery();
                            executeFast.bindLong(1, xa7.G1(tscVar.peer));
                            executeFast.bindInteger(2, i6);
                            executeFast.bindDouble(3, tscVar.rating);
                            executeFast.bindInteger(4, 0);
                            executeFast.step();
                        }
                    }
                    executeFast.dispose();
                    sy6Var.getMessagesStorage().b.commitTransaction();
                    nm.h3(new fy6(sy6Var, b));
                    break;
                } catch (Exception e5) {
                    tg4.g(e5, true);
                    return;
                }
            case 20:
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                Runnable runnable2 = (Runnable) this.c;
                if (atomicInteger.decrementAndGet() == 0 && runnable2 != null) {
                    nm.h3(runnable2);
                    break;
                }
                break;
            case 21:
                boolean[] zArr = (boolean[]) this.b;
                lx6 lx6Var = (lx6) this.c;
                if (!zArr[0]) {
                    lx6Var.run();
                    zArr[0] = true;
                    break;
                }
                break;
            case 22:
                sy6 sy6Var2 = (sy6) this.b;
                TLRPC.StickerSet stickerSet2 = (TLRPC.StickerSet) this.c;
                try {
                    SQLiteCursor queryFinalized = sy6Var2.getMessagesStorage().b.queryFinalized("SELECT document FROM web_recent_v3 WHERE id = 's_" + stickerSet2.id + "'", new Object[0]);
                    if (queryFinalized.next() && !queryFinalized.isNull(0) && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                        tL_messages_stickerSet = TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null || stickerSet.hash != stickerSet2.hash) {
                        sy6Var2.P0(stickerSet2, false);
                    }
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                        nm.h3(new ov6(sy6Var2, tL_messages_stickerSet, b3));
                        break;
                    }
                } catch (Throwable th) {
                    tg4.g(th, true);
                    return;
                }
                break;
            case 23:
                zx4 zx4Var = (zx4) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = ((sy6) zx4Var.c).E0;
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                break;
            case 24:
                vr vrVar = (vr) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = ((sy6) vrVar.d).E0;
                arrayList5.clear();
                arrayList5.addAll(arrayList4);
                yv7.e().k(yv7.d5, new Object[0]);
                break;
            case 25:
                d47 d47Var = (d47) this.b;
                Runnable runnable3 = (Runnable) this.c;
                d47Var.getClass();
                runnable3.run();
                break;
            case 26:
                d47 d47Var2 = (d47) this.b;
                ap8 ap8Var = (ap8) this.c;
                v47 v47Var = d47Var2.h;
                d47Var2.t = ap8Var;
                r94 r94Var = new r94(d47Var2, ap8Var);
                ap8Var.y(r94Var);
                d47Var2.u = r94Var;
                try {
                    v47Var.l.A(0, ap8Var);
                } catch (RemoteException e6) {
                    cdg.e("MediaSessionImpl", "Exception in using media1 API", e6);
                }
                ((l37) v47Var.p.b).a.setActive(true);
                d47Var2.s = new wo8(ap8Var.U(), 0, ap8Var.R0(), ap8Var.Q0(), ap8Var.Q0(), 0, ap8Var.j(), ap8Var.x0(), ap8Var.F0(), ap8Var.B(), ap8Var.T0(), 0, ap8Var.m0(18) ? ap8Var.g0() : vz6.M, ap8Var.m0(22) ? ap8Var.D() : 1.0f, 1.0f, ap8Var.m0(21) ? ap8Var.F() : n10.i, 0, ap8Var.m0(28) ? ap8Var.h0() : k63.d, ap8Var.H(), ap8Var.m0(23) ? ap8Var.l() : 0, ap8Var.m0(23) && ap8Var.z0(), ap8Var.s(), 1, ap8Var.v0(), ap8Var.h(), ap8Var.g(), ap8Var.f(), ap8Var.U0(), ap8Var.O0(), ap8Var.X(), ap8Var.x(), ap8Var.m0(30) ? ap8Var.f0() : ixe.b, ap8Var.G0());
                d47Var2.f(ap8Var.q());
                break;
            case 27:
                su5 su5Var = (su5) this.b;
                ResultReceiver resultReceiver = (ResultReceiver) this.c;
                try {
                    miaVar = (mia) su5Var.a;
                    evh.l(miaVar, "SessionResult must not be null");
                } catch (InterruptedException e7) {
                    e = e7;
                    cdg.h("MediaSessionLegacyStub", "Custom command failed", e);
                    miaVar = new mia(-1);
                } catch (CancellationException e8) {
                    cdg.h("MediaSessionLegacyStub", "Custom command cancelled", e8);
                    miaVar = new mia(1);
                } catch (ExecutionException e9) {
                    e = e9;
                    cdg.h("MediaSessionLegacyStub", "Custom command failed", e);
                    miaVar = new mia(-1);
                }
                resultReceiver.send(miaVar.a, miaVar.b);
                break;
            case 28:
                ((nv2) this.b).accept((e67) this.c);
                break;
            default:
                r02 r02Var = (r02) this.b;
                l7 l7Var = (l7) this.c;
                r02Var.s0(true);
                l7Var.requestFocus();
                nm.h3(new c06(l7Var, b2));
                break;
        }
    }

    public /* synthetic */ vm6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
