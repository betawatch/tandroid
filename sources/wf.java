// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf implements vd, uv2, elc, to7, clc, ay6, fpb, NativeInstance.PayloadCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wf(int i, Context context, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = tL_messages_stickerSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // uv2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        gia giaVar;
        q37 q37Var = (q37) this.c;
        p27 p27Var = (p27) this.d;
        try {
            giaVar = (gia) ((qd6) obj).get();
            p5f.l(giaVar, "SessionResult must not be null");
        } catch (InterruptedException e) {
            e = e;
            ood.g("MediaSessionStub", "Session operation failed", e);
            giaVar = new gia(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        } catch (CancellationException e2) {
            ood.g("MediaSessionStub", "Session operation cancelled", e2);
            giaVar = new gia(1);
        } catch (ExecutionException e3) {
            e = e3;
            ood.g("MediaSessionStub", "Session operation failed", e);
            giaVar = new gia(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        }
        k57.W(q37Var, p27Var, this.b, giaVar);
    }

    @Override // to7
    public final void b(Canvas canvas) {
        at9 at9Var = (at9) this.c;
        View view = (View) this.d;
        AtomicReference atomicReference = at9Var.E;
        StaticLayout staticLayout = at9Var.b;
        ArrayList arrayList = at9Var.x;
        wxa.g(view, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        hya.a(canvas, at9Var.b);
        bn.drawAnimatedEmojis(canvas, at9Var.b, at9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override // ay6
    public final void h(String str, ArrayList arrayList) {
        ldb ldbVar = (ldb) this.c;
        HashMap hashMap = (HashMap) this.d;
        mdb mdbVar = ldbVar.a;
        int i = mdbVar.Q;
        HashMap hashMap2 = mdbVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((zx6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    ldbVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        mdbVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                mdbVar.f();
            }
        }
    }

    @Override // elc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ((zs7) this.c).d1(this.b, (vs7) this.d, (sgc) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override // clc
    public final void j(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String V = pa7.V(document, "😀", Integer.valueOf(i));
        String str = TextUtils.isEmpty(V) ? "😀" : V;
        de deVar = new de(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = dy6.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = dy6.c0(document, str);
        ConnectionsManager.getInstance(njc.t0).sendRequest(tL_stickers_addStickerToSet, new nv0((Object) deVar, i, (Object) document, obj, (Object) tL_stickers_addStickerToSet, (byte) 13));
        try {
            deVar.r(350L);
        } catch (Exception unused) {
        }
    }

    @Override // fpb
    public final Object l() {
        jb0 jb0Var = (jb0) this.c;
        ((xo3) jb0Var.d).E((bc0) this.d, this.b + 1, false);
        return null;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ck ckVar = (ck) obj2;
                kl7 kl7Var = (kl7) obj;
                String trim = ckVar.getText().toString().trim();
                if (trim.length() <= i2 && !trim.isEmpty()) {
                    kl7Var.a(trim);
                    deVar.dismiss();
                    break;
                } else {
                    bm.C3(ckVar);
                    break;
                }
                break;
            case 1:
                t51 t51Var = (t51) obj2;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                String obj3 = t51Var.getText().toString();
                if (obj3.length() <= 32) {
                    a61 d = a61.d(i2);
                    TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                    if (c != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = c.message;
                        tL_inputBusinessChatLink.entities = c.entities;
                        tL_inputBusinessChatLink.title = obj3;
                        d.b(c, tL_inputBusinessChatLink, null);
                    }
                    deVar.dismiss();
                    break;
                } else {
                    bm.C3(t51Var);
                    break;
                }
            case 2:
                kw1 kw1Var = (kw1) obj2;
                kw1Var.getMessagesController().M3(kw1Var.e, kw1Var.f, this.b, false, !r4[1], ((boolean[]) obj)[0]);
                e41 B = m41.B(kw1Var, true, null, null, kw1Var.Da);
                B.j();
                i31 i31Var = B.e;
                i31Var.postDelayed(new s21(i31Var, (byte) 2), 550L);
                break;
            case 3:
                ((kw1) obj2).C9(i2, (pa7) obj);
                break;
            case 4:
            case 5:
            case 9:
            case 10:
            case 13:
            case 14:
            default:
                ((StickersActivity) obj2).k0(i2, (ArrayList) obj);
                break;
            case 6:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                xe5 xe5Var = ((ud5) obj2).n1.b;
                xe5Var.P2.C(i2, editTextBoldCursor.getText().toString());
                bm.w1(editTextBoldCursor);
                xe5Var.X0().j(i2 == 0 ? 39 : 100, 0L, null);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().playStartRecordSound();
                    break;
                }
                break;
            case 7:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                HashMap hashMap = (HashMap) obj;
                String str = LaunchActivity.C1;
                ArrayList arrayList = launchActivity.e0;
                if (!arrayList.isEmpty() && bm.K1((e) k10.g(1, arrayList))) {
                    qi6 qi6Var = new qi6(0);
                    qi6Var.M0 = new qh((Object) hashMap, i2, (byte) 9);
                    launchActivity.t0(qi6Var);
                    break;
                }
                break;
            case 8:
                ((qi6) obj2).I0(900, i2, (TLRPC.User) obj);
                break;
            case 11:
                ozc.O0(i2, (iwb) obj, (Context) obj2);
                break;
            case 12:
                ((PasscodeActivity) obj2).r0((by7) obj, i2);
                break;
            case 15:
                g4a g4aVar = (g4a) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = g4aVar.getText().toString();
                if (obj4.length() <= 12) {
                    xi7.s1(i2).x4(bd9.d(reaction), obj4);
                    deVar.dismiss();
                    break;
                } else {
                    bm.C3(g4aVar);
                    break;
                }
            case 16:
                ((SessionsActivity) obj2).k0(i2, (boolean[]) obj);
                break;
        }
    }

    @Override // org.telegram.messenger.voip.NativeInstance.PayloadCallback
    public final void run(int i, String str) {
        ((VoIPService) this.c).lambda$createGroupInstance$70(this.b, (boolean[]) this.d, i, str);
    }

    public /* synthetic */ wf(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ wf(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
