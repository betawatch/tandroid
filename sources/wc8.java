// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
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
import java.util.HashMap;
import java.util.HashSet;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpReceiver;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wc8 implements yc8, OnFailureListener, ed, gj, bx4, sk3, jya, thc, CameraView.CameraViewDelegate, Continuation, jb9, dv3, un9, fm7, xz0, NativeLifecycleLock.NativePointerRunnable, vw9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wc8(em8 em8Var, TLRPC.TL_messageMediaPoll tL_messageMediaPoll, ArrayList arrayList) {
        this.a = (byte) 7;
        this.b = em8Var;
        this.c = tL_messageMediaPoll;
    }

    @Override // sk3
    public final boolean F() {
        return false;
    }

    @Override // fm7
    public final void a(Canvas canvas) {
        up9 up9Var = (up9) this.b;
        View view = (View) this.c;
        aq9 aq9Var = up9Var.Z;
        AtomicReference atomicReference = aq9Var.E;
        StaticLayout staticLayout = aq9Var.b;
        ArrayList arrayList = aq9Var.x;
        mua.h(view, false, -1, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        gm.drawAnimatedEmojis(canvas, aq9Var.b, aq9Var.F, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override // vw9
    public final Object apply(Object obj) {
        xw9 xw9Var = (xw9) this.b;
        db0 db0Var = (db0) this.c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ca0 ca0Var = xw9Var.d;
        ArrayList d = xw9Var.d(sQLiteDatabase, db0Var, ca0Var.b);
        for (hr8 hr8Var : hr8.values()) {
            if (hr8Var != db0Var.c) {
                int size = ca0Var.b - d.size();
                if (size <= 0) {
                    break;
                }
                d.addAll(xw9Var.d(sQLiteDatabase, db0Var.b(hr8Var), size));
            }
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < d.size(); i++) {
            sb.append(((qa0) d.get(i)).a);
            if (i < d.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor query = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
        while (query.moveToNext()) {
            try {
                long j = query.getLong(0);
                Set set = (Set) hashMap.get(Long.valueOf(j));
                if (set == null) {
                    set = new HashSet();
                    hashMap.put(Long.valueOf(j), set);
                }
                set.add(new ww9(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = d.listIterator();
        while (listIterator.hasNext()) {
            qa0 qa0Var = (qa0) listIterator.next();
            long j2 = qa0Var.a;
            if (hashMap.containsKey(Long.valueOf(j2))) {
                aa0 c = qa0Var.c.c();
                for (ww9 ww9Var : (Set) hashMap.get(Long.valueOf(j2))) {
                    c.a(ww9Var.a, ww9Var.b);
                }
                listIterator.set(new qa0(j2, qa0Var.b, c.b()));
            }
        }
        return d;
    }

    @Override // jya
    public final void b(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        ty8 ty8Var = (ty8) this.b;
        ty8Var.e.l.remove((TL_stars.SavedStarGift) this.c);
        ty8Var.f(true);
        int i = ty8Var.b;
        long e = dgc.h(i).e();
        cla claVar = ty8Var.a;
        if (j == e) {
            p31 b0 = p31.b0(claVar.a);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = ue6.M0(2131752860, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            h31 O = b0.O(document, M0, ue6.a0(null, null, 2131752861, rw6.m(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
        } else {
            h31 O2 = p31.b0(claVar.a).O(tL_starGiftUnique.getDocument(), ue6.M0(2131752858, null), ue6.a0(null, null, 2131752859, bh3.r(i, j)));
            O2.s = false;
            O2.j();
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.w0.c(true);
        }
    }

    public final File c() {
        byte b = this.a;
        Object obj = this.c;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        switch (b) {
            case 2:
                Drawable[] drawableArr = PhotoViewer.e9;
                ud4.H(photoViewer.U);
                return ud4.L((TLObject) obj, null, true, true);
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                ud4.H(photoViewer.U);
                return ud4.O((TLRPC.Message) obj, false, true);
        }
    }

    @Override // xz0
    public final void cancel() {
        mw9 mw9Var = (mw9) this.b;
        mw9Var.b.removeCallbacks((fw9) this.c);
    }

    @Override // thc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        wy8 wy8Var = (wy8) this.b;
        o51 o51Var = (o51) this.c;
        View view = (View) obj2;
        long j = ((TL_stars.SavedStarGift) ((hdc) obj).H).gift.id;
        if (wy8Var.h1 == j) {
            wy8Var.h1 = 0L;
            j = 0;
        } else {
            wy8Var.h1 = j;
        }
        o51Var.setEnabled(j != 0);
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof x78) {
                    x78 x78Var = (x78) childAt;
                    x78Var.b(wy8Var.h1 == x78Var.getGiftId(), true);
                }
            }
        }
    }

    @Override // jb9
    public final boolean f0(View view) {
        return false;
    }

    @Override // jb9
    public final void h(float f, float f2, int i, View view) {
        TL_stars.SavedStarGift savedStarGift;
        hi9 hi9Var = (hi9) this.b;
        gi9 gi9Var = (gi9) this.c;
        hdc G = hi9Var.Z1.G(i - 1);
        if (G != null) {
            Object obj = G.H;
            if (obj instanceof TL_stars.StarGift) {
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                boolean z = G.s;
                if (!TextUtils.isEmpty(starGift.gift_address) && hi9Var.Y1 && !fg7.s1(hi9Var.a).l4.y.f) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hi9Var.H0, hi9Var.getContext());
                    alertDialog$Builder.a.S = ue6.M0(2131749730, null);
                    alertDialog$Builder.a.U = ue6.M0(2131749731, null);
                    m00.u(null, 2131747545, alertDialog$Builder, null);
                    return;
                }
                if (!z) {
                    ArrayList arrayList = gi9Var.b.l;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            savedStarGift = null;
                            break;
                        }
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        savedStarGift = (TL_stars.SavedStarGift) obj2;
                        if (savedStarGift.gift == starGift) {
                            break;
                        }
                    }
                    if (savedStarGift != null && savedStarGift.can_craft_at > 0 && savedStarGift.can_craft_at > ConnectionsManager.getInstance(hi9Var.a).getCurrentTime()) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(hi9Var.getContext());
                        alertDialog$Builder2.a.S = ue6.M0(2131749693, null);
                        alertDialog$Builder2.a.U = gl.T2(ue6.a0(null, null, 2131749694, ue6.x(savedStarGift.can_craft_at, true)));
                        m00.u(null, 2131747545, alertDialog$Builder2, null);
                        return;
                    }
                } else if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) G.H;
                    hd hdVar = new hd(3, null, hi9Var.getContext());
                    hdVar.q(400L);
                    long e = dgc.h(hi9Var.a).e();
                    oj ojVar = tL_starGiftUnique.resale_ton_only ? oj.b : oj.a;
                    j2b.u(hi9Var.a, ojVar).E(tL_starGiftUnique, e, null, true, new q78(hi9Var, hdVar, ojVar, tL_starGiftUnique, e));
                    return;
                }
                hi9Var.W1.a(starGift);
                hi9Var.dismiss();
            }
        }
    }

    @Override // bx4
    public final Object j(Object obj) {
        iq8 iq8Var = (iq8) this.b;
        hq8 hq8Var = (hq8) this.c;
        PremiumPreviewFragment premiumPreviewFragment = iq8Var.d.n;
        premiumPreviewFragment.o0.d(0, 0.0f, 0, hq8Var.getMeasuredWidth(), -hq8Var.getTier().h, premiumPreviewFragment.P);
        return premiumPreviewFragment.o0.f;
    }

    @Override // yc8
    public final void k(int i, int i2) {
        xc8 xc8Var = (xc8) this.b;
        yc8 yc8Var = (yc8) this.c;
        f87 f87Var = xc8Var.e;
        yc8Var.k(i, i2);
        TextView textView = xc8Var.b;
        if (i2 > 0) {
            textView.setText("+" + i2);
        } else {
            textView.setText(String.valueOf(i2));
        }
        if (textView.getTag() != null) {
            gl.r(f87Var);
            gl.e3(f87Var, 1000L);
            return;
        }
        AnimatorSet animatorSet = xc8Var.d;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        textView.setTag(1);
        AnimatorSet animatorSet2 = new AnimatorSet();
        xc8Var.d = animatorSet2;
        Property property = View.ALPHA;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f), ObjectAnimator.ofFloat(xc8Var.a, (Property<TextView, Float>) property, 0.0f));
        xc8Var.d.setDuration(250L);
        xc8Var.d.setInterpolator(new DecelerateInterpolator());
        xc8Var.d.addListener(new ua8(xc8Var, (byte) 3));
        xc8Var.d.start();
    }

    @Override // org.telegram.messenger.camera.CameraView.CameraViewDelegate
    public final void onCameraInit() {
        d49 d49Var = (d49) this.b;
        ((CameraView) this.c).animate().alpha(1.0f).setDuration(180L).start();
        if (d49Var.W || d49Var.i0 || d49Var.m0) {
            return;
        }
        d49Var.i0 = true;
        d49Var.h0.postDelayed(d49Var.z0, 150L);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ge8 ge8Var = (ge8) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        ge8Var.D0 = false;
        zd4.g(exc, true);
        if (Build.VERSION.SDK_INT >= 24 && (exc instanceof wj7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && ge8Var.isAttachedToWindow()) {
            gl.e3(new n68(ge8Var, bitmap, (byte) 7), 2000L);
        } else {
            ge8Var.E0 = true;
        }
    }

    @Override // dv3
    public final void p() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 22:
                ((dk9) obj2).i();
                ((ck9) obj).j2();
                break;
            default:
                rq9 rq9Var = (rq9) obj2;
                uq9 uq9Var = (uq9) obj;
                TL_iv.pageTableCell pagetablecell = uq9Var.b;
                if (pagetablecell != null) {
                    eob.d(pagetablecell, uq9Var.a.getText());
                }
                qm9 qm9Var = rq9Var.F;
                if (qm9Var != null && rq9Var.a != null) {
                    qm9Var.a.c4();
                    break;
                }
                break;
        }
    }

    @Override // sk3
    public final boolean q(yk3 yk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, y4c y4cVar) {
        oq8 oq8Var = (oq8) this.b;
        String str = (String) this.c;
        oq8Var.getClass();
        long j = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            j = ((ui7) arrayList.get(i3)).a;
            oq8Var.n1.getSendMessagesHelper().q0(mca.b(str, j, null, null, null, true, null, null, null, true, 0, 0, null, false));
        }
        yk3Var.finishFragment();
        jn0.h(j);
        return true;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        ArrayList arrayList;
        TLRPC.EncryptedChat encryptedChat;
        int i2;
        byte b = this.a;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                PhotoViewer photoViewer = ((sf8) obj2).b;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.j2((ArrayList) obj);
                break;
            case 5:
                boolean[] zArr = (boolean[]) obj;
                PhotoViewer photoViewer2 = ((sf8) obj2).b;
                rh8 rh8Var = photoViewer2.d;
                ArrayList arrayList2 = photoViewer2.Z6;
                ArrayList arrayList3 = photoViewer2.c7;
                ArrayList arrayList4 = photoViewer2.X6;
                ArrayList arrayList5 = photoViewer2.d7;
                ArrayList arrayList6 = photoViewer2.e7;
                if (!rh8Var.N()) {
                    photoViewer2.A(false, false);
                    break;
                } else if (!arrayList4.isEmpty()) {
                    int i4 = photoViewer2.O4;
                    if (i4 >= 0 && i4 < arrayList4.size()) {
                        z77 z77Var = (z77) arrayList4.get(photoViewer2.O4);
                        if (z77Var.p4()) {
                            photoViewer2.A(false, false);
                            ArrayList arrayList7 = new ArrayList();
                            int i5 = photoViewer2.w;
                            if (i5 != 0) {
                                arrayList7.add(Integer.valueOf(i5));
                            } else {
                                arrayList7.add(Integer.valueOf(z77Var.e1()));
                            }
                            if (!bh3.B(z77.B0(z77Var.k)) || z77Var.k.random_id == 0) {
                                arrayList = null;
                                encryptedChat = null;
                            } else {
                                ArrayList arrayList8 = new ArrayList();
                                arrayList8.add(Long.valueOf(z77Var.k.random_id));
                                arrayList = arrayList8;
                                encryptedChat = fg7.s1(photoViewer2.U).a1(Integer.valueOf((int) (z77.B0(z77Var.k) & 4294967295L)));
                            }
                            fg7 s1 = fg7.s1(photoViewer2.U);
                            long B0 = z77.B0(z77Var.k);
                            int I1 = z77.I1(z77Var.k);
                            boolean z = zArr[0];
                            if (z77Var.r1) {
                                i2 = 1;
                            } else {
                                if (z77.c5(z77Var.k)) {
                                    i3 = 9;
                                } else if (z77.a4(z77Var.k)) {
                                    i3 = 5;
                                }
                                i2 = i3;
                            }
                            s1.X(arrayList7, arrayList, encryptedChat, B0, I1, z, i2);
                            break;
                        }
                    }
                } else if (!arrayList6.isEmpty()) {
                    int i6 = photoViewer2.O4;
                    if (i6 >= 0 && i6 < arrayList6.size()) {
                        TLRPC.Message message = (TLRPC.Message) arrayList3.get(photoViewer2.O4);
                        if (message != null) {
                            ArrayList arrayList9 = new ArrayList();
                            arrayList9.add(Integer.valueOf(message.id));
                            fg7.s1(photoViewer2.U).X(arrayList9, null, null, z77.B0(message), message.quick_reply_shortcut_id, true, 0);
                            or7.f(photoViewer2.U).k(40, new Object[0]);
                        }
                        if (!photoViewer2.L0()) {
                            TLRPC.Photo photo = (TLRPC.Photo) arrayList6.get(photoViewer2.O4);
                            if (photo != null) {
                                TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                                tL_inputPhoto.id = photo.id;
                                tL_inputPhoto.access_hash = photo.access_hash;
                                byte[] bArr = photo.file_reference;
                                tL_inputPhoto.file_reference = bArr;
                                if (bArr == null) {
                                    tL_inputPhoto.file_reference = new byte[0];
                                }
                                if (photoViewer2.y5 > 0) {
                                    fg7.s1(photoViewer2.U).j0(tL_inputPhoto);
                                }
                                vi7 a0 = vi7.a0(photoViewer2.U);
                                a0.a.c(new mh7(a0, photoViewer2.y5, photo.id, (byte) 0));
                                arrayList2.remove(photoViewer2.O4);
                                photoViewer2.b7.remove(photoViewer2.O4);
                                photoViewer2.a7.remove(photoViewer2.O4);
                                arrayList3.remove(photoViewer2.O4);
                                arrayList6.remove(photoViewer2.O4);
                                if (arrayList2.isEmpty()) {
                                    photoViewer2.A(false, false);
                                } else {
                                    int i7 = photoViewer2.O4;
                                    if (i7 >= arrayList6.size()) {
                                        i7 = arrayList6.size() - 1;
                                    }
                                    photoViewer2.O4 = -1;
                                    photoViewer2.K1(i7);
                                }
                                if (message == null) {
                                    or7.f(photoViewer2.U).k(40, new Object[0]);
                                    break;
                                }
                            }
                        } else {
                            long j = photoViewer2.y5;
                            int i8 = photoViewer2.U;
                            if (j > 0) {
                                fg7.s1(i8).j0(null);
                            } else {
                                fg7.s1(i8).z(-photoViewer2.y5, null, null, null, null, 0.0d, null, null, null, null);
                            }
                            photoViewer2.A(false, false);
                            break;
                        }
                    }
                } else if (!arrayList5.isEmpty() && photoViewer2.d != null) {
                    arrayList5.remove(photoViewer2.O4);
                    photoViewer2.d.A(photoViewer2.O4);
                    if (!arrayList5.isEmpty()) {
                        int i9 = photoViewer2.O4;
                        if (i9 >= arrayList5.size()) {
                            i9 = arrayList5.size() - 1;
                        }
                        photoViewer2.O4 = -1;
                        photoViewer2.K1(i9);
                        break;
                    } else {
                        photoViewer2.A(false, false);
                        break;
                    }
                }
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            default:
                iy8 iy8Var = (iy8) obj2;
                vhc vhcVar = (vhc) obj;
                String obj3 = iy8Var.getText().toString();
                if (obj3.length() > 0 && obj3.length() <= 12) {
                    vhcVar.a(obj3);
                    hdVar.dismiss();
                    break;
                } else {
                    gl.A3(iy8Var);
                    break;
                }
                break;
            case 10:
                ((PrivacyControlActivity) obj2).x0();
                ((SharedPreferences) obj).edit().putBoolean("privacyAlertShowed", true).commit();
                break;
            case 11:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                TLRPC.TL_payments_clearSavedInfo tL_payments_clearSavedInfo = new TLRPC.TL_payments_clearSavedInfo();
                boolean[] zArr2 = privacySettingsActivity.a0;
                tL_payments_clearSavedInfo.credentials = zArr2[1];
                tL_payments_clearSavedInfo.info = zArr2[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new bp7(privacySettingsActivity, (bqb) obj, (byte) 11));
                break;
            case 12:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) obj2).x2((vh2[]) obj);
                break;
            case 13:
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(user);
                ProfileActivity profileActivity = ((vv8) obj2).b;
                RectF rectF2 = ProfileActivity.Z6;
                profileActivity.getContactsController().i(arrayList10, true);
                user.contact = false;
                profileActivity.Z3(false, false);
                break;
        }
    }

    @Override // un9
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 23:
                TL_keyboard.TL_inlineButtonTypeUserProfile tL_inlineButtonTypeUserProfile = new TL_keyboard.TL_inlineButtonTypeUserProfile();
                tL_inlineButtonTypeUserProfile.user_id = j;
                ((fn9) obj2).a((String) obj, tL_inlineButtonTypeUserProfile);
                break;
            default:
                ((RtpReceiver) obj2).lambda$SetObserver$4((RtpReceiver.Observer) obj, j);
                break;
        }
    }

    @Override // sk3
    public final boolean s(yk3 yk3Var) {
        return false;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        jl4 jl4Var = (jl4) this.b;
        String str = (String) this.c;
        synchronized (jl4Var) {
            ((os) jl4Var.c).remove(str);
        }
        return task;
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.c;
        em8 em8Var = (em8) this.b;
        switch (b) {
            case 6:
                mm8 mm8Var = em8Var.a;
                mm8Var.f0.a((TLRPC.TL_messageMediaToDo) obj);
                mm8Var.finishFragment();
                break;
            default:
                mm8 mm8Var2 = em8Var.a;
                mm8Var2.f0.a((TLRPC.TL_messageMediaPoll) obj);
                mm8Var2.finishFragment();
                break;
        }
    }

    public /* synthetic */ wc8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // jb9
    public final void H(View view, float f, float f2) {
    }
}
