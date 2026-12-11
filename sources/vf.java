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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vf implements ud, sv2, vkc, go7, tkc, ox6, bpb, NativeInstance.PayloadCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vf(int i, Context context, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = tL_messages_stickerSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // sv2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        yha yhaVar;
        e37 e37Var = (e37) this.c;
        d27 d27Var = (d27) this.d;
        try {
            yhaVar = (yha) ((pd6) obj).get();
            g5f.l(yhaVar, "SessionResult must not be null");
        } catch (InterruptedException e) {
            e = e;
            hod.g("MediaSessionStub", "Session operation failed", e);
            yhaVar = new yha(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        } catch (CancellationException e2) {
            hod.g("MediaSessionStub", "Session operation cancelled", e2);
            yhaVar = new yha(1);
        } catch (ExecutionException e3) {
            e = e3;
            hod.g("MediaSessionStub", "Session operation failed", e);
            yhaVar = new yha(!(e.getCause() instanceof UnsupportedOperationException) ? -6 : -1);
        }
        y47.W(e37Var, d27Var, this.b, yhaVar);
    }

    @Override // go7
    public final void b(Canvas canvas) {
        ts9 ts9Var = (ts9) this.c;
        View view = (View) this.d;
        AtomicReference atomicReference = ts9Var.E;
        StaticLayout staticLayout = ts9Var.b;
        ArrayList arrayList = ts9Var.x;
        qxa.g(view, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        bya.a(canvas, ts9Var.b);
        an.drawAnimatedEmojis(canvas, ts9Var.b, ts9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override // ox6
    public final void h(String str, ArrayList arrayList) {
        gdb gdbVar = (gdb) this.c;
        HashMap hashMap = (HashMap) this.d;
        hdb hdbVar = gdbVar.a;
        int i = hdbVar.Q;
        HashMap hashMap2 = hdbVar.J;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((nx6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    gdbVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        hdbVar.K.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                hdbVar.f();
            }
        }
    }

    @Override // vkc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ((ms7) this.c).f1(this.b, (is7) this.d, (ggc) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override // bpb
    public final Object j() {
        jb0 jb0Var = (jb0) this.c;
        ((wo3) jb0Var.d).E((bc0) this.d, this.b + 1, false);
        return null;
    }

    @Override // tkc
    public final void k(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        int i = this.b;
        String V = ca7.V(document, "😀", Integer.valueOf(i));
        String str = TextUtils.isEmpty(V) ? "😀" : V;
        ce ceVar = new ce(3, null, context);
        TLRPC.TL_stickers_addStickerToSet tL_stickers_addStickerToSet = new TLRPC.TL_stickers_addStickerToSet();
        tL_stickers_addStickerToSet.stickerset = rx6.b0(tL_messages_stickerSet.set);
        tL_stickers_addStickerToSet.sticker = rx6.c0(document, str);
        ConnectionsManager.getInstance(djc.t0).sendRequest(tL_stickers_addStickerToSet, new nv0((Object) ceVar, i, (Object) document, obj, (Object) tL_stickers_addStickerToSet, (byte) 13));
        try {
            ceVar.r(350L);
        } catch (Exception unused) {
        }
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                bk bkVar = (bk) obj2;
                xk7 xk7Var = (xk7) obj;
                String trim = bkVar.getText().toString().trim();
                if (trim.length() <= i2 && !trim.isEmpty()) {
                    xk7Var.a(trim);
                    ceVar.dismiss();
                    break;
                } else {
                    am.C3(bkVar);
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
                    ceVar.dismiss();
                    break;
                } else {
                    am.C3(t51Var);
                    break;
                }
            case 2:
                hw1 hw1Var = (hw1) obj2;
                hw1Var.getMessagesController().M3(hw1Var.e, hw1Var.f, this.b, false, !r4[1], ((boolean[]) obj)[0]);
                e41 B = m41.B(hw1Var, true, null, null, hw1Var.Ha);
                B.j();
                i31 i31Var = B.e;
                i31Var.postDelayed(new s21(i31Var, (byte) 2), 550L);
                break;
            case 3:
                ((hw1) obj2).D9(i2, (ca7) obj);
                break;
            case 4:
            case 5:
            case 9:
            case 10:
            case 13:
            case 14:
            default:
                ((StickersActivity) obj2).l0(i2, (ArrayList) obj);
                break;
            case 6:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                xe5 xe5Var = ((ud5) obj2).n1.b;
                xe5Var.P2.C(i2, editTextBoldCursor.getText().toString());
                am.w1(editTextBoldCursor);
                xe5Var.X0().j(i2 == 0 ? 39 : 100, 0L, null);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().playStartRecordSound();
                    break;
                }
                break;
            case 7:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                HashMap hashMap = (HashMap) obj;
                String str = LaunchActivity.D1;
                ArrayList arrayList = launchActivity.e0;
                if (!arrayList.isEmpty() && am.K1((e) j10.g(1, arrayList))) {
                    pi6 pi6Var = new pi6(0);
                    pi6Var.M0 = new ph((Object) hashMap, i2, (byte) 10);
                    launchActivity.t0(pi6Var);
                    break;
                }
                break;
            case 8:
                ((pi6) obj2).J0(900, i2, (TLRPC.User) obj);
                break;
            case 11:
                hzc.P0(i2, (ewb) obj, (Context) obj2);
                break;
            case 12:
                ((PasscodeActivity) obj2).s0((ox7) obj, i2);
                break;
            case 15:
                x3a x3aVar = (x3a) obj2;
                TLRPC.Reaction reaction = (TLRPC.Reaction) obj;
                String obj4 = x3aVar.getText().toString();
                if (obj4.length() <= 12) {
                    li7.s1(i2).x4(sc9.d(reaction), obj4);
                    ceVar.dismiss();
                    break;
                } else {
                    am.C3(x3aVar);
                    break;
                }
            case 16:
                ((SessionsActivity) obj2).l0(i2, (boolean[]) obj);
                break;
        }
    }

    @Override // org.telegram.messenger.voip.NativeInstance.PayloadCallback
    public final void run(int i, String str) {
        ((VoIPService) this.c).lambda$createGroupInstance$70(this.b, (boolean[]) this.d, i, str);
    }

    public /* synthetic */ vf(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ vf(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
