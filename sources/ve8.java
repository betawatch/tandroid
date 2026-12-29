// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.webrtc.AudioSource;
import org.webrtc.AudioTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.SdpObserver;
import org.webrtc.VideoSource;
import org.webrtc.VideoTrack;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ve8 implements NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativePointerCallable, gjb, re, oi8, OnFailureListener, ok, g05, um3, g3b, sbf, CameraView.CameraViewDelegate, Continuation, rg9, mx3, rs9, lq7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ve8(sr8 sr8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, ArrayList arrayList) {
        this.a = (byte) 13;
        this.b = sr8Var;
        this.c = tL_messageMediaPoll;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        sr8 sr8Var = (sr8) this.b;
        switch (b) {
            case 12:
                as8 as8Var = sr8Var.a;
                as8Var.i0.a((TLRPC.TL_messageMediaToDo) obj);
                as8Var.finishFragment();
                break;
            default:
                as8 as8Var2 = sr8Var.a;
                as8Var2.i0.a((TLRPC.TL_messageMediaPoll) obj);
                as8Var2.finishFragment();
                break;
        }
    }

    @Override // um3
    public final boolean K() {
        return false;
    }

    @Override // g3b
    public final void a(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        i49 i49Var = (i49) this.b;
        i49Var.e.l.remove((voc) this.c);
        i49Var.g(true);
        int i = i49Var.b;
        long e = t9f.h(i).e();
        eqa eqaVar = i49Var.a;
        if (j == e) {
            v41 b0 = v41.b0(eqaVar.a);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = fj6.M0(2131752830, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            o41 O = b0.O(document, M0, fj6.a0(null, null, 2131752831, zt6.m(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
        } else {
            o41 O2 = v41.b0(eqaVar.a).O(tL_starGiftUnique.getDocument(), fj6.M0(2131752828, null), fj6.a0(null, null, 2131752829, gj3.r(i, j)));
            O2.s = false;
            O2.j();
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.z0.c(true);
        }
    }

    @Override // lq7
    public final void b(Canvas canvas) {
        qu9 qu9Var = (qu9) this.b;
        View view = (View) this.c;
        wu9 wu9Var = qu9Var.c0;
        AtomicReference atomicReference = wu9Var.H;
        StaticLayout staticLayout = wu9Var.b;
        ArrayList arrayList = wu9Var.x;
        kza.g(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        nn.drawAnimatedEmojis(canvas, wu9Var.b, wu9Var.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override // gjb
    public final void c(vjb vjbVar, boolean z, boolean z2, boolean z3, boolean z4, g8c g8cVar, int i, ufb ufbVar, vib vibVar) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 3:
                tg8 tg8Var = (tg8) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                bde bdeVar = new bde();
                bdeVar.peer = mk7.w1(tg8Var.g2).n1(storyItem.dialogId);
                bdeVar.id = storyItem.id;
                bdeVar.flags |= 4;
                bdeVar.privacy_rules = vjbVar.b;
                ConnectionsManager.getInstance(tg8Var.g2).sendRequest(bdeVar, new rv0((Object) tg8Var, (Object) ufbVar, (Object) storyItem, (Object) vjbVar, (byte) 15));
                break;
            default:
                og8 og8Var = (og8) obj2;
                xjb xjbVar = (xjb) obj;
                tg8 tg8Var2 = og8Var.x;
                sg8 sg8Var = tg8Var2.s1;
                TL_stories.StoryItem storyItem2 = sg8Var.a;
                if ((storyItem2 != null && storyItem2.pinned) != z3) {
                    mk7.w1(tg8Var2.g2).S1().r0(tg8Var2.f1, tg8Var2.Z0, z3, null);
                }
                TL_stories.StoryItem storyItem3 = sg8Var.a;
                if (storyItem3 != null) {
                    TLRPC.MessageMedia messageMedia = storyItem3.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        y6c y6cVar = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        vbe vbeVar = new vbe();
                        vbeVar.call = y6cVar;
                        vbeVar.messages_enabled = Boolean.valueOf(z);
                        vbeVar.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(tg8Var2.g2).sendRequest(vbeVar, new se7(og8Var, xjbVar, (byte) 10));
                        break;
                    }
                }
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        AudioTrack lambda$createAudioTrack$7;
        VideoTrack lambda$createVideoTrack$4;
        switch (this.a) {
            case 1:
                lambda$createAudioTrack$7 = PeerConnectionFactory.lambda$createAudioTrack$7((AudioSource) this.b, (String) this.c, j);
                return lambda$createAudioTrack$7;
            default:
                lambda$createVideoTrack$4 = PeerConnectionFactory.lambda$createVideoTrack$4((VideoSource) this.b, (String) this.c, j);
                return lambda$createVideoTrack$4;
        }
    }

    public final File d() {
        byte b = this.a;
        Object obj = this.c;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        switch (b) {
            case 8:
                Drawable[] drawableArr = PhotoViewer.m9;
                pg4.I(photoViewer.X);
                return pg4.M((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.m9;
                pg4.I(photoViewer.X);
                return pg4.P((TLRPC.Message) obj, false, true);
        }
    }

    @Override // rg9
    public final void e(float f, float f2, int i, View view) {
        voc vocVar;
        gn9 gn9Var = (gn9) this.b;
        fn9 fn9Var = (fn9) this.c;
        byte b = 1;
        v6f G = gn9Var.g2.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.StarGift) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                boolean z = G.s;
                if (!TextUtils.isEmpty(starGift.gift_address) && gn9Var.f2 && !mk7.w1(gn9Var.a).r4.z.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gn9Var.K0, gn9Var.getContext());
                    alertDialog$Builder.a.V = fj6.M0(2131749658, null);
                    alertDialog$Builder.a.X = fj6.M0(2131749659, null);
                    h50.v(null, 2131747363, alertDialog$Builder, null);
                    return;
                }
                if (!z) {
                    ArrayList arrayList = fn9Var.c.l;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            vocVar = null;
                            break;
                        }
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        vocVar = (voc) obj2;
                        if (vocVar.gift == starGift) {
                            break;
                        }
                    }
                    if (vocVar != null && vocVar.can_craft_at > 0 && vocVar.can_craft_at > ConnectionsManager.getInstance(gn9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gn9Var.getContext());
                        alertDialog$Builder2.a.V = fj6.M0(2131749618, null);
                        alertDialog$Builder2.a.X = nm.X2(fj6.a0(null, null, 2131749619, fj6.x(vocVar.can_craft_at, true)));
                        h50.v(null, 2131747363, alertDialog$Builder2, null);
                        return;
                    }
                } else if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) G.H;
                    if (!v38.p(tL_starGiftUnique)) {
                        ze zeVar = new ze(3, null, gn9Var.getContext());
                        zeVar.r(400L);
                        long e = t9f.h(gn9Var.a).e();
                        vk vkVar = tL_starGiftUnique.resale_ton_only ? vk.b : vk.a;
                        h7b.u(gn9Var.a, vkVar).E(tL_starGiftUnique, e, null, true, new md8(gn9Var, zeVar, vkVar, tL_starGiftUnique, e));
                        return;
                    }
                    if (gn9Var.Z1) {
                        return;
                    }
                    if (!mk7.w1(gn9Var.a).r4.D0.f) {
                        gn9Var.dismiss();
                        f1b f1bVar = gn9Var.b2;
                        if (f1bVar != null) {
                            f1bVar.run();
                            return;
                        }
                        return;
                    }
                    ze zeVar2 = new ze(3, null, gn9Var.getContext());
                    ubf[] ubfVarArr = new ubf[1];
                    Context context = gn9Var.getContext();
                    int i3 = gn9Var.a;
                    ule uleVar = gn9Var.K0;
                    v38.d(context, i3, tL_starGiftUnique, 0L, null, true, uleVar, new ca5((Object) gn9Var, (Object) zeVar2, (byte) 29), new v41(gn9Var.c, uleVar), new dn9(gn9Var, ubfVarArr, tL_starGiftUnique), new dn9(gn9Var, tL_starGiftUnique, ubfVarArr), new um9(ubfVarArr, b), gn9Var.a2);
                    return;
                }
                gn9Var.c2.a(starGift);
                gn9Var.dismiss();
            }
        }
    }

    @Override // oi8
    public final void f(int i, int i2) {
        ni8 ni8Var = (ni8) this.b;
        oi8 oi8Var = (oi8) this.c;
        hw6 hw6Var = ni8Var.e;
        oi8Var.f(i, i2);
        TextView textView = ni8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() != null) {
            nm.r(hw6Var);
            nm.i3(hw6Var, 1000L);
            return;
        }
        AnimatorSet animatorSet = ni8Var.d;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        textView.setTag(1);
        AnimatorSet animatorSet2 = new AnimatorSet();
        ni8Var.d = animatorSet2;
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(ni8Var.a, (Property<TextView, Float>) property, 0.0f));
        ni8Var.d.setDuration(250L);
        ni8Var.d.setInterpolator(new DecelerateInterpolator());
        ni8Var.d.addListener(new my7(ni8Var, (byte) 13));
        ni8Var.d.start();
    }

    @Override // sbf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        k49 k49Var = (k49) this.b;
        w61 w61Var = (w61) this.c;
        View view = (View) obj2;
        long j = ((voc) ((v6f) obj).H).gift.id;
        if (k49Var.k1 == j) {
            k49Var.k1 = 0L;
            j = 0;
        } else {
            k49Var.k1 = j;
        }
        w61Var.setEnabled(j != 0);
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof td8) {
                    td8 td8Var = (td8) childAt;
                    td8Var.b(k49Var.k1 == td8Var.getGiftId(), true);
                }
            }
        }
    }

    @Override // g05
    public final Object k(Object obj) {
        n82 n82Var = (n82) this.b;
        xv8 xv8Var = (xv8) this.c;
        PremiumPreviewFragment premiumPreviewFragment = ((yv8) n82Var.e).n;
        premiumPreviewFragment.r0.d(0, 0.0f, 0, xv8Var.getMeasuredWidth(), -xv8Var.getTier().h, premiumPreviewFragment.S);
        return premiumPreviewFragment.r0.f;
    }

    @Override // mx3
    public final void l() {
        cp9 cp9Var = (cp9) this.b;
        bp9 bp9Var = (bp9) this.c;
        cp9Var.i();
        bp9Var.U1();
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        t99 t99Var = (t99) this.b;
        ((CameraView) this.c).animate().alpha(1.0f).setDuration(180L).start();
        if (t99Var.c0 || t99Var.l0 || t99Var.p0) {
            return;
        }
        t99Var.l0 = true;
        t99Var.k0.postDelayed(t99Var.C0, 150L);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        wj8 wj8Var = (wj8) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        wj8Var.G0 = false;
        ug4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof eo7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && wj8Var.isAttachedToWindow()) {
            nm.i3(new oc8(wj8Var, bitmap, (byte) 8), 2000L);
        } else {
            wj8Var.H0 = true;
        }
    }

    @Override // rs9
    public final void run(long j) {
        cs9 cs9Var = (cs9) this.b;
        String str = (String) this.c;
        TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
        tL_inlineButtonTypeUserProfile.user_id = j;
        cs9Var.a(str, tL_inlineButtonTypeUserProfile);
    }

    @Override // um3
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        dw8 dw8Var = (dw8) this.b;
        String str = (String) this.c;
        dw8Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((bn7) arrayList.get(i3)).a;
            dw8Var.q1.getSendMessagesHelper().q0(mha.c(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
        }
        an3Var.finishFragment();
        xo0.h(j);
        return true;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ul9 ul9Var = (ul9) this.b;
        String str = (String) this.c;
        synchronized (ul9Var) {
            ((bu) ul9Var.c).remove(str);
        }
        return task;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        ArrayList arrayList;
        TLRPC.EncryptedChat encryptedChat;
        int i2;
        byte b = this.a;
        int i3 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                og8 og8Var = (og8) obj2;
                wg6 wg6Var = ((lmb) obj).E0;
                if (wg6Var == null) {
                    og8Var.x.o0();
                    break;
                } else if (!wg6Var.w) {
                    rae raeVar = new rae();
                    raeVar.call = wg6Var.f;
                    ConnectionsManager.getInstance(wg6Var.e).sendRequest(raeVar, new tg6(wg6Var, (byte) 2));
                    wg6Var.h();
                    break;
                }
                break;
            case 10:
                PhotoViewer photoViewer = ((hl8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.k2((ArrayList) obj);
                break;
            case 11:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((hl8) obj2).b;
                fn8 fn8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.c7;
                ArrayList arrayList3 = photoViewer2.f7;
                ArrayList arrayList4 = photoViewer2.a7;
                ArrayList arrayList5 = photoViewer2.g7;
                ArrayList arrayList6 = photoViewer2.h7;
                if (!fn8Var.N()) {
                    photoViewer2.A(false, false);
                    break;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.R4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        dc7 dc7Var = (dc7) arrayList4.get(photoViewer2.R4);
                        if (dc7Var.D4()) {
                            photoViewer2.A(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(dc7Var.j1()));
                            }
                            if (!gj3.B(dc7.E0(dc7Var.k)) || dc7Var.k.random_id == 0) {
                                arrayList = null;
                                encryptedChat = null;
                            } else {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(dc7Var.k.random_id));
                                arrayList = arrayList8;
                                encryptedChat = mk7.w1(photoViewer2.X).c1(Integer.valueOf((int) (dc7.E0(dc7Var.k) & 4294967295L)));
                            }
                            mk7 w1 = mk7.w1(photoViewer2.X);
                            long E0 = dc7.E0(dc7Var.k);
                            int N1 = dc7.N1(dc7Var.k);
                            boolean z = zArr[0];
                            if (!dc7Var.r1) {
                                if (!dc7.r5(dc7Var.k)) {
                                    if (!dc7.o4(dc7Var.k)) {
                                        i2 = 0;
                                        w1.X(arrayList7, arrayList, encryptedChat, E0, N1, z, i2);
                                        break;
                                    } else {
                                        i3 = 5;
                                    }
                                } else {
                                    i3 = 9;
                                }
                            }
                            i2 = i3;
                            w1.X(arrayList7, arrayList, encryptedChat, E0, N1, z, i2);
                        }
                    }
                } else if (!arrayList6.isEmpty()) {
                    int i6 = photoViewer2.R4;
                    if (i6 >= 0 && i6 < arrayList6.size()) {
                        TLRPC.Message message = (TLRPC.Message) arrayList3.get(photoViewer2.R4);
                        if (message != null) {
                            ArrayList arrayList9 = new ArrayList();
                            arrayList9.add(Integer.valueOf(message.id));
                            mk7.w1(photoViewer2.X).X(arrayList9, null, null, dc7.E0(message), message.quick_reply_shortcut_id, true, 0);
                            ex7.f(photoViewer2.X).k(42, new Object[0]);
                        }
                        if (!photoViewer2.M0()) {
                            TLRPC.Photo photo = (TLRPC.Photo) arrayList6.get(photoViewer2.R4);
                            if (photo != null) {
                                w8c w8cVar = new w8c((byte) 0);
                                w8cVar.id = photo.id;
                                w8cVar.access_hash = photo.access_hash;
                                byte[] bArr = photo.file_reference;
                                w8cVar.file_reference = bArr;
                                if (bArr == null) {
                                    w8cVar.file_reference = new byte[0];
                                }
                                if (photoViewer2.B5 > 0) {
                                    mk7.w1(photoViewer2.X).k0(w8cVar);
                                }
                                cn7 c0 = cn7.c0(photoViewer2.X);
                                c0.a.b(new dl7(c0, photoViewer2.B5, photo.id, (byte) 0));
                                arrayList2.remove(photoViewer2.R4);
                                photoViewer2.e7.remove(photoViewer2.R4);
                                photoViewer2.d7.remove(photoViewer2.R4);
                                arrayList3.remove(photoViewer2.R4);
                                arrayList6.remove(photoViewer2.R4);
                                if (arrayList2.isEmpty()) {
                                    photoViewer2.A(false, false);
                                } else {
                                    int i7 = photoViewer2.R4;
                                    if (i7 >= arrayList6.size()) {
                                        i7 = arrayList6.size() - 1;
                                    }
                                    photoViewer2.R4 = -1;
                                    photoViewer2.L1(i7);
                                }
                                if (message == null) {
                                    ex7.f(photoViewer2.X).k(42, new Object[0]);
                                    break;
                                }
                            }
                        } else {
                            long j = photoViewer2.B5;
                            int i8 = photoViewer2.X;
                            if (j > 0) {
                                mk7.w1(i8).k0(null);
                            } else {
                                mk7.w1(i8).z(-photoViewer2.B5, null, null, null, null, 0.0d, null, null, null, null);
                            }
                            photoViewer2.A(false, false);
                            break;
                        }
                    }
                } else if (!arrayList5.isEmpty() && photoViewer2.d != null) {
                    arrayList5.remove(photoViewer2.R4);
                    photoViewer2.d.A(photoViewer2.R4);
                    if (!arrayList5.isEmpty()) {
                        int i9 = photoViewer2.R4;
                        if (i9 >= arrayList5.size()) {
                            i9 = arrayList5.size() - 1;
                        }
                        photoViewer2.R4 = -1;
                        photoViewer2.L1(i9);
                        break;
                    } else {
                        photoViewer2.A(false, false);
                        break;
                    }
                }
                break;
            case 16:
                ((PrivacyControlActivity) obj2).F0();
                ((SharedPreferences) obj).edit().putBoolean("privacyAlertShowed", true).commit();
                break;
            case 17:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                u7e u7eVar = new u7e();
                boolean[] zArr2 = privacySettingsActivity.d0;
                u7eVar.credentials = zArr2[1];
                u7eVar.info = zArr2[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(u7eVar, new se7(privacySettingsActivity, (tie) obj, (byte) 14));
                break;
            case 18:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) obj2).T2((oi2[]) obj);
                break;
            default:
                k2d k2dVar = (k2d) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(k2dVar);
                ProfileActivity profileActivity = ((h19) obj2).b;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getContactsController().i(arrayList10, true);
                k2dVar.contact = false;
                profileActivity.w4(false, false);
                break;
        }
    }

    @Override // um3
    public final boolean w(an3 an3Var) {
        return false;
    }

    @Override // rg9
    public final boolean z(View view) {
        return false;
    }

    public /* synthetic */ ve8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeRunnable
    public final void run() {
        ((PeerConnection) this.b).lambda$setLocalDescription$6((SdpObserver) this.c);
    }

    @Override // rg9
    public final void r(View view, float f, float f2) {
    }
}
