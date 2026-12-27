// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import android.util.Pair;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.car.app.CarAppPermissionActivity;
import androidx.car.app.IOnRequestPermissionsListener;
import androidx.car.app.IStartCarApp;
import androidx.car.app.notification.CarAppNotificationBroadcastReceiver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegateTimestamp;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z21 implements RequestDelegateTimestamp, age, ve, sp3, pq9, u9, oe0, fn9, ip7, bl, wb6, tm9, dk9, ds7, ResultCallback, zv5, tn8, rz5, z42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z21(mi1 mi1Var, vf2 vf2Var, TLRPC.User user) {
        this.a = (byte) 7;
        this.b = mi1Var;
        this.c = user;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        hh7 threadMessage;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                qx1 qx1Var = (qx1) obj2;
                qx1Var.getSendMessagesHelper().q0(voa.b((String) obj, qx1Var.q6, qx1Var.K5, qx1Var.q4, null, false, null, null, null, z, i, 0, null, false));
                qx1Var.e0.setFieldText("");
                qx1Var.M7(false);
                break;
            case 15:
                qx1 qx1Var2 = (qx1) obj2;
                qx1Var2.O6();
                xoa.X(qx1Var2.getAccountInstance(), (Uri) obj, qx1Var2.q6, qx1Var2.K5, qx1Var2.q4, null, qx1Var2.M5, z, i, qx1Var2.h7());
                break;
            case 18:
                ax1 ax1Var = (ax1) obj2;
                hh7 hh7Var = (hh7) obj;
                if (z) {
                    ax1Var.a.getMessagesController().t(hh7Var.k.id, i, cm3.n(hh7Var.k.peer_id), null, false);
                    break;
                }
                break;
            case 21:
                String str = (String) obj;
                ChatActivityEnterView chatActivityEnterView = ((n02) obj2).a;
                long j = chatActivityEnterView.I3;
                hh7 hh7Var2 = chatActivityEnterView.L3;
                threadMessage = chatActivityEnterView.getThreadMessage();
                voa b2 = voa.b(str, j, hh7Var2, threadMessage, null, false, null, null, null, z, i, i2, null, false);
                qx1 qx1Var3 = chatActivityEnterView.H3;
                b2.K = qx1Var3 != null ? qx1Var3.h7() : null;
                b2.Q = chatActivityEnterView.G8;
                xoa.B(chatActivityEnterView.U).q0(b2);
                chatActivityEnterView.setFieldText("");
                chatActivityEnterView.q0.c();
                wz1 wz1Var = chatActivityEnterView.N0;
                chatActivityEnterView.G8 = 0L;
                wz1Var.setEffect(0L);
                break;
            case 23:
                ((r12) obj2).M((gk3) obj, z, i, i2);
                break;
            default:
                na2 na2Var = (na2) obj2;
                View view = (View) obj;
                if (z) {
                    na2Var.n0 = i;
                    na2Var.m0 = 0;
                    if (!(view instanceof ymd)) {
                        na2Var.N.g(na2Var.X0);
                        break;
                    } else {
                        na2Var.j0((ymd) view, true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // sp3
    public final boolean I() {
        return false;
    }

    @Override // zv5
    public final boolean a(MotionEvent motionEvent, oc5 oc5Var) {
        Location location;
        z72 z72Var = (z72) this.b;
        bqd bqdVar = (bqd) this.c;
        ImageView imageView = z72Var.M;
        Property property = View.TRANSLATION_Y;
        ImageView imageView2 = z72Var.m0;
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            z72Var.s0();
        }
        if (motionEvent.getAction() == 0) {
            AnimatorSet animatorSet = z72Var.v0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            z72Var.v0 = animatorSet2;
            animatorSet2.setDuration(200L);
            z72Var.v0.playTogether(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, z72Var.E0 - an.M(10.0f)));
            z72Var.v0.start();
        } else if (motionEvent.getAction() == 1) {
            AnimatorSet animatorSet3 = z72Var.v0;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            z72Var.e0 = 0.0f;
            AnimatorSet animatorSet4 = new AnimatorSet();
            z72Var.v0 = animatorSet4;
            animatorSet4.setDuration(200L);
            z72Var.v0.playTogether(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, z72Var.E0));
            z72Var.v0.start();
        }
        if (motionEvent.getAction() == 2) {
            if (!z72Var.G0) {
                int i = fqd.dj;
                hrd.s(imageView, i, bqdVar, PorterDuff.Mode.MULTIPLY);
                imageView.setTag(Integer.valueOf(i));
                z72Var.G0 = true;
            }
            lc5 lc5Var = z72Var.b0;
            if (lc5Var != null && (location = z72Var.D0) != null) {
                location.setLatitude(((aw5) lc5Var.d().b).a);
                z72Var.D0.setLongitude(((aw5) z72Var.b0.d().b).b);
            }
            z72Var.i0.L(z72Var.D0);
        }
        return oc5Var.a(motionEvent).booleanValue();
    }

    @Override // ip7
    public final boolean b(TLRPC.TL_error tL_error) {
        ((qx1) this.b).a9((Context) this.c, tL_error);
        return false;
    }

    @Override // tn8
    public final void c(un8 un8Var) {
        TLRPC.Chat chat;
        f92 f92Var = (f92) this.b;
        un8 un8Var2 = (un8) this.c;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f92Var.y;
        boolean z = chatAttachAlertPhotoLayout.K0;
        s42 s42Var = chatAttachAlertPhotoLayout.d;
        if (z) {
            byte b = s42Var.c2;
            e eVar = s42Var.n1;
            if (b != 0 || s42Var.L0) {
                return;
            }
            int intValue = ((Integer) un8Var.getTag()).intValue();
            f17 photoEntry = un8Var.getPhotoEntry();
            if (chatAttachAlertPhotoLayout.o0(photoEntry)) {
                return;
            }
            HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
            if (hashMap.size() + 1 > chatAttachAlertPhotoLayout.E0()) {
                new w51(s42Var.B2, chatAttachAlertPhotoLayout.c).t(an.X2(oo6.G(eVar.getMessagesController().r4.y0.f(), "BusinessRepliesToastLimit", new Object[0])), null).j();
                return;
            }
            boolean containsKey = hashMap.containsKey(Integer.valueOf(photoEntry.C));
            boolean z2 = !containsKey;
            if (!containsKey && s42Var.Z2 >= 0 && hashMap.size() >= s42Var.Z2) {
                if (!s42Var.a3 || !(eVar instanceof qx1) || (chat = ((qx1) eVar).e) == null || xg2.N(chat) || !chat.slowmode_enabled || chatAttachAlertPhotoLayout.d0 == 2) {
                    return;
                }
                dl.L(chatAttachAlertPhotoLayout.getContext(), oo6.M0(2131744837, null), oo6.M0(2131744830, null), null, null, chatAttachAlertPhotoLayout.c).o();
                if (chatAttachAlertPhotoLayout.d0 == 1) {
                    chatAttachAlertPhotoLayout.d0 = (byte) 2;
                    return;
                }
                return;
            }
            int size = !containsKey ? ChatAttachAlertPhotoLayout.W1.size() : -1;
            if ((eVar instanceof qx1) && s42Var.a3) {
                un8Var.e(size, z2, true);
            } else {
                un8Var.e(-1, z2, true);
            }
            chatAttachAlertPhotoLayout.f0(photoEntry, intValue);
            f92 f92Var2 = chatAttachAlertPhotoLayout.P;
            if (f92Var == f92Var2) {
                f92 f92Var3 = chatAttachAlertPhotoLayout.V;
                if (f92Var3.d && chatAttachAlertPhotoLayout.o1 == chatAttachAlertPhotoLayout.p1) {
                    intValue++;
                }
                if (f92Var3.f && intValue >= chatAttachAlertPhotoLayout.a1) {
                    intValue++;
                }
                f92Var3.g(intValue);
            } else {
                f92Var2.g(intValue);
            }
            s42Var.m1(containsKey ? 2 : 1);
            un8Var2.setHasSpoiler(photoEntry.M);
            un8Var2.setHighQuality(photoEntry.c());
            un8Var2.j(photoEntry.N, hashMap.size() > 1);
        }
    }

    @Override // pq9
    public final void call() {
        IStartCarApp iStartCarApp = (IStartCarApp) this.b;
        Intent intent = (Intent) this.c;
        int i = CarAppNotificationBroadcastReceiver.a;
        iStartCarApp.startCarApp(intent);
    }

    @Override // z42
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        ege egeVar = (ege) this.b;
        y61 y61Var = (y61) this.c;
        if (!arrayList.isEmpty()) {
            egeVar.a(new dx8((hh7) arrayList.get(0)));
        }
        y61Var.V(true);
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        return ((kj1) this.b).Q0((Context) this.c, view, i);
    }

    @Override // tm9
    public final void f() {
        qx1 qx1Var = (qx1) this.b;
        ((da5) this.c).g();
        qx1Var.Y7();
    }

    @Override // age
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        z61 z61Var = (z61) this.b;
        View view = (View) this.c;
        z61Var.x = false;
        an.r(z61Var.e);
        u61 u61Var = z61Var.n;
        z61Var.y = document;
        u61Var.setSticker(document);
        ((ymd) view).setValueSticker(document);
        z61Var.o0(true);
    }

    @Override // oe0
    public final void h(we0 we0Var) {
        mi1 mi1Var = (mi1) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        int ordinal = we0Var.ordinal();
        if (ordinal == 0) {
            mi1Var.a(user);
            return;
        }
        if (ordinal == 3) {
            qi1 qi1Var = mi1Var.a;
            if (user != null) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                e eVar = qi1Var.n;
                if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                    eVar.presentFragment(new qx1(bundle));
                }
            }
        }
    }

    @Override // dk9
    public final void i(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        hs1 hs1Var = (hs1) this.b;
        hh7 hh7Var = (hh7) this.c;
        qx1 qx1Var = hs1Var.p;
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("report_reaction_message_id", hh7Var.i1());
        bundle.putLong("report_reaction_from_dialog_id", qx1Var.q6);
        qx1Var.presentFragment(new ProfileActivity(bundle, null));
        qx1Var.T5(true);
    }

    @Override // u9
    public final void j(Object obj) {
        CarAppPermissionActivity carAppPermissionActivity = (CarAppPermissionActivity) this.b;
        IOnRequestPermissionsListener iOnRequestPermissionsListener = (IOnRequestPermissionsListener) this.c;
        int i = CarAppPermissionActivity.N;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            Boolean bool = (Boolean) entry.getValue();
            if (bool == null || !bool.booleanValue()) {
                arrayList2.add((String) entry.getKey());
            } else {
                arrayList.add((String) entry.getKey());
            }
        }
        try {
            iOnRequestPermissionsListener.onRequestPermissionsResult((String[]) arrayList.toArray(new String[0]), (String[]) arrayList2.toArray(new String[0]));
        } catch (RemoteException e) {
            Log.e("CarApp", "CarAppService dead when accepting/rejecting permissions", e);
        }
        carAppPermissionActivity.finish();
    }

    @Override // wb6
    public final void n(Exception exc) {
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.b;
        AtomicReference atomicReference = (AtomicReference) this.c;
        lk4.d("mlkit: failed to detect language in message");
        atomicBoolean.set(false);
        if (atomicReference.get() != null) {
            ((Runnable) atomicReference.get()).run();
            atomicReference.set(null);
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ((g71) obj2).n0((TL_account.TL_businessChatLink) obj);
                break;
            case 6:
                f31.q(((ti1) obj2).getParentActivity(), (String) obj, true);
                break;
            case 9:
                ((kj1) obj2).O0((c1c) obj);
                break;
            default:
                ((el1) obj2).m0((TLRPC.Chat) obj);
                break;
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        ox1 ox1Var = (ox1) this.b;
        lu7 lu7Var = (lu7) this.c;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = (Bitmap) pair.second;
            a64 a64Var = ox1Var.f;
            if (a64Var == null || longValue != a64Var.i(ox1Var.j ? 1 : 0) || bitmap == null) {
                return;
            }
            lu7Var.I = bitmap;
            lu7Var.i();
        }
    }

    @Override // ds7
    public final void p(boolean z) {
        ht1 ht1Var = (ht1) this.b;
        long j = ((TLRPC.User) this.c).id;
        qx1 qx1Var = ht1Var.b;
        long j2 = qx1Var.w4;
        if (j != j2) {
            return;
        }
        qx1Var.Sa(j2, false);
    }

    @Override // org.telegram.tgnet.RequestDelegateTimestamp
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error, long j) {
        String str;
        g21 g21Var;
        g21 g21Var2;
        b31 b31Var = (b31) this.b;
        h21 h21Var = (h21) this.c;
        byte b = 0;
        if (tLObject instanceof TLRPC.TL_upload_file) {
            TLRPC.TL_upload_file tL_upload_file = (TLRPC.TL_upload_file) tLObject;
            NativeByteBuffer nativeByteBuffer = tL_upload_file.bytes;
            int limit = nativeByteBuffer != null ? nativeByteBuffer.limit() : 0;
            byte[] bArr = new byte[limit];
            if (limit > 0) {
                tL_upload_file.bytes.position(0);
                tL_upload_file.bytes.readBytes(bArr, false);
            }
            g21Var2 = new g21(j, bArr, 0, limit);
        } else {
            if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                g21Var = new g21(j, null, 1, 0);
            } else {
                if (tL_error == null || (str = tL_error.text) == null) {
                    str = "";
                }
                if (str.startsWith("FLOOD_WAIT") || "TIME_TOO_BIG".equals(str)) {
                    g21Var = new g21(j, null, 1, 0);
                } else if ("GROUPCALL_JOIN_MISSING".equals(str)) {
                    g21Var2 = new g21(0L, null, 3, 0);
                } else {
                    g21Var = new g21(j, null, 2, 0);
                }
            }
            g21Var2 = g21Var;
        }
        b31Var.e.execute(new a31(h21Var, g21Var2, b));
    }

    @Override // sp3
    public final boolean s(yp3 yp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, h2e h2eVar) {
        z81 z81Var = (z81) this.b;
        yp3 yp3Var2 = (yp3) this.c;
        ArrayList arrayList2 = z81Var.c;
        yp3Var2.finishFragment();
        q81 q81Var = null;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean z3 = true;
            if (i4 >= arrayList.size()) {
                break;
            }
            int i5 = 0;
            while (true) {
                if (i5 >= z81Var.d.size()) {
                    z3 = false;
                    break;
                }
                if (((q81) z81Var.d.get(i5)).a == ((ls7) arrayList.get(i4)).a) {
                    q81Var = (q81) z81Var.d.get(i5);
                    break;
                }
                i5++;
            }
            if (!z3) {
                int i6 = z81Var.getMessagesController().n4.c(z81Var.e) == 2 ? 3 : 2;
                ArrayList arrayList3 = z81Var.d;
                q81 q81Var2 = new q81(((ls7) arrayList.get(i4)).a, i6);
                arrayList3.add(q81Var2);
                q81Var = q81Var2;
            }
            i4++;
        }
        z81Var.getMessagesController().n4.h(z81Var.e, z81Var.d);
        z81Var.h0();
        if (q81Var != null) {
            int i7 = 0;
            while (true) {
                if (i7 < arrayList2.size()) {
                    if (((y81) arrayList2.get(i7)).c != null && ((y81) arrayList2.get(i7)).c.a == q81Var.a) {
                        i3 = i7;
                        break;
                    }
                    i7++;
                } else {
                    break;
                }
            }
            z81Var.b.B0(i3);
            an.i3(new a31(z81Var, q81Var, (byte) 6), 150L);
        }
        return true;
    }

    @Override // sp3
    public final boolean w(yp3 yp3Var) {
        return false;
    }

    @Override // rz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        k92 k92Var = (k92) this.b;
        f17 f17Var = (f17) this.c;
        if (z && !z2 && f17Var.M && k92Var.d.m() == null) {
            if (k92Var.d.m() != null && !k92Var.d.m().isRecycled()) {
                k92Var.d.m().recycle();
                k92Var.d.f0(null);
            }
            k92Var.d.e0(Utilities.D(imageReceiver.m(), false));
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ z21(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }

    @Override // rz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // rz5
    public final void N(int i, Drawable drawable) {
    }
}
