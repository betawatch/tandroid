// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.util.Base64;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ViewSwitcher;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wt1 implements gb2 {
    public final /* synthetic */ ku1 a;

    public wt1(ku1 ku1Var) {
        this.a = ku1Var;
    }

    @Override // gb2
    public final void A(nb2 nb2Var, zdc zdcVar) {
        nq1 nq1Var;
        int i;
        ff7 ff7Var;
        n57 messageObject = nb2Var.getMessageObject();
        byte b = 1;
        if (!(zdcVar instanceof bec)) {
            a9c a9cVar = messageObject.k;
            fec fecVar = a9cVar.media;
            if (fecVar instanceof yec) {
                yec yecVar = (yec) fecVar;
                ArrayList arrayList = new ArrayList();
                int i2 = -1;
                for (int i3 = 0; i3 < yecVar.extended_media.size(); i3++) {
                    zdc zdcVar2 = yecVar.extended_media.get(i3);
                    if (zdcVar2 instanceof aec) {
                        aec aecVar = (aec) zdcVar2;
                        if (aecVar == zdcVar) {
                            i2 = arrayList.size();
                        }
                        lgc V5 = ku1.V5(a9cVar);
                        if (!TextUtils.isEmpty(aecVar.attachPath)) {
                            V5.attachPath = aecVar.attachPath;
                        } else if (yecVar.extended_media.size() == 1) {
                            V5.attachPath = a9cVar.attachPath;
                        }
                        V5.media = aecVar.media;
                        V5.noforwards = true;
                        arrayList.add(new n57(messageObject.K1, V5, false, true));
                    }
                }
                if (i2 <= -1 || arrayList.isEmpty()) {
                    return;
                }
                PhotoViewer s0 = PhotoViewer.s0();
                ku1 ku1Var = this.a;
                s0.U1(null, ku1Var, ku1Var.Na);
                PhotoViewer.s0().o1(arrayList, i2, this.a.a(), 0L, 0L, this.a.qb);
                return;
            }
            return;
        }
        ku1 ku1Var2 = this.a;
        o11 o11Var = ku1Var2.Kc;
        if (o11Var != null) {
            o11Var.a(true);
            ku1Var2.Kc = null;
        }
        if (nb2Var.getMessageObject() == null) {
            ku1Var2.Kc = null;
            nq1Var = null;
        } else {
            nq1Var = new nq1(ku1Var2, nb2Var.getMessageObject().j1(), nb2Var, b);
            ku1Var2.Kc = nq1Var;
        }
        i = ((e) this.a).currentAccount;
        nva v = nva.v(i, false);
        Objects.requireNonNull(nq1Var);
        ko1 ko1Var = new ko1(nq1Var, (byte) 11);
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        ave F = nva.F();
        if (messageObject == null || context == null) {
            ff7Var = null;
        } else {
            long E0 = n57.E0(messageObject.k);
            int j1 = messageObject.j1();
            p0c p0cVar = new p0c();
            p0cVar.peer = rd7.w1(v.a).n1(E0);
            p0cVar.msg_id = j1;
            whe wheVar = new whe();
            JSONObject u = xx0.u(F, false);
            if (u != null) {
                vpb vpbVar = new vpb();
                wheVar.theme_params = vpbVar;
                vpbVar.data = u.toString();
            }
            wheVar.invoice = p0cVar;
            ff7Var = new ff7(v, ConnectionsManager.getInstance(v.a).sendRequest(wheVar, new cv0((Object) v, (Object) messageObject, (Object) p0cVar, (Object) ko1Var, (byte) 22)), (byte) 24);
        }
        if (ff7Var != null) {
            nq1Var.b = ff7Var;
            nq1Var.d();
        }
    }

    @Override // gb2
    public final boolean A0() {
        boolean z;
        ku1 ku1Var = this.a;
        if (ku1Var.m8()) {
            return false;
        }
        z = ((e) ku1Var).inPreviewMode;
        return !z;
    }

    @Override // gb2
    public final void A1(nb2 nb2Var) {
        int i;
        ge2 ge2Var;
        i57 i57Var;
        int i2;
        ku1 ku1Var = this.a;
        s47 s47Var = ku1Var.Ga;
        if (s47Var != null) {
            HashMap hashMap = (HashMap) s47Var.d;
            v29 v29Var = (v29) hashMap.get(s47.c(nb2Var));
            w31 w31Var = null;
            n57 n57Var = v29Var != null ? v29Var.I : null;
            v29 v29Var2 = (v29) ((HashMap) ku1Var.Ga.d).get(s47.c(nb2Var));
            long j = (v29Var2 == null || (i2 = v29Var2.V) == -1) ? 0L : v29Var2.x[i2].d;
            if (n57Var != null && j != 0) {
                Activity parentActivity = ku1Var.getParentActivity();
                i = ((e) ku1Var).currentAccount;
                if (!sk.h(parentActivity, i, j, false)) {
                    ArrayList arrayList = (n57Var.h1() == 0 || (i57Var = (i57) ku1Var.U6.f(n57Var.h1())) == null) ? null : i57Var.d;
                    if (arrayList == null) {
                        arrayList = tm6.u(n57Var);
                    }
                    boolean z = j == yhf.h(yhf.w0).n;
                    long j2 = j;
                    ge2 ge2Var2 = new ge2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        ge2Var2.run();
                        ge2Var = null;
                    } else {
                        ge2Var = ge2Var2;
                    }
                    w31Var = d41.v(ku1Var.getParentActivity(), ku1Var, null, 1, j2, 1, ku1Var.getThemedColor(eve.oj), ku1Var.getThemedColor(eve.qj), 5000, false, ge2Var);
                    w31Var.k = true;
                    w31Var.k(w31Var.e instanceof h31);
                }
            }
            v29 v29Var3 = (v29) hashMap.get(s47.c(nb2Var));
            if (v29Var3 != null) {
                if (w31Var == null) {
                    v29Var3.V = -1;
                    v29Var3.d();
                    return;
                }
                c31 c31Var = w31Var.e;
                if (!(c31Var instanceof e31)) {
                    v29Var3.d();
                    return;
                }
                e31 e31Var = (e31) c31Var;
                v29Var3.a0 = e31Var;
                e31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = v29Var3.a0.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new y(v29Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override // gb2
    public final void A2(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new uj2(str2, str, false), 0, spannableString.length(), 33);
        pm.g(spannableString);
        d41.b0(this.a).i(md6.M0(2131751945, null)).j();
    }

    @Override // gb2
    public final void B0(nb2 nb2Var, jlb jlbVar, int i, float f, float f2, boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        n57 messageObject;
        if (jlbVar == null) {
            return;
        }
        ku1 ku1Var = this.a;
        aVar = ((e) ku1Var).actionBar;
        if (aVar.D() || ku1Var.m8()) {
            ku1Var.cb(nb2Var, f, f2, true);
            return;
        }
        if (z || !jlbVar.signature_profiles || (messageObject = nb2Var.getMessageObject()) == null || n57.E0(messageObject.k) == 1271266957) {
            g(nb2Var, jlbVar, i, z);
        } else {
            ku1Var.Pa(pth.n(messageObject.k.from_id));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[RETURN] */
    @Override // gb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean B2(long j) {
        nlb P0;
        ku1 ku1Var = this.a;
        jlb jlbVar = ku1Var.e;
        if (jlbVar != null && !lc2.V(jlbVar)) {
            rd7 messagesController = ku1Var.getMessagesController();
            long j2 = ku1Var.e.id;
            if (j2 == j) {
                messagesController.getClass();
                return true;
            }
            xj6 xj6Var = (xj6) messagesController.v1.f(j2);
            if (xj6Var == null && (P0 = messagesController.P0(j2)) != null && P0.participants != null) {
                for (int i = 0; i < P0.participants.participants.size(); i++) {
                    qnb qnbVar = P0.participants.participants.get(i);
                    if (qnbVar.user_id == j) {
                        if ((qnbVar instanceof snb) || (qnbVar instanceof unb)) {
                            return true;
                        }
                    }
                }
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) xj6Var.f(j);
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) {
            }
        }
        return false;
    }

    @Override // gb2
    public final void C0(n57 n57Var) {
        if (n57.Z4(n57Var.k)) {
            this.a.Pb(n57Var, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x010b, code lost:
    
        if (r1.noforwards == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0117, code lost:
    
        if (lc2.t0(r1) != false) goto L82;
     */
    @Override // gb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C1(nb2 nb2Var) {
        a9c a9cVar;
        agc agcVar;
        int i;
        cec cecVar;
        int i2;
        a9c a9cVar2;
        int i3;
        ylc ylcVar;
        i57 i57Var;
        int i4;
        ku1 ku1Var = this.a;
        if (ku1Var.getParentActivity() == null) {
            return;
        }
        c8f c8fVar = ku1Var.k2;
        boolean z = true;
        if (c8fVar != null && ku1Var.w4 == 0 && (nb2Var.r6 || nb2Var.s6)) {
            c8fVar.k(nb2Var.getMessageObject().g2(), true);
            return;
        }
        if (ku1Var.getMessagesController().B2()) {
            i4 = ((e) ku1Var).currentAccount;
            kzg.b(i4);
            return;
        }
        pr1 pr1Var = ku1Var.e0;
        if (pr1Var != null) {
            pr1Var.W();
        }
        n57 messageObject = nb2Var.getMessageObject();
        int i5 = ku1Var.k4;
        if (i5 == 2) {
            ku1Var.w9.o(messageObject.j1());
            ku1Var.finishFragment();
            return;
        }
        if (i5 == 3 || ((i5 == 7 && ku1Var.h4 == 2) || !((!hif.B(ku1Var.f) && !hif.D(ku1Var.f)) || (cecVar = messageObject.k.fwd_from) == null || cecVar.saved_from_peer == null))) {
            if (hif.B(ku1Var.f) && (agcVar = (a9cVar = messageObject.k).reply_to) != null && (i = agcVar.reply_to_top_id) != 0) {
                ku1Var.Aa(agcVar.reply_to_peer_id.channel_id, null, i, 0L, -1, a9cVar.fwd_from.saved_from_msg_id, messageObject);
                return;
            } else if (ku1Var.k4 == 7 && ku1Var.h4 == 2) {
                ku1Var.Fa(messageObject);
                return;
            } else {
                ku1Var.Ga(messageObject);
                return;
            }
        }
        ArrayList arrayList = (messageObject.h1() == 0 || (i57Var = (i57) ku1Var.U6.f(messageObject.h1())) == null) ? null : i57Var.d;
        if (arrayList == null) {
            arrayList = tm6.u(messageObject);
        }
        if (ku1Var.getMessagesController().p5()) {
            int i6 = messageObject.K1;
            if (!messageObject.E4() && (((a9cVar2 = messageObject.k) == null || !a9cVar2.noforwards) && (i3 = messageObject.D) != 17 && i3 != 12)) {
                long E0 = n57.E0(a9cVar2);
                jlb O0 = rd7.w1(i6).O0(Long.valueOf(-E0));
                if (O0 == null || !O0.noforwards) {
                    if (E0 >= 0 || !lc2.V(O0)) {
                        cec cecVar2 = messageObject.k.fwd_from;
                        if (cecVar2 != null && (ylcVar = cecVar2.from_id) != null && (cecVar2.flags & 4) != 0) {
                            long n = pth.n(ylcVar);
                            jlb O02 = rd7.w1(i6).O0(Long.valueOf(-n));
                            if (n < 0) {
                                if (O02 != null) {
                                }
                                if (lc2.V(O02)) {
                                }
                            }
                        }
                    }
                    boolean z2 = z;
                    ku1Var.showDialog(new ut1(this, ku1Var.getParentActivity(), ku1Var, arrayList, lc2.T(ku1Var.e), z2, ku1Var.Na, z2, messageObject));
                    Activity parentActivity = ku1Var.getParentActivity();
                    i2 = ((e) ku1Var).classGuid;
                    pm.l3(parentActivity, i2);
                    ku1Var.fragmentView.requestLayout();
                }
            }
        }
        z = false;
        boolean z22 = z;
        ku1Var.showDialog(new ut1(this, ku1Var.getParentActivity(), ku1Var, arrayList, lc2.T(ku1Var.e), z22, ku1Var.Na, z22, messageObject));
        Activity parentActivity2 = ku1Var.getParentActivity();
        i2 = ((e) ku1Var).classGuid;
        pm.l3(parentActivity2, i2);
        ku1Var.fragmentView.requestLayout();
    }

    @Override // gb2
    public final String D(long j) {
        ylc ylcVar;
        String D0;
        ku1 ku1Var = this.a;
        if (!hif.w(ku1Var.f)) {
            jlb jlbVar = ku1Var.e;
            if (jlbVar != null && !lc2.V(jlbVar) && (D0 = ku1Var.getMessagesController().D0(ku1Var.e.id, j)) != null) {
                return D0;
            }
            xvb xvbVar = ku1Var.v4;
            if (xvbVar != null && (ylcVar = xvbVar.from_id) != null && (ylcVar.user_id == j || ylcVar.channel_id == j || ylcVar.chat_id == j)) {
                return md6.M0(2131743373, null);
            }
        }
        return null;
    }

    @Override // gb2
    public final void D2(nb2 nb2Var) {
        n57 messageObject = nb2Var.getMessageObject();
        if (messageObject == null || messageObject.D != 27) {
            return;
        }
        messageObject.o6();
        messageObject.M1 = true;
        nb2Var.P1();
        nb2Var.requestLayout();
        this.a.H0.M(messageObject, false, false);
    }

    @Override // gb2
    public final void E0(String str) {
        ku1 ku1Var = this.a;
        sr1 sr1Var = ku1Var.h1;
        if (sr1Var == null || sr1Var.getVisibility() != 0) {
            qq1 qq1Var = ku1Var.X;
            if ((qq1Var == null || qq1Var.getVisibility() != 0) && ku1Var.e0 != null && str != null && str.length() > 0) {
                ku1Var.e0.setFieldText("@" + str + " ");
                ku1Var.e0.v1();
            }
        }
    }

    @Override // gb2
    public final void E2(nb2 nb2Var, v7c v7cVar) {
        ku1 ku1Var = this.a;
        ku1Var.getSendMessagesHelper().m0(true, nb2Var.getMessageObject(), v7cVar, null, null, ku1Var);
    }

    @Override // gb2
    public final void F0(nb2 nb2Var, int i) {
        boolean z = nb2Var.getMessageObject().k.media instanceof sec;
        ku1 ku1Var = this.a;
        if (z) {
            long j = -((sec) nb2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (ku1Var.q6 != j) {
                ku1Var.presentFragment(ku1.ra(j));
            } else {
                ku1Var.t1.e(false, false);
            }
        }
        if (nb2Var.getMessageObject().k.media instanceof tec) {
            ku1Var.presentFragment(ProfileActivity.m3(((tec) nb2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override // gb2
    public final void F1(nb2 nb2Var, ArrayList arrayList, int i, int i2, int i3) {
        n57 messageObject = nb2Var.getMessageObject();
        if (messageObject != null) {
            int a = b7i.a(messageObject);
            boolean a2 = h3h.a(a, 7);
            ku1 ku1Var = this.a;
            if (a2) {
                d41.b0(ku1Var).Q(R.raw.e_hand_2, 36, b7i.b(a, messageObject)).j();
                return;
            }
            if (i < 0 && !arrayList.isEmpty()) {
                ku1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                nb2Var.W(true);
                return;
            }
            if (ku1Var.getParentActivity() != null) {
                if (ku1Var.G2 == null) {
                    int indexOfChild = ku1Var.q1.indexOfChild(ku1Var.Y);
                    if (indexOfChild == -1) {
                        return;
                    }
                    yh5 D4 = ku1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    ku1Var.G2 = D4;
                    D4.y0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<lb2> pollButtons = nb2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        lb2 lb2Var = pollButtons.get(i4);
                        float y = ((nb2Var.getY() + lb2Var.b) - pm.M(4.0f)) - ku1Var.Y9;
                        ku1Var.J2 = pm.M(13.3f) + lb2Var.a;
                        int h = op1.h(6.0f, lb2Var.b, i3);
                        ku1Var.K2 = h;
                        if (y > 0.0f) {
                            i2 = ku1Var.J2;
                            i3 = h;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        ku1Var.E0.C0(0, (int) f, null);
                        ku1Var.I2 = nb2Var;
                        return;
                    }
                }
                ku1Var.Hc(nb2Var, i, i2, i3);
            }
        }
    }

    @Override // gb2
    public final void F2(nb2 nb2Var, w8d w8dVar, float f, float f2) {
        org.telegram.ui.ActionBar.a aVar;
        ku1 ku1Var = this.a;
        aVar = ((e) ku1Var).actionBar;
        boolean z = true;
        if (aVar.D() || ku1Var.m8()) {
            ku1Var.cb(nb2Var, f, f2, true);
            return;
        }
        if (nb2Var != null && nb2Var.getMessageObject() != null && nb2Var.getMessageObject().E4()) {
            a2(nb2Var, 10);
            return;
        }
        if (!lc2.c0(ku1Var.e) && !ku1Var.u8()) {
            z = false;
        }
        j(w8dVar, z);
    }

    @Override // gb2
    public final void H0(nb2 nb2Var) {
        n57 messageObject = nb2Var.getMessageObject();
        cec cecVar = messageObject.k.fwd_from;
        if (cecVar == null || TextUtils.isEmpty(cecVar.psa_type)) {
            return;
        }
        String N0 = md6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
        if (TextUtils.isEmpty(N0)) {
            N0 = md6.M0(2131746125, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
        n57.d(spannableStringBuilder, false);
        i57 currentMessagesGroup = nb2Var.getCurrentMessagesGroup();
        ku1 ku1Var = this.a;
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.e;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if ((((f57) arrayList.get(i)).l & 1) != 0) {
                    n57 n57Var = (n57) currentMessagesGroup.d.get(i);
                    if (n57Var != messageObject) {
                        int childCount = ku1Var.E0.getChildCount();
                        for (int i2 = 0; i2 < childCount; i2++) {
                            View childAt = ku1Var.E0.getChildAt(i2);
                            if (childAt instanceof nb2) {
                                nb2 nb2Var2 = (nb2) childAt;
                                if (n57Var.U(nb2Var2.getMessageObject())) {
                                    nb2Var = nb2Var2;
                                }
                            }
                        }
                        messageObject = n57Var;
                    }
                } else {
                    i++;
                }
            }
        }
        ku1Var.Cc(messageObject, spannableStringBuilder, 1);
        nb2Var.d4(1, false, true);
    }

    @Override // gb2
    public final void I(nb2 nb2Var, dsb dsbVar, RectF rectF) {
        if (nb2Var == null || dsbVar == null) {
            return;
        }
        ku1 ku1Var = this.a;
        if (ku1Var.getParentLayout() == null || !K2(nb2Var)) {
            return;
        }
        boolean X3 = n57.X3(dsbVar);
        nb2Var.setScrimBlockBounds(rectF);
        uv5 K = uv5.K(ku1Var, nb2Var);
        K.b(R.drawable.msg_download, md6.M0(X3 ? 2131745440 : 2131745460, null), new jo1((Object) this, (Object) nb2Var, (Object) dsbVar, (byte) 4), false);
        K.p = new mt1(nb2Var, rectF, (byte) 0);
        K.c0();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    @Override // gb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean I0(nb2 nb2Var, boolean z) {
        n57 messageObject;
        i57 currentMessagesGroup = nb2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (n57) arrayList.get(0);
                if (messageObject != null) {
                    ku1 ku1Var = this.a;
                    boolean z2 = !ku1Var.zd && messageObject.j1() == ku1Var.yd;
                    if (!z) {
                        return z2;
                    }
                    if (z2 && System.currentTimeMillis() - ku1Var.Ad > 1000) {
                        return true;
                    }
                }
                return false;
            }
        }
        messageObject = nb2Var.getMessageObject();
        if (messageObject != null) {
        }
        return false;
    }

    @Override // gb2
    public final boolean I2(n57 n57Var) {
        return !this.a.s.containsKey(n57Var);
    }

    @Override // gb2
    public final void K0(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        ku1 ku1Var = this.a;
        if (ku1Var.l8()) {
            return;
        }
        ixb ixbVar = (ixb) ovd.b(keyboardButtonProto, ixb.class);
        exb exbVar = (exb) ovd.b(keyboardButtonProto, exb.class);
        if (ku1Var.getParentActivity() != null) {
            if (ku1Var.h1.getVisibility() != 0 || ixbVar != null || exbVar != null || ovd.d(keyboardButtonProto, hxb.class) || ovd.d(keyboardButtonProto, dxb.class) || ovd.d(keyboardButtonProto, gxb.class) || ovd.d(keyboardButtonProto, cxb.class) || ovd.d(keyboardButtonProto, jxb.class) || ovd.d(keyboardButtonProto, kxb.class)) {
                if (exbVar == null) {
                    if (ixbVar != null) {
                        ku1Var.za(null, ixbVar.url, true, nb2Var, nb2Var.getMessageObject());
                        try {
                            nb2Var.performHapticFeedback(0, 1);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                String str = exbVar.copy_text;
                ny0 ny0Var = new ny0(1, (ave) ku1Var.Na, (Context) ku1Var.getParentActivity(), false);
                ny0Var.D();
                ny0Var.R = str;
                ny0Var.S = false;
                ny0Var.T = true;
                CharSequence[] charSequenceArr = {md6.M0(2131751690, null)};
                bj bjVar = new bj((Object) ku1Var, (Object) str, (byte) 3);
                ny0Var.O = charSequenceArr;
                ny0Var.N = bjVar;
                ku1Var.showDialog(ny0Var);
            }
        }
    }

    @Override // gb2
    public final void K1(nb2 nb2Var, float f, float f2) {
        v29 v29Var;
        s47 s47Var = this.a.Ga;
        if (s47Var == null || (v29Var = (v29) ((HashMap) s47Var.d).get(s47.c(nb2Var))) == null) {
            return;
        }
        s29[] s29VarArr = v29Var.x;
        RectF rectF = v29Var.r;
        if (v29Var.Q) {
            float f3 = (f - rectF.left) + v29Var.Y;
            float f4 = (f2 - rectF.top) + v29Var.Z;
            int b = (((float) (-pm.M(37.0f))) >= f4 || f4 >= rectF.height()) ? -1 : s3i.b((int) Math.floor((f3 - (pm.M(9.0f) - (pm.M(11.0f) / 2.0f))) / pm.M(53.0f)), 0, s29VarArr.length - 1);
            if (v29Var.V != b) {
                v29Var.a.performHapticFeedback(3, 1);
                v29Var.V = b;
                int i = 0;
                while (i < s29VarArr.length) {
                    s29 s29Var = s29VarArr[i];
                    boolean z = b == i;
                    if (s29Var.p != z) {
                        ValueAnimator valueAnimator = s29Var.n;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        s29Var.p = z;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(s29Var.o, z ? 1.0f : 0.0f);
                        s29Var.n = ofFloat;
                        ofFloat.setDuration(180L);
                        s29Var.n.addUpdateListener(s29Var);
                        s29Var.n.setInterpolator(u29.a);
                        s29Var.n.start();
                    }
                    s29 s29Var2 = s29VarArr[i];
                    boolean z2 = b == i || b == -1;
                    if (s29Var2.m != z2) {
                        ValueAnimator valueAnimator2 = s29Var2.k;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        s29Var2.m = z2;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(s29Var2.l, z2 ? 1.0f : 0.0f);
                        s29Var2.k = ofFloat2;
                        ofFloat2.setDuration(180L);
                        s29Var2.k.addUpdateListener(s29Var2);
                        s29Var2.k.setInterpolator(u29.a);
                        s29Var2.k.start();
                    }
                    i++;
                }
            }
        }
    }

    @Override // gb2
    public final boolean K2(nb2 nb2Var) {
        n57 messageObject = nb2Var == null ? null : nb2Var.getMessageObject();
        if (messageObject == null || messageObject.k == null) {
            return false;
        }
        ku1 ku1Var = this.a;
        return (ku1Var.k4 == 1 || ku1Var.i8() || messageObject.k.noforwards || messageObject.D == 29) ? false : true;
    }

    @Override // gb2
    public final void L(nb2 nb2Var, float f, float f2) {
        ku1 ku1Var = this.a;
        ku1Var.f6(nb2Var, false, false, f, f2, true, false, false);
        ku1Var.E0.getClass();
        ku1Var.Xc(RecyclerView.U(nb2Var));
    }

    @Override // gb2
    public final void L0(nb2 nb2Var, int i, int i2) {
        n57 messageObject;
        mvb V0;
        String str;
        ku1 ku1Var = this.a;
        yh5 yh5Var = ku1Var.T1;
        if (yh5Var != null) {
            yh5Var.f(true);
        }
        if (ku1Var.getParentActivity() == null || (messageObject = nb2Var.getMessageObject()) == null || (V0 = messageObject.V0()) == null || V0.country == null) {
            return;
        }
        try {
            str = new Locale("", V0.country).getDisplayCountry(md6.D0().y);
        } catch (Exception e) {
            xc4.g(e, true);
            str = V0.country;
        }
        yh5 yh5Var2 = new yh5(ku1Var.getParentActivity(), 3);
        yh5Var2.r(true);
        yh5Var2.O = Layout.Alignment.ALIGN_NORMAL;
        yh5Var2.d = -1L;
        yh5Var2.a0 = true;
        yh5Var2.e = true;
        yh5Var2.s(12.0f);
        ku1Var.T1 = yh5Var2;
        yh5Var2.u0 = new qi1(this, yh5Var2, (byte) 23);
        yh5Var2.v(pm.X2(md6.a0(null, null, 2131750771, str)));
        ku1Var.T1.l(ku1Var.P, null);
        ku1Var.q1.addView(ku1Var.T1, f2i.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
        ku1Var.q1.post(new kq1((Object) this, (Object) nb2Var, i2, i, (byte) 2));
    }

    @Override // gb2
    public final void M1(nb2 nb2Var) {
        nj8 nj8Var = this.a.Wd;
        if (nj8Var == null || nj8Var.n != nb2Var) {
            return;
        }
        nj8Var.x.getClass();
    }

    @Override // gb2
    public final boolean O1(nb2 nb2Var, final t1d t1dVar, final boolean z) {
        int i;
        int i2;
        boolean z3 = n57.z3(nb2Var.getMessageObject().k);
        ku1 ku1Var = this.a;
        if (z3) {
            a9c a9cVar = nb2Var.getMessageObject().k;
            long n = pth.n(a9cVar != null ? a9cVar.from_id : null);
            d41 b0 = d41.b0(ku1Var);
            i2 = ((e) ku1Var).currentAccount;
            b0.Q(R.raw.passcode_lock_close, 36, pm.X2(md6.a0(null, null, 2131743436, pth.k(i2, n)))).k(true);
            return false;
        }
        if (!nb2Var.getMessageObject().q()) {
            a9c a9cVar2 = nb2Var.getMessageObject().k;
            long n2 = pth.n(a9cVar2 != null ? a9cVar2.from_id : null);
            d41 b02 = d41.b0(ku1Var);
            i = ((e) ku1Var).currentAccount;
            b02.Q(R.raw.passcode_lock_close, 36, pm.X2(md6.a0(null, null, 2131743437, pth.k(i, n2)))).k(true);
            return false;
        }
        if (!ku1Var.getUserConfig().p()) {
            d41.b0(ku1Var).Q(R.raw.star_premium_2, 36, pm.S2(md6.M0(2131743413, null), -1, 2, new nt1(this, (byte) 4), null)).k(true);
            return false;
        }
        final long M = lc2.M(ku1Var.e, ku1Var.y8, true);
        final u6a sendMessagesHelper = ku1Var.getSendMessagesHelper();
        final n57 messageObject = nb2Var.getMessageObject();
        sendMessagesHelper.getClass();
        if (messageObject == null) {
            return true;
        }
        final int hash = Objects.hash(Long.valueOf(n57.E0(messageObject.k)), Integer.valueOf(messageObject.j1()), Integer.valueOf(t1dVar.id));
        sendMessagesHelper.L.put(Integer.valueOf(hash), Boolean.valueOf(z));
        fge fgeVar = new fge();
        fgeVar.completed = new ArrayList<>();
        fgeVar.incompleted = new ArrayList<>();
        fgeVar.msg_id = messageObject.j1();
        fgeVar.peer = sendMessagesHelper.getMessagesController().n1(n57.E0(messageObject.k));
        if (z) {
            fgeVar.completed.add(Integer.valueOf(t1dVar.id));
        } else {
            fgeVar.incompleted.add(Integer.valueOf(t1dVar.id));
        }
        sendMessagesHelper.getConnectionsManager().sendRequest(fgeVar, new RequestDelegate() { // from class: l4a
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, bvb bvbVar) {
                u6a u6aVar = u6a.this;
                final boolean z2 = z;
                if (bvbVar == null) {
                    final hg7 messagesStorage = u6aVar.getMessagesStorage();
                    n57 n57Var = messageObject;
                    final long E0 = n57.E0(n57Var.k);
                    final int j1 = n57Var.j1();
                    final int i3 = t1dVar.id;
                    final long e = messagesStorage.getUserConfig().e();
                    final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                    kp3 kp3Var = messagesStorage.a;
                    final long j = M;
                    kp3Var.b(new Runnable() { // from class: lf7
                        /* JADX WARN: Removed duplicated region for block: B:104:0x01a7  */
                        /* JADX WARN: Removed duplicated region for block: B:106:0x01ac  */
                        /* JADX WARN: Removed duplicated region for block: B:31:0x01a0 A[ORIG_RETURN, RETURN] */
                        /* JADX WARN: Removed duplicated region for block: B:33:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:55:0x0168  */
                        /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:66:0x018b  */
                        /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:72:0x0197  */
                        /* JADX WARN: Removed duplicated region for block: B:74:0x019c  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            SQLitePreparedStatement sQLitePreparedStatement;
                            SQLiteCursor sQLiteCursor;
                            SQLitePreparedStatement sQLitePreparedStatement2;
                            SQLitePreparedStatement sQLitePreparedStatement3;
                            SQLiteCursor sQLiteCursor2;
                            SQLiteCursor queryFinalized;
                            NativeByteBuffer byteBufferValue;
                            NativeByteBuffer byteBufferValue2;
                            hg7 hg7Var = hg7.this;
                            long j2 = E0;
                            int i4 = j1;
                            long j3 = e;
                            long j4 = j;
                            int i5 = i3;
                            boolean z4 = z2;
                            int i6 = currentTime;
                            SQLiteCursor sQLiteCursor3 = null;
                            try {
                                sQLiteCursor = hg7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                try {
                                    if (sQLiteCursor.next() && (byteBufferValue2 = sQLiteCursor.byteBufferValue(0)) != null) {
                                        a9c TLdeserialize = a9c.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), true);
                                        pvd.b(TLdeserialize, byteBufferValue2, j3);
                                        byteBufferValue2.reuse();
                                        sQLiteCursor.dispose();
                                        fec fecVar = TLdeserialize.media;
                                        if (fecVar instanceof efc) {
                                            n57.p6(hg7Var.currentAccount, j4, (efc) fecVar, i5, z4, i6);
                                            sQLitePreparedStatement = hg7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                                            try {
                                                sQLitePreparedStatement.requery();
                                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                                n57.G5(TLdeserialize);
                                                TLdeserialize.serializeToStream(nativeByteBuffer);
                                                sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer);
                                                sQLitePreparedStatement.bindInteger(2, i4);
                                                sQLitePreparedStatement.bindLong(3, j2);
                                                sQLitePreparedStatement.step();
                                                sQLitePreparedStatement.dispose();
                                                nativeByteBuffer.reuse();
                                            } catch (Exception e2) {
                                                e = e2;
                                                sQLitePreparedStatement2 = sQLitePreparedStatement;
                                                sQLiteCursor = null;
                                                try {
                                                    xc4.g(e, true);
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                        sQLiteCursor = null;
                                                    }
                                                    if (sQLitePreparedStatement2 != null) {
                                                        sQLitePreparedStatement2.dispose();
                                                        sQLitePreparedStatement3 = null;
                                                        if (hg7Var.w0(5, j2)) {
                                                        }
                                                    } else {
                                                        sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                        if (hg7Var.w0(5, j2)) {
                                                        }
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    sQLiteCursor3 = sQLiteCursor;
                                                    sQLitePreparedStatement = sQLitePreparedStatement2;
                                                    if (sQLiteCursor3 != null) {
                                                        sQLiteCursor3.dispose();
                                                    }
                                                    if (sQLitePreparedStatement != null) {
                                                        sQLitePreparedStatement.dispose();
                                                    }
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                if (sQLiteCursor3 != null) {
                                                }
                                                if (sQLitePreparedStatement != null) {
                                                }
                                                throw th;
                                            }
                                        }
                                        sQLiteCursor = null;
                                    }
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                        sQLiteCursor = null;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    sQLitePreparedStatement2 = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    sQLiteCursor3 = sQLiteCursor;
                                    sQLitePreparedStatement = null;
                                }
                            } catch (Exception e4) {
                                e = e4;
                                sQLiteCursor = null;
                                sQLitePreparedStatement2 = null;
                            } catch (Throwable th4) {
                                th = th4;
                                sQLitePreparedStatement = null;
                            }
                            sQLitePreparedStatement3 = null;
                            try {
                                if (hg7Var.w0(5, j2)) {
                                    try {
                                        sQLiteCursor2 = sQLiteCursor;
                                        try {
                                            queryFinalized = hg7Var.b.queryFinalized("SELECT data FROM messages_topics WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                            try {
                                            } catch (Exception e5) {
                                                e = e5;
                                                sQLiteCursor3 = queryFinalized;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                sQLiteCursor3 = queryFinalized;
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                            sQLiteCursor3 = sQLiteCursor2;
                                            xc4.g(e, true);
                                            if (sQLiteCursor3 != null) {
                                            }
                                            if (sQLitePreparedStatement3 == null) {
                                            }
                                            sQLitePreparedStatement3.dispose();
                                        } catch (Throwable th6) {
                                            th = th6;
                                            sQLiteCursor3 = sQLiteCursor2;
                                            if (sQLiteCursor3 != null) {
                                            }
                                            if (sQLitePreparedStatement3 != null) {
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        sQLiteCursor2 = sQLiteCursor;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        sQLiteCursor2 = sQLiteCursor;
                                    }
                                    if (queryFinalized.next() && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                                        a9c TLdeserialize2 = a9c.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                        pvd.b(TLdeserialize2, byteBufferValue, j3);
                                        byteBufferValue.reuse();
                                        fec fecVar2 = TLdeserialize2.media;
                                        if (fecVar2 instanceof efc) {
                                            n57.p6(hg7Var.currentAccount, j4, (efc) fecVar2, i5, z4, i6);
                                            queryFinalized.dispose();
                                            try {
                                                SQLitePreparedStatement executeFast = hg7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                                                try {
                                                    executeFast.requery();
                                                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(TLdeserialize2.getObjectSize());
                                                    TLdeserialize2.serializeToStream(nativeByteBuffer2);
                                                    executeFast.bindByteBuffer(1, nativeByteBuffer2);
                                                    executeFast.bindInteger(2, i4);
                                                    executeFast.bindLong(3, j2);
                                                    executeFast.step();
                                                    executeFast.dispose();
                                                    try {
                                                        nativeByteBuffer2.reuse();
                                                        sQLitePreparedStatement3 = null;
                                                        if (sQLiteCursor3 != null) {
                                                            sQLiteCursor3.dispose();
                                                        }
                                                        if (sQLitePreparedStatement3 == null) {
                                                            return;
                                                        }
                                                    } catch (Exception e8) {
                                                        e = e8;
                                                        sQLitePreparedStatement3 = null;
                                                        xc4.g(e, true);
                                                        if (sQLiteCursor3 != null) {
                                                            sQLiteCursor3.dispose();
                                                        }
                                                        if (sQLitePreparedStatement3 == null) {
                                                            return;
                                                        }
                                                        sQLitePreparedStatement3.dispose();
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        sQLitePreparedStatement3 = null;
                                                        if (sQLiteCursor3 != null) {
                                                            sQLiteCursor3.dispose();
                                                        }
                                                        if (sQLitePreparedStatement3 != null) {
                                                            sQLitePreparedStatement3.dispose();
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Exception e9) {
                                                    e = e9;
                                                    sQLitePreparedStatement3 = executeFast;
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                    sQLitePreparedStatement3 = executeFast;
                                                }
                                            } catch (Exception e10) {
                                                e = e10;
                                            }
                                            sQLitePreparedStatement3.dispose();
                                        }
                                    }
                                    sQLiteCursor3 = queryFinalized;
                                    if (sQLiteCursor3 != null) {
                                    }
                                    if (sQLitePreparedStatement3 == null) {
                                    }
                                    sQLitePreparedStatement3.dispose();
                                }
                            } catch (Throwable th10) {
                                th = th10;
                            }
                        }
                    });
                    u6aVar.getMessagesController().d4((k8d) tLObject, false);
                }
                pm.h3(new n64((Object) u6aVar, hash, z2, (byte) 4));
            }
        });
        return true;
    }

    @Override // gb2
    public final void O2(nb2 nb2Var, w8d w8dVar, dsb dsbVar, String str) {
        int i;
        int i2;
        vo5 b;
        String str2;
        boolean isEmpty = TextUtils.isEmpty(str);
        ku1 ku1Var = this.a;
        if (!isEmpty) {
            i4h.u(ku1Var.getParentActivity(), "https://" + ku1Var.getMessagesController().S2 + "/nft/" + str);
            return;
        }
        i = ((e) ku1Var).currentAccount;
        sn8 sn8Var = new sn8(ku1Var, i, w8dVar, null, null, ku1Var.Na);
        nb2Var.getLocationOnScreen(new int[2]);
        sn8Var.p2 = nb2Var.getNameStatusX();
        sn8Var.q2 = nb2Var.getNameStatusY();
        sn8Var.t2 = nb2Var.getScaleX();
        sn8Var.r2 = nb2Var.getLeft();
        sn8Var.s2 = nb2Var.getTop();
        sn8Var.u2 = nb2Var;
        int f = hif.f(w8dVar);
        if (f < 7) {
            sn8Var.o2 = Integer.valueOf(ku1Var.getThemedColor(eve.l8[f]));
        } else {
            i2 = ((e) ku1Var).currentAccount;
            vz0 vz0Var = rd7.w1(i2).K3;
            hd7 g = vz0Var != null ? vz0Var.g(f) : null;
            sn8Var.o2 = g != null ? Integer.valueOf(g.f()) : null;
        }
        cn cnVar = nb2Var.cb;
        if (cnVar != null && (cnVar.f[0] instanceof en)) {
            sn8Var.t2 *= 0.95f;
            if (dsbVar != null) {
                vf0 vf0Var = new vf0(ku1Var.getParentActivity());
                aeb f2 = iuh.f(dsbVar.thumbs, eve.g6, 0.2f, false);
                qnc y = sc4.y(dsbVar.thumbs, 90, false, null, false);
                if ("video/webm".equals(dsbVar.mime_type)) {
                    b = vo5.b(dsbVar);
                    if (f2 != null) {
                        f2.d = 512;
                        f2.e = 512;
                    }
                    str2 = "160_160_g";
                } else {
                    if (f2 != null && n57.W2(dsbVar, false)) {
                        f2.d = 512;
                        f2.e = 512;
                    }
                    b = vo5.b(dsbVar);
                    str2 = "160_160";
                }
                vo5 vo5Var = b;
                String str3 = str2;
                vf0Var.setLayerNum(7);
                vf0Var.setRoundRadius(pm.M(4.0f));
                vf0Var.k(vo5Var, str3, vo5.c(y, dsbVar), "140_140", f2, dsbVar);
                if (n57.P4(dsbVar)) {
                    Integer num = sn8Var.o2;
                    vf0Var.setColorFilter(new PorterDuffColorFilter(num != null ? num.intValue() : ku1Var.getThemedColor(eve.p6), PorterDuff.Mode.SRC_IN));
                    sn8Var.w2 = n57.n1(dsbVar);
                } else {
                    sn8Var.w2 = n57.n1(dsbVar);
                }
                sn8Var.v2 = vf0Var;
                sn8Var.y2 = true;
            }
        }
        ku1Var.showDialog(sn8Var);
    }

    @Override // gb2
    public final void P(nb2 nb2Var) {
        n57 messageObject;
        if (nb2Var == null || (messageObject = nb2Var.getMessageObject()) == null || messageObject.k == null) {
            return;
        }
        int j1 = messageObject.j1();
        ku1 ku1Var = this.a;
        if (ku1Var.Gc == j1 && ku1Var.Hc == 7) {
            return;
        }
        r2c n1 = ku1Var.getMessagesController().n1(n57.E0(messageObject.k));
        xbe xbeVar = new xbe();
        xbeVar.peer = n1;
        xbeVar.id = j1;
        o11 o11Var = ku1Var.Kc;
        if (o11Var != null) {
            o11Var.a(true);
            ku1Var.Kc = null;
        }
        int[] iArr = new int[1];
        nq1 nq1Var = new nq1(ku1Var, j1, nb2Var, (byte) 2);
        nq1Var.b = new qi1(ku1Var, iArr, (byte) 15);
        ku1Var.Kc = nq1Var;
        nq1Var.d();
        iArr[0] = ku1Var.getConnectionsManager().sendRequestTyped(xbeVar, new mc((byte) 0), new um1(ku1Var, nq1Var, iArr, nb2Var, messageObject, (byte) 2));
    }

    @Override // gb2
    public final boolean P1() {
        ku1 ku1Var = this.a;
        return ku1Var.q1.getMeasuredWidth() > ku1Var.q1.getMeasuredHeight();
    }

    @Override // gb2
    public final boolean Q1(n57 n57Var) {
        et1 et1Var;
        ku1 ku1Var = this.a;
        if (ku1Var.Pb != 0 && n57Var.j1() == ku1Var.Pb && n57.E0(n57Var.k) == ku1Var.q6 && ku1Var.k4 == 0) {
            return true;
        }
        return (n57.E0(n57Var.k) == 1271266957 || ((et1Var = ku1Var.H0) != null && et1Var.R)) && ku1Var.k4 != 7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gb2
    public final void Q2(nb2 nb2Var, float f, float f2) {
        n57 messageObject = nb2Var.getMessageObject();
        int i = messageObject.D;
        ku1 ku1Var = this.a;
        if (i != 16) {
            ku1Var.f6(nb2Var, true, false, f, f2, messageObject.W3(), false, false);
            return;
        }
        b9c b9cVar = messageObject.k.action;
        int i2 = 0;
        if (!(b9cVar instanceof bac)) {
            w8d w8dVar = ku1Var.f;
            if (w8dVar != null) {
                boolean X4 = messageObject.X4();
                x8d x8dVar = ku1Var.z8;
                if (x8dVar != null && x8dVar.video_calls_available) {
                    i2 = 1;
                }
                efi.m(w8dVar, X4, i2, ku1Var.getParentActivity(), ku1Var.getMessagesController().c2(ku1Var.f.id), ku1Var.getAccountInstance());
                return;
            }
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(Long.valueOf(ku1Var.a()));
        ArrayList<ylc> arrayList = ((bac) b9cVar).other_participants;
        int size = arrayList.size();
        while (i2 < size) {
            ylc ylcVar = arrayList.get(i2);
            i2++;
            hashSet.add(Long.valueOf(pth.n(ylcVar)));
        }
        l0c l0cVar = new l0c();
        l0cVar.msg_id = messageObject.j1();
        bf bfVar = new bf(3, null, ku1Var.getParentActivity());
        eke ekeVar = new eke();
        ekeVar.call = l0cVar;
        ekeVar.limit = ku1Var.getMessagesController().r4.O3.f();
        bfVar.setOnCancelListener(new ju0(this, ku1Var.getConnectionsManager().sendRequest(ekeVar, new wo0((Object) this, (Object) bfVar, (Object) hashSet, (Object) l0cVar, (Object) messageObject, (byte) 5)), (byte) 2));
        bfVar.r(600L);
    }

    @Override // gb2
    public final boolean R1(nb2 nb2Var, int i) {
        ku1 ku1Var = this.a;
        return ku1Var.Gc != 0 && nb2Var.getMessageObject() != null && ku1Var.Gc == nb2Var.getMessageObject().j1() && ku1Var.Hc == i;
    }

    @Override // gb2
    public final boolean S0(nb2 nb2Var, oic oicVar) {
        n57 messageObject;
        a9c a9cVar;
        prc prcVar;
        if (nb2Var != null && oicVar != null) {
            ku1 ku1Var = this.a;
            if (ku1Var.getParentActivity() != null && (messageObject = nb2Var.getMessageObject()) != null && (a9cVar = messageObject.k) != null && messageObject.z2 != null && (prcVar = a9cVar.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.z2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    wj9 wj9Var = (wj9) arrayList2.get(i);
                    if (wj9Var instanceof jk9) {
                        arrayList.add(((jk9) wj9Var).w0);
                    } else if (wj9Var instanceof vk9) {
                        arrayList.add(((vk9) wj9Var).w0);
                    } else if (wj9Var instanceof bk9) {
                        ArrayList arrayList3 = ((bk9) wj9Var).d0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((qj9) obj).b);
                        }
                    } else if (wj9Var instanceof nk9) {
                        ArrayList arrayList4 = ((nk9) wj9Var).d0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((qj9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(oicVar);
                if (indexOf >= 0) {
                    PhotoViewer s0 = PhotoViewer.s0();
                    s0.U1(null, ku1Var, null);
                    return s0.n1(null, null, null, null, null, null, null, indexOf, new lt1(ku1Var, arrayList), null, 0L, 0L, 0L, true, new kt1(prcVar, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x0673, code lost:
    
        if (r0.exists() == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0739, code lost:
    
        if (r2.startsWith("text/x-web-markdown") == false) goto L208;
     */
    /* JADX WARN: Removed duplicated region for block: B:216:0x077e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    @Override // gb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T0(nb2 nb2Var, float f, float f2, boolean z) {
        gz1 gz1Var;
        int i;
        n57 n57Var;
        boolean z2;
        n57 n57Var2;
        long j;
        long j2;
        long j3;
        File file;
        boolean z3;
        jlb jlbVar;
        a9c a9cVar;
        fec fecVar;
        xcd xcdVar;
        int i2;
        n57 messageObject = nb2Var.getMessageObject();
        int i3 = messageObject.D;
        a9c a9cVar2 = messageObject.k;
        int i4 = 2;
        if (i3 == 23) {
            fec fecVar2 = a9cVar2.media;
            i0d i0dVar = fecVar2.storyItem;
            if (i0dVar == null || (i0dVar instanceof l0d)) {
                return;
            }
            i0dVar.dialogId = pth.n(fecVar2.peer);
            i0dVar.messageId = messageObject.j1();
            i0dVar.messageType = 2;
            c4b.b(i0dVar, this.a.f);
            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), messageObject.k.media.storyItem, w3b.a(this.a.E0));
            return;
        }
        if (n57.Z4(a9cVar2)) {
            i2 = ((e) this.a).currentAccount;
            if (cr3.q(i2).b(messageObject.k) == 1) {
                messageObject.P = true;
            }
        } else {
            messageObject.P = true;
        }
        if (messageObject.A4()) {
            this.a.f6(nb2Var, false, false, f, f2, true, false, false);
            return;
        }
        if (messageObject.B4()) {
            return;
        }
        byte b = 0;
        if (z && (a9cVar = messageObject.k) != null && (fecVar = a9cVar.media) != null && (xcdVar = fecVar.webpage) != null && !TextUtils.isEmpty(xcdVar.url)) {
            String str = messageObject.k.media.webpage.url;
            pm.L0(str, false);
            if (this.a.Ea(str, nb2Var, null, messageObject.j1(), 2)) {
                return;
            }
            o11 o11Var = this.a.Kc;
            if (o11Var != null) {
                o11Var.a(true);
            }
            this.a.Kc = nb2Var.getMessageObject() != null ? new tt1(this, nb2Var, b) : null;
            i4h.t(this.a.getParentActivity(), Uri.parse(str), true, false, false, this.a.Kc, null, false, true, false, false);
            return;
        }
        byte b2 = 14;
        byte b3 = 3;
        if (messageObject.h3()) {
            pt1 pt1Var = new pt1(this, messageObject, b);
            fec s1 = n57.s1(messageObject.k);
            iec iecVar = (iec) (iec.class.isInstance(s1) ? (fec) iec.class.cast(s1) : null);
            if (iecVar == null || !TextUtils.equals("🎲", iecVar.emoticon)) {
                pt1Var.run();
                return;
            }
            rd7 messagesController = this.a.getMessagesController();
            ec7 ec7Var = new ec7(this, messageObject, pt1Var, b2);
            pmd pmdVar = messagesController.u5;
            if (pmdVar != null) {
                ec7Var.a(Boolean.valueOf(pmdVar instanceof qmd));
                return;
            }
            ArrayList arrayList = messagesController.t5;
            if (arrayList != null) {
                arrayList.add(ec7Var);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            messagesController.t5 = arrayList2;
            arrayList2.add(ec7Var);
            messagesController.getConnectionsManager().sendRequestTyped(new j9e(b3), new mc(b), new y87(messagesController, (byte) 5));
            return;
        }
        if ((messageObject.S2() && (!messageObject.R2() || (this.a.gb.e.containsKey(pw3.p(n57.V(messageObject.I0()))) && this.a.f != null))) || messageObject.j4()) {
            this.a.tb(nb2Var);
            ku1 ku1Var = this.a;
            ku1Var.gb.k(nb2Var, ku1Var, true);
            this.a.E0.P0(false);
            return;
        }
        if (messageObject.C5()) {
            rm1 Pb = this.a.Pb(messageObject, false);
            ge2 Ob = this.a.Ob(messageObject);
            nb2Var.invalidate();
            final SecretMediaViewer d = SecretMediaViewer.d();
            final Activity parentActivity = this.a.getParentActivity();
            int i5 = yhf.w0;
            d.a = i5;
            ImageReceiver imageReceiver = d.h;
            imageReceiver.d = i5;
            if (d.b != parentActivity) {
                d.b = parentActivity;
                d.i1 = new wu9(parentActivity, null);
                ks5 ks5Var = new ks5((byte) 23, parentActivity, d);
                d.d = ks5Var;
                ks5Var.setBackgroundDrawable(d.n0);
                d.d.setFocusable(true);
                d.d.setFocusableInTouchMode(true);
                d.d.setClipChildren(false);
                d.d.setClipToPadding(false);
                d.e = new ey9(d, parentActivity);
                View view = new View(parentActivity);
                d.f = view;
                view.setBackgroundColor(2130706432);
                d.e.addView(d.f, f2i.e(-1, -2, 80));
                d.e.setFocusable(false);
                d.d.addView(d.e);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d.e.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.gravity = 51;
                d.e.setLayoutParams(layoutParams);
                d.e.setFitsSystemWindows(true);
                d.e.setOnApplyWindowInsetsListener(new fx0(d, (byte) 2));
                d.e.setSystemUiVisibility(1792);
                GestureDetector gestureDetector = new GestureDetector(d.e.getContext(), d);
                d.N0 = gestureDetector;
                gestureDetector.setOnDoubleTapListener(d);
                s30 s30Var = new s30((byte) 7, parentActivity, d);
                d.J = s30Var;
                s30Var.setTitleColor(-1);
                d.J.setSubtitleColor(-1);
                d.J.setBackgroundColor(2130706432);
                d.J.setOccupyStatusBar(true);
                d.J.L(1090519039, false);
                d.J.M(-1, false);
                d.J.setBackButtonImage(R.drawable.ic_ab_back);
                d.J.setTitleRightMargin(pm.M(70.0f));
                d.e.addView(d.J, f2i.c(-2.0f, -1));
                d.J.setActionBarMenuOnItemClick(new yk8(d, (byte) 20));
                yh5 yh5Var = new yh5(parentActivity, 1);
                d.r = yh5Var;
                yh5Var.p(1.0f, -26.0f);
                d.r.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
                d.e.addView(d.r, f2i.d(-1, 80.0f, 53, 0.0f, 48.0f, 0.0f, 0.0f));
                qx9 qx9Var = new qx9(d, parentActivity);
                d.n = qx9Var;
                d.e.addView(qx9Var, f2i.d(jq7.D1, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
                i88 i88Var = new i88(d, (byte) 21);
                d.W = new rx9(d, parentActivity);
                View view2 = new View(parentActivity);
                d.V = view2;
                view2.setBackgroundColor(2130706432);
                d.W.addView(d.V, f2i.e(-1, -1, jq7.D1));
                nka nkaVar = new nka(d.e.getContext());
                d.U = nkaVar;
                nkaVar.setTextColor(-1);
                d.U.setGravity(53);
                d.U.setTextSize(14);
                d.U.setImportantForAccessibility(2);
                d.W.addView(d.U, f2i.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
                zf8 zf8Var = new zf8((byte) 8, parentActivity, d);
                d.T = zf8Var;
                jof jofVar = new jof(zf8Var);
                d.S = jofVar;
                jofVar.z = pm.M(2.0f);
                jof jofVar2 = d.S;
                jofVar2.k = 872415231;
                jofVar2.l = 872415231;
                jofVar2.m = -1;
                jofVar2.n = -1;
                jofVar2.A = 1509949439;
                jofVar2.j = i88Var;
                d.W.addView(d.T);
                d.e.addView(d.W, f2i.e(-1, 48, 80));
                xd8 xd8Var = new xd8(null, new e53(), (byte) 1);
                d.a0 = xd8Var;
                xd8Var.j0 = true;
                xd8Var.h0 = false;
                jf8 jf8Var = new jf8(d.e.getContext());
                d.b0 = jf8Var;
                jf8Var.setFactory(new ViewSwitcher.ViewFactory() { // from class: mx9
                    @Override // android.widget.ViewSwitcher.ViewFactory
                    public final View makeView() {
                        SecretMediaViewer secretMediaViewer = SecretMediaViewer.this;
                        return new if8(parentActivity, secretMediaViewer.c0, secretMediaViewer.a0, new ar0(secretMediaViewer, (byte) 3), new lx9());
                    }
                });
                d.b0.setVisibility(4);
                if (!d.y1) {
                    d.y1 = true;
                    d.b0.setLayerType(2, null);
                    d.b0.getCurrentView().setLayerType(2, null);
                    d.b0.getNextView().setLayerType(2, null);
                }
                ImageView imageView = new ImageView(parentActivity);
                d.X = imageView;
                imageView.setBackground(eve.I(pm.M(64.0f), 1711276032));
                bi8 bi8Var = new bi8(28);
                d.Y = bi8Var;
                bi8Var.setCallback(d.X);
                d.X.setImageDrawable(d.Y);
                d.X.setScaleType(ImageView.ScaleType.CENTER);
                d.X.setScaleX(0.6f);
                d.X.setScaleY(0.6f);
                d.X.setAlpha(0.0f);
                d.X.setPivotX(pm.M(32.0f));
                d.X.setPivotY(pm.M(32.0f));
                d.e.addView(d.X, f2i.e(64, 64, 17));
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                d.c = layoutParams2;
                layoutParams2.height = -1;
                layoutParams2.format = -3;
                layoutParams2.width = -1;
                layoutParams2.gravity = 48;
                layoutParams2.type = 99;
                layoutParams2.flags = -2147409656;
                pm.j2();
                imageReceiver.n0(d.e);
                imageReceiver.Y0 = true;
                pte m = d.a0.m(d.d.getContext());
                pm.F2(m);
                d.e.addView(m);
                d.a0.Q(d.e);
                d.a0.i0 = true;
            }
            SecretMediaViewer.d().h(messageObject, this.a.pb, Pb, Ob);
            return;
        }
        if (n57.T2(messageObject.I0()) && n57.n1(messageObject.I0()) != null) {
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(n57.n1(messageObject.I0()));
            ku1 ku1Var2 = this.a;
            wy3 wy3Var = new wy3(ku1Var2, ku1Var2.getParentActivity(), this.a.Na, arrayList3);
            boolean g8 = this.a.g8();
            wy3Var.j0 = g8;
            wy3Var.h = g8;
            this.a.showDialog(wy3Var);
            return;
        }
        if (n57.o1(messageObject.k) != null) {
            i2b i2bVar = new i2b(this.a.getParentActivity(), this.a, n57.o1(messageObject.k), null, (this.a.h1.getVisibility() == 0 || !((jlbVar = this.a.e) == null || lc2.t(jlbVar))) ? null : this.a.e0, this.a.Na);
            boolean g82 = this.a.g8();
            i2bVar.j0 = g82;
            i2bVar.h = g82;
            this.a.showDialog(i2bVar);
            return;
        }
        if (n57.Z4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.o5()) || n57.H3(messageObject.k))) {
            if (messageObject.E4()) {
                if (n57.H3(messageObject.k) || n57.f4(messageObject.k)) {
                    byte b4 = 1;
                    this.a.ja(messageObject, true, false);
                    if (messageObject.T0 != null) {
                        o11 o11Var2 = this.a.Kc;
                        if (o11Var2 != null) {
                            o11Var2.a(true);
                        }
                        this.a.Kc = nb2Var.getMessageObject() == null ? null : new tt1(this, nb2Var, b4);
                        Activity parentActivity2 = this.a.getParentActivity();
                        Uri parse = Uri.parse(messageObject.T0);
                        ku1 ku1Var3 = this.a;
                        i4h.t(parentActivity2, parse, true, false, false, ku1Var3.Kc, null, false, ku1Var3.getMessagesController().r4.S2.f, false, false);
                        return;
                    }
                    return;
                }
                if (n57.Z4(messageObject.k)) {
                    this.a.ja(messageObject, true, false);
                }
            }
            if (messageObject.P0() > 0.0d && messageObject.q2() > 0 && !messageObject.s3) {
                messageObject.c0 = (float) (messageObject.q2() / messageObject.P0());
            }
            if (!this.a.Ha(nb2Var, messageObject) || (gz1Var = this.a.g4) == null) {
                return;
            }
            gz1Var.a(messageObject, "open_media", ab4.f(messageObject), null, false);
            return;
        }
        int i6 = messageObject.D;
        if (i6 == 3) {
            this.a.Pb(messageObject, true);
            try {
                String str2 = messageObject.k.attachPath;
                File file2 = (str2 == null || str2.length() == 0) ? null : new File(messageObject.k.attachPath);
                if (file2 == null || !file2.exists()) {
                    sc4 fileLoader = this.a.getFileLoader();
                    a9c a9cVar3 = messageObject.k;
                    fileLoader.getClass();
                    file2 = sc4.P(a9cVar3, false, true);
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (Build.VERSION.SDK_INT >= 24) {
                    intent.setFlags(1);
                    Activity parentActivity3 = this.a.getParentActivity();
                    a.d();
                    intent.setDataAndType(FileProvider.c(parentActivity3, "org.telegram.messenger.beta.provider", file2), "video/mp4");
                } else {
                    intent.setDataAndType(Uri.fromFile(file2), "video/mp4");
                }
                this.a.getParentActivity().startActivityForResult(intent, 500);
                return;
            } catch (Exception e) {
                xc4.g(e, true);
                this.a.L4(messageObject);
                return;
            }
        }
        if (i6 == 4) {
            if (pm.L1(this.a)) {
                boolean Q3 = messageObject.Q3();
                ku1 ku1Var4 = this.a;
                if (!Q3) {
                    qe6 qe6Var = new qe6(ku1Var4.h == null ? 3 : 0);
                    qe6Var.P0 = this.a;
                    qe6Var.O0(messageObject);
                    this.a.presentFragment(qe6Var);
                    return;
                }
                jlb jlbVar2 = ku1Var4.e;
                if (jlbVar2 != null && !lc2.n(jlbVar2) && !this.a.e.megagroup) {
                    i4 = 6;
                }
                qe6 qe6Var2 = new qe6(i4);
                qe6Var2.P0 = this.a;
                qe6Var2.O0(messageObject);
                this.a.presentFragment(qe6Var2);
                return;
            }
            return;
        }
        if (i6 != 9 && i6 != 0) {
            return;
        }
        if (messageObject.M0().toLowerCase().endsWith("attheme")) {
            String str3 = messageObject.k.attachPath;
            if (str3 != null && str3.length() != 0) {
                file = new File(messageObject.k.attachPath);
            }
            file = null;
            if (file == null) {
                sc4 fileLoader2 = this.a.getFileLoader();
                a9c a9cVar4 = messageObject.k;
                fileLoader2.getClass();
                z3 = true;
                File P = sc4.P(a9cVar4, false, true);
                if (P.exists()) {
                    file = P;
                }
            } else {
                z3 = true;
            }
            dve r = eve.r(file, messageObject.M0(), null, z3);
            ku1 ku1Var5 = this.a;
            if (r != null) {
                ku1Var5.presentFragment(new oxe(r));
                return;
            }
            ku1Var5.S4 = -1;
        }
        if (messageObject.x()) {
            PhotoViewer s0 = PhotoViewer.s0();
            ku1 ku1Var6 = this.a;
            s0.U1(null, ku1Var6, ku1Var6.Na);
            PhotoViewer s02 = PhotoViewer.s0();
            ku1 ku1Var7 = this.a;
            if (messageObject.D != 0) {
                j = ku1Var7.q6;
                j2 = ku1Var7.i7;
                j3 = ku1Var7.b();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            n57Var = messageObject;
            s02.m1(n57Var, ku1Var7, j, j2, j3, this.a.pb);
            z2 = true;
        } else {
            n57Var = messageObject;
            z2 = false;
        }
        Pattern pattern = cn6.a;
        String U0 = n57Var.U0();
        if (!"md".equalsIgnoreCase(U0) && !"mkd".equalsIgnoreCase(U0) && !"mdwn".equalsIgnoreCase(U0) && !"mkdn".equalsIgnoreCase(U0) && !"mdown".equalsIgnoreCase(U0) && !"markdown".equalsIgnoreCase(U0)) {
            String y1 = n57Var.y1();
            if (y1 != null) {
                String lowerCase = y1.toLowerCase();
                if (!lowerCase.startsWith("text/markdown")) {
                    if (!lowerCase.startsWith("text/x-markdown")) {
                    }
                }
            }
            if (!cn6.g(n57Var)) {
                n57Var2 = n57Var;
                if (z2) {
                    try {
                        pm.v2(n57Var2, this.a.getParentActivity(), this.a.Na, false);
                        return;
                    } catch (Exception e2) {
                        xc4.g(e2, true);
                        this.a.L4(n57Var2);
                        return;
                    }
                }
                return;
            }
        }
        n57Var2 = n57Var;
        ku1 ku1Var8 = this.a;
        if (ku1Var8.getParentActivity() != null) {
            bf bfVar = new bf(3, ku1Var8.Na, ku1Var8.getParentActivity());
            bfVar.setCanceledOnTouchOutside(false);
            boolean[] zArr = {false};
            bfVar.setOnCancelListener(new oo1(zArr, (byte) 0));
            bfVar.r(150L);
            new Thread(new po1(ku1Var8, n57Var2, bfVar, zArr, (byte) 0)).start();
        }
        z2 = true;
        if (z2) {
        }
    }

    @Override // gb2
    public final void T2() {
        this.a.Y7();
    }

    @Override // gb2
    public final void U0() {
        nb2 nb2Var;
        n57 messageObject;
        tn l;
        ku1 ku1Var = this.a;
        if (ku1Var.E3 || yda.u0 || ku1Var.E0 == null || ku1Var.getParentActivity() == null || ku1Var.fragmentView == null) {
            return;
        }
        yh5 yh5Var = ku1Var.M2;
        if (yh5Var == null) {
            int indexOfChild = ku1Var.q1.indexOfChild(ku1Var.Y);
            if (indexOfChild == -1) {
                return;
            }
            yh5 D4 = ku1Var.D4(250.0f, 3, indexOfChild + 1, false);
            ku1Var.M2 = D4;
            D4.d = 10000L;
            D4.n(ku1Var.getParentActivity().getResources().getDrawable(R.drawable.tooltip_sound).mutate());
            ku1Var.M2.v(md6.M0(2131753716, null));
        } else if (yh5Var.c0) {
            return;
        }
        int childCount = ku1Var.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ku1Var.E0.getChildAt(i);
            if ((childAt instanceof nb2) && (messageObject = (nb2Var = (nb2) childAt).getMessageObject()) != null && n57.Z4(messageObject.k) && (l = nb2Var.getPhotoImage().l()) != null && l.o() >= 3000 && !ku1Var.M2.c0) {
                ImageReceiver photoImage = nb2Var.getPhotoImage();
                float F7 = ku1Var.F7(nb2Var, photoImage.P0);
                float f = photoImage.R0;
                View view = (View) nb2Var.getParent();
                float F72 = ku1Var.F7(nb2Var, -nb2Var.getTop());
                if (F7 <= pm.M(80.0f)) {
                    continue;
                } else if ((F7 + f) - F72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                    ku1Var.pc = nb2Var;
                    yh5 yh5Var2 = ku1Var.M2;
                    yh5Var2.u0 = new sn1(ku1Var, (byte) 11);
                    yh5Var2.z(ku1Var.E7(nb2Var, nb2Var.getNoSoundIconCenterX()), F7, true);
                    yda.E(true);
                    return;
                }
            }
        }
    }

    @Override // gb2
    public final void U1(nb2 nb2Var, boolean z) {
        e(nb2Var, z, false, false);
    }

    @Override // gb2
    public final void U2(nb2 nb2Var) {
        ku1 ku1Var = this.a;
        ku1Var.gb.k(nb2Var, ku1Var, true);
        ku1Var.E0.P0(false);
    }

    @Override // gb2
    public final void V(nb2 nb2Var) {
        n57 messageObject = nb2Var.getMessageObject();
        messageObject.k.summarizedOpen = !r1.summarizedOpen;
        messageObject.w6(true);
        ku1 ku1Var = this.a;
        ku1Var.getMessagesStorage().e2(n57.E0(messageObject.k), messageObject.k);
        ku1Var.getMessagesController().o4.j(messageObject, true, false);
        e(nb2Var, true, false, true);
    }

    @Override // gb2
    public final void V1(k57 k57Var) {
        StaticLayout staticLayout = k57Var.e;
        if (staticLayout == null || staticLayout.getText() == null) {
            return;
        }
        String charSequence = k57Var.e.getText().toString();
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new uj2(k57Var.O, charSequence, false), 0, spannableString.length(), 33);
        pm.g(spannableString);
        d41.b0(this.a).i(md6.M0(2131751945, null)).j();
    }

    @Override // gb2
    public final void V2(nb2 nb2Var, boolean z, boolean z2) {
        e(nb2Var, z, true, z2);
    }

    @Override // gb2
    public final void W0(nb2 nb2Var, hu7 hu7Var) {
        a9c a9cVar;
        if (nb2Var == null) {
            hu7Var.run();
            return;
        }
        n57 messageObject = nb2Var.getMessageObject();
        if (messageObject == null || ((messageObject.B4() && !messageObject.m3()) || (a9cVar = messageObject.k) == null || a9cVar.rich_message == null)) {
            hu7Var.run();
        } else {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
        }
    }

    @Override // gb2
    public final boolean W2(int i) {
        boolean z;
        hm5 hm5Var;
        hm5 hm5Var2;
        if (i != 16 && i != R.id.acc_action_small_button && i != R.id.acc_action_msg_options) {
            return false;
        }
        ku1 ku1Var = this.a;
        z = ((e) ku1Var).inPreviewMode;
        if (!z || !ku1Var.sa) {
            return !c();
        }
        hm5Var = ((e) ku1Var).parentLayout;
        if (hm5Var != null) {
            hm5Var2 = ((e) ku1Var).parentLayout;
            ((ActionBarLayout) hm5Var2).p();
        }
        return true;
    }

    @Override // gb2
    public final void X0(nb2 nb2Var, long j) {
        Bundle i = s98.i(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(i, eVar, nb2Var.getMessageObject(), null)) {
            eVar.presentFragment(new ku1(i));
        }
    }

    @Override // gb2
    public final boolean X2(nb2 nb2Var, n57 n57Var) {
        long j;
        ViewGroup viewGroup;
        float f;
        int i;
        xx9 xx9Var;
        yh5 yh5Var;
        gz1 gz1Var;
        boolean z;
        long j2;
        gz1 gz1Var2;
        if (n57Var.g5() || n57Var.t4()) {
            yx9 yx9Var = this.a.Ia;
            if (yx9Var == null || yx9Var.g0) {
                try {
                    AudioManager audioManager = (AudioManager) a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!n57Var.c4()) {
                            d41.b0(this.a).w(R.drawable.tooltip_sound, md6.M0(2131742860, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.Ia = new yx9(this.a.getParentActivity());
                yx9 yx9Var2 = this.a.Ia;
                rm1 Pb = !n57Var.c4() ? this.a.Pb(n57Var, true) : null;
                ge2 Ob = !n57Var.c4() ? this.a.Ob(n57Var) : null;
                Activity activity = yx9Var2.a;
                wx9 wx9Var = yx9Var2.c;
                yx9Var2.c0 = Pb;
                yx9Var2.d0 = Ob;
                xx9 xx9Var2 = yx9Var2.R;
                if (xx9Var2 != null) {
                    wx9Var.removeView(xx9Var2);
                    yx9Var2.R = null;
                }
                yx9Var2.S = nb2Var;
                n57 messageObject = nb2Var.getMessageObject();
                yx9Var2.Q = messageObject;
                yx9Var2.W = messageObject != null && messageObject.u4();
                nb2 nb2Var2 = yx9Var2.S;
                yx9Var2.P = nb2Var2 != null ? nb2Var2.getResourcesProvider() : null;
                byte b = 17;
                if (yx9Var2.S != null) {
                    yx9Var2.Y = 0.0f;
                    yx9Var2.Z = nb2Var.h;
                    if (nb2Var.getParent() instanceof View) {
                        View view = (View) nb2Var.getParent();
                        yx9Var2.Y = view.getY() + yx9Var2.Y;
                        yx9Var2.Z = view.getY() + yx9Var2.Z;
                    }
                    int width = yx9Var2.S.getWidth();
                    int height = yx9Var2.S.getHeight();
                    if (yx9Var2.W) {
                        height = Math.min(pm.M(360.0f), Math.min(width, pm.q.y));
                    }
                    yx9Var2.O = height - yx9Var2.S.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / pm.p);
                    j = 0;
                    f = 0.0f;
                    int i2 = height;
                    viewGroup = wx9Var;
                    xx9 xx9Var3 = new xx9(yx9Var2, yx9Var2.getContext(), yhf.w0, yx9Var2.S.getResourcesProvider(), width, i2);
                    yx9Var2.R = xx9Var3;
                    yx9Var2.S.t0(xx9Var3);
                    yx9Var2.R.s0(yx9Var2.S);
                    yx9Var2.R.setDelegate(new fh5((byte) 27));
                    xx9 xx9Var4 = yx9Var2.R;
                    n57 n57Var2 = yx9Var2.Q;
                    i57 currentMessagesGroup = yx9Var2.S.getCurrentMessagesGroup();
                    nb2 nb2Var3 = yx9Var2.S;
                    xx9Var4.P3(n57Var2, currentMessagesGroup, nb2Var3.I, nb2Var3.H, false, false);
                    if (!yx9Var2.W) {
                        l60 l60Var = new l60();
                        yx9Var2.a0 = l60Var;
                        xx9 xx9Var5 = yx9Var2.R;
                        l60Var.i = xx9Var5;
                        xx9Var5.ud = l60Var;
                        if (xx9Var5.getSeekBarWaveform() != null) {
                            oy9 seekBarWaveform = yx9Var2.R.getSeekBarWaveform();
                            seekBarWaveform.L = yx9Var2.s;
                            nb2 nb2Var4 = seekBarWaveform.n;
                            if (nb2Var4 != null) {
                                nb2Var4.invalidate();
                            }
                        }
                    }
                    yx9Var2.L = false;
                    viewGroup.addView(yx9Var2.R, new FrameLayout.LayoutParams(yx9Var2.S.getWidth(), i2, 17));
                    i = ceil;
                } else {
                    j = 0;
                    viewGroup = wx9Var;
                    f = 0.0f;
                    i = 360;
                }
                TextureView textureView = yx9Var2.T;
                if (textureView != null) {
                    viewGroup.removeView(textureView);
                    yx9Var2.T = null;
                }
                if (yx9Var2.W) {
                    yx9Var2.U = false;
                    TextureView textureView2 = new TextureView(activity);
                    yx9Var2.T = textureView2;
                    viewGroup.addView(textureView2, 0, f2i.c(i, i));
                }
                aof aofVar = MediaController.x().m0;
                if (aofVar != null) {
                    aofVar.f0();
                }
                aof aofVar2 = yx9Var2.x;
                if (aofVar2 != null) {
                    aofVar2.f0();
                    yx9Var2.x.l0();
                    yx9Var2.x = null;
                }
                nb2 nb2Var5 = yx9Var2.S;
                if (nb2Var5 != null && nb2Var5.getMessageObject() != null) {
                    sc4.I(yx9Var2.S.getMessageObject().K1);
                    File L = sc4.L(yx9Var2.S.getMessageObject().I0());
                    if (L != null && !L.exists()) {
                        L = new File(L.getPath() + ".enc");
                    }
                    if (L == null || !L.exists()) {
                        sc4.I(yx9Var2.S.getMessageObject().K1);
                        L = sc4.P(yx9Var2.S.getMessageObject().k, false, true);
                        if (L != null && !L.exists()) {
                            L = new File(L.getPath() + ".enc");
                        }
                    }
                    if ((L == null || !L.exists()) && yx9Var2.S.getMessageObject().k.attachPath != null) {
                        L = new File(yx9Var2.S.getMessageObject().k.attachPath);
                    }
                    if (L != null && L.exists()) {
                        yx9Var2.x = new aof();
                        jn9 h = yx9Var2.W ? jn9.h(yx9Var2.S.getMessageObject(), L) : null;
                        yx9Var2.X = h;
                        if (h != null) {
                            yx9Var2.x.A0(Collections.singletonList(h));
                        }
                        aof aofVar3 = yx9Var2.x;
                        aofVar3.N = new dk8(yx9Var2, b);
                        if (yx9Var2.a0 != null) {
                            aofVar3.O = new vm7(yx9Var2, (byte) 21);
                        }
                        if (yx9Var2.W) {
                            aofVar3.z0(yx9Var2.T);
                        }
                        yx9Var2.x.i0(Uri.fromFile(L), "other");
                        yx9Var2.x.g0();
                        st3 st3Var = yx9Var2.I;
                        if (st3Var != null) {
                            st3Var.s = yx9Var2.x;
                            st3Var.a();
                        }
                    }
                    ku1 ku1Var = this.a;
                    ku1Var.showDialog(ku1Var.Ia);
                    return false;
                }
                yh5 yh5Var2 = yx9Var2.y;
                if (yh5Var2 != null) {
                    viewGroup.removeView(yh5Var2);
                    yx9Var2.y = null;
                }
                n57 n57Var3 = yx9Var2.Q;
                boolean z2 = n57Var3 != null && n57Var3.c4();
                n57 n57Var4 = yx9Var2.Q;
                if (n57Var4 != null && n57.E0(n57Var4.k) != yhf.h(yx9Var2.Q.K1).e()) {
                    yh5 yh5Var3 = new yh5(activity, 3);
                    yx9Var2.y = yh5Var3;
                    yh5Var3.r(true);
                    if (z2) {
                        long E0 = n57.E0(yx9Var2.Q.k);
                        n57 n57Var5 = yx9Var2.Q;
                        String str = "";
                        if (E0 > j) {
                            w8d b2 = rd7.w1(n57Var5.K1).b2(Long.valueOf(E0));
                            if (b2 != null) {
                                str = hif.k(b2, true);
                            }
                        } else {
                            jlb O0 = rd7.w1(n57Var5.K1).O0(Long.valueOf(-E0));
                            if (O0 != null) {
                                str = O0.title;
                            }
                        }
                        yx9Var2.y.v(pm.X2(md6.a0(null, null, yx9Var2.W ? 2131742941 : 2131742861, str)));
                    } else {
                        yx9Var2.y.v(pm.X2(md6.M0(yx9Var2.W ? 2131742942 : 2131742862, null)));
                    }
                    yx9Var2.y.s(12.0f);
                    yx9Var2.y.setPadding(pm.M((z2 || yx9Var2.S.I) ? f : 6.0f), 0, 0, 0);
                    boolean z3 = yx9Var2.W;
                    yh5 yh5Var4 = yx9Var2.y;
                    if (z3) {
                        yh5Var4.q(0.5f, f);
                        yh5Var = yx9Var2.y;
                        yh5Var.O = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        yh5Var4.q(f, pm.M(34.0f));
                        yh5Var = yx9Var2.y;
                        yh5Var.O = Layout.Alignment.ALIGN_NORMAL;
                    }
                    yh5Var.x(14.0f);
                    yh5 yh5Var5 = yx9Var2.y;
                    yh5Var5.h = yh5.a(yh5Var5.getText(), yx9Var2.y.getTextPaint());
                    boolean z4 = yx9Var2.W;
                    yh5 yh5Var6 = yx9Var2.y;
                    nb2 nb2Var6 = yx9Var2.S;
                    if (z4) {
                        viewGroup.addView(yh5Var6, f2i.d((int) ((nb2Var6.getWidth() / pm.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((yx9Var2.S.getHeight() + yx9Var2.O) / pm.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        viewGroup.addView(yh5Var6, f2i.d((int) ((nb2Var6.getWidth() / pm.p) * 0.6f), 150.0f, 17, ((((yx9Var2.S.getWidth() * (-0.39999998f)) / 2.0f) + yx9Var2.S.getBoundsLeft()) / pm.p) + 1.0f, ((-75.0f) - ((yx9Var2.S.getHeight() / pm.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    yx9Var2.y.y();
                }
                TextView textView = yx9Var2.H;
                if (textView != null) {
                    viewGroup.removeView(textView);
                    yx9Var2.H = null;
                }
                TextView textView2 = new TextView(activity);
                yx9Var2.H = textView2;
                textView2.setTextColor(-1);
                yx9Var2.H.setTypeface(pm.o());
                boolean o = eve.I.o();
                TextView textView3 = yx9Var2.H;
                if (o) {
                    textView3.setBackground(eve.h0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(eve.h0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                yx9Var2.H.setPadding(pm.M(12.0f), pm.M(6.0f), pm.M(12.0f), pm.M(6.0f));
                bai.a(yx9Var2.H);
                yx9Var2.H.setText(md6.M0(z2 ? 2131742866 : 2131742863, null));
                yx9Var2.H.setOnClickListener(new tx9(yx9Var2, (byte) 1));
                viewGroup.addView(yx9Var2.H, f2i.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (xx9Var = yx9Var2.R) != null && xx9Var.getMessageObject() != null && yx9Var2.R.getMessageObject().k != null) {
                    yx9Var2.R.getMessageObject().k.media_unread = false;
                    yx9Var2.R.invalidate();
                }
                ku1 ku1Var2 = this.a;
                ku1Var2.showDialog(ku1Var2.Ia);
                return false;
            }
        } else {
            if (n57.f5(n57Var.k) || n57Var.u4()) {
                if (nb2Var.T2()) {
                    float voiceHeaderTop = nb2Var.getVoiceHeaderTop() + nb2Var.getY();
                    ku1 ku1Var3 = this.a;
                    if (voiceHeaderTop >= ku1Var3.Y9) {
                        ku1Var3.ga = n57Var.j1();
                        this.a.ha = SystemClock.elapsedRealtime() + 1000;
                    }
                }
                boolean Q = MediaController.x().Q(n57Var);
                if (!Q) {
                    this.a.ga = 0;
                }
                MediaController.x().q0(Q ? this.a.p6(n57Var, false) : null, false);
                if (Q && (gz1Var = this.a.g4) != null) {
                    gz1Var.a(n57Var, "open_media", ab4.f(n57Var), null, true);
                }
                return Q;
            }
            if (n57Var.W3()) {
                MediaController x = MediaController.x();
                ArrayList G = this.a.H0.G();
                ku1 ku1Var4 = this.a;
                long j3 = ku1Var4.i7;
                boolean z5 = !ku1Var4.H0.R;
                if (ku1Var4.B4) {
                    long b3 = ku1Var4.b();
                    z = z5;
                    j2 = b3;
                } else {
                    z = z5;
                    j2 = 0;
                }
                boolean m0 = x.m0(G, n57Var, j3, z, null, j2);
                if (m0 && (gz1Var2 = this.a.g4) != null) {
                    gz1Var2.a(n57Var, "open_media", ab4.f(n57Var), null, true);
                }
                return m0;
            }
        }
        return false;
    }

    @Override // gb2
    public final boolean Y0(nb2 nb2Var) {
        int i;
        n57 messageObject;
        a9c a9cVar;
        if (nb2Var == null) {
            return false;
        }
        ku1 ku1Var = this.a;
        if (ku1Var.getParentActivity() == null) {
            return false;
        }
        i = ((e) ku1Var).currentAccount;
        if (!rd7.w1(i).I4() || (messageObject = nb2Var.getMessageObject()) == null || (a9cVar = messageObject.k) == null || a9cVar.rich_message == null) {
            return false;
        }
        if (!messageObject.M2 || a9cVar.translatedRichMessage == null) {
            return messageObject.u(ku1Var.e);
        }
        return false;
    }

    @Override // gb2
    public final void Y2() {
        ku1 ku1Var = this.a;
        if (!ku1Var.getUserConfig().p()) {
            d41.b0(ku1Var).Q(R.raw.star_premium_2, 36, pm.S2(md6.H(',', "UnlockSimilarChannelsPremium", ku1Var.getMessagesController().r4.j2.f()), -1, 0, new nt1(this, (byte) 3), null)).j();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ku1Var.q6);
        bundle.putInt("start_from", 10);
        ku1Var.presentFragment(new do6(bundle, ku1Var.t1.getSharedMediaPreloader()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x00ff, code lost:
    
        if (pth.n(r5) != r8.q6) goto L77;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013f  */
    @Override // gb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z(nb2 nb2Var, int i, float f, float f2, boolean z) {
        Integer num;
        String str;
        agc agcVar;
        String str2;
        byte[] bArr;
        agc agcVar2;
        byte[] bArr2;
        a9c a9cVar;
        String str3;
        long j;
        boolean z2;
        jlb O0;
        a9c a9cVar2;
        agc agcVar3;
        agc agcVar4;
        jlb O02;
        agc agcVar5;
        n57 n57Var;
        agc agcVar6;
        agc agcVar7;
        a9c a9cVar3;
        i0d i0dVar;
        org.telegram.ui.ActionBar.a aVar;
        boolean c = c();
        ku1 ku1Var = this.a;
        if (!c && !z) {
            aVar = ((e) ku1Var).actionBar;
            if ((aVar.D() || ku1Var.m8()) && !ku1Var.D9.y(nb2Var.getMessageObject())) {
                ku1Var.cb(nb2Var, f, f2, !nb2Var.Q2(f));
                return;
            }
            return;
        }
        if (hif.B(ku1Var.f)) {
            C1(nb2Var);
            return;
        }
        n57 messageObject = nb2Var.getMessageObject();
        if (messageObject != null) {
            if (messageObject.s4() && (i0dVar = (a9cVar3 = messageObject.k).replyStory) != null) {
                if (i0dVar instanceof l0d) {
                    sr2.u(null, 2131743985, d41.b0(ku1Var), R.raw.story_bomb1, 36);
                    return;
                }
                i0dVar.dialogId = pth.n(a9cVar3.reply_to.peer);
                i0dVar.messageId = messageObject.j1();
                i0dVar.messageType = 3;
                c4b.b(i0dVar, ku1Var.f);
                ku1Var.getOrCreateStoryViewer().J(ku1Var.getParentActivity(), i0dVar, w3b.a(ku1Var.E0));
                return;
            }
            a9c a9cVar4 = messageObject.k;
            if (a9cVar4 == null || (agcVar7 = a9cVar4.reply_to) == null || (agcVar7.flags & 2048) == 0) {
                if (a9cVar4 != null && (agcVar2 = a9cVar4.reply_to) != null && (bArr2 = agcVar2.poll_option) != null) {
                    num = null;
                    str2 = null;
                    bArr = bArr2;
                } else if (a9cVar4 == null || (agcVar = a9cVar4.reply_to) == null || !agcVar.quote) {
                    num = null;
                    str = null;
                } else {
                    String str4 = agcVar.quote_text;
                    r9 = (agcVar.flags & 1024) != 0 ? agcVar.quote_offset : -1;
                    num = null;
                    str2 = str4;
                    bArr = 0;
                }
                long j2 = ku1Var.q6;
                a9cVar = messageObject.k;
                if (a9cVar == null && (agcVar6 = a9cVar.reply_to) != null) {
                    ylc ylcVar = agcVar6.reply_to_peer_id;
                    if (ylcVar == null) {
                        str3 = str2;
                        cec cecVar = agcVar6.reply_from;
                        if (cecVar != null) {
                            ylc ylcVar2 = cecVar.from_id;
                            if (ylcVar2 != null) {
                                if (!(ylcVar2 instanceof umc)) {
                                    j2 = pth.n(ylcVar2);
                                }
                                j = Long.MAX_VALUE;
                            } else {
                                ylc ylcVar3 = cecVar.saved_from_peer;
                                if (ylcVar3 != null) {
                                    j2 = pth.n(ylcVar3);
                                }
                                j = Long.MAX_VALUE;
                            }
                        }
                    } else {
                        if (!(ylcVar instanceof umc)) {
                            long n = pth.n(ylcVar);
                            z2 = true;
                            j = n;
                            str3 = str2;
                            O0 = j >= 0 ? ku1Var.getMessagesController().O0(Long.valueOf(-j)) : null;
                            if (j != Long.MAX_VALUE) {
                                boolean z3 = z2;
                                if (j == ku1Var.q6 || O0 == null || lc2.t0(O0) || (!O0.left && !O0.kicked)) {
                                    if (((j == ku1Var.q6 && (!lc2.c0(ku1Var.e) || !z3)) || j == Long.MAX_VALUE) && (ku1Var.k4 != 3 || ((n57Var = messageObject.C) != null && n57Var.X1() == ku1Var.b()))) {
                                        int i2 = ku1Var.k4;
                                        if (i2 == 2 || i2 == 1) {
                                            ku1Var.w9.o(i);
                                            ku1Var.finishFragment();
                                            return;
                                        }
                                        if (bArr != 0) {
                                            ku1Var.q8 = bArr;
                                        } else if (num != null) {
                                            ku1Var.p8 = num;
                                        } else {
                                            a9c a9cVar5 = messageObject.k;
                                            if (a9cVar5 != null && (agcVar5 = a9cVar5.reply_to) != null && agcVar5.quote) {
                                                ku1Var.m8 = true;
                                                ku1Var.o8 = agcVar5.quote_text;
                                                ku1Var.r8 = r9;
                                                ku1Var.l8 = true;
                                            }
                                        }
                                        h87 h87Var = new h87((Object) this, i, (Object) messageObject, (Object) num, (Object) bArr, (byte) 10);
                                        if (!ku1Var.H0.R) {
                                            h87Var.run();
                                            return;
                                        }
                                        ku1Var.K3 = false;
                                        ku1Var.Xb(false, true, false);
                                        ku1Var.Id(ku1Var.getMediaDataController().f0(), ku1Var.getMediaDataController().i1, ku1Var.getMediaDataController().l0());
                                        pm.i3(h87Var, 80L);
                                        return;
                                    }
                                    Integer num2 = num;
                                    byte[] bArr3 = bArr;
                                    if (LaunchActivity.N1 != null) {
                                        o11 o11Var = ku1Var.Kc;
                                        if (o11Var != null) {
                                            o11Var.a(false);
                                            ku1Var.Kc = null;
                                        }
                                        LaunchActivity launchActivity = LaunchActivity.N1;
                                        final fv fvVar = new fv(this, messageObject, nb2Var, (byte) 1);
                                        ku1Var.Kc = fvVar;
                                        int j1 = messageObject.j1();
                                        ArrayList arrayList = launchActivity.h0;
                                        if (j < 0 && (O02 = rd7.w1(launchActivity.S).O0(Long.valueOf(-j))) != null && lc2.c0(O02)) {
                                            fvVar.d();
                                            final byte b = 0;
                                            launchActivity.m0(j, Integer.valueOf(i), str3, num2, bArr3, new Runnable() { // from class: d26
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b2 = b;
                                                    fv fvVar2 = fvVar;
                                                    switch (b2) {
                                                        case 0:
                                                            String str5 = LaunchActivity.I1;
                                                            fvVar2.c(false);
                                                            break;
                                                        default:
                                                            String str6 = LaunchActivity.I1;
                                                            fvVar2.c(false);
                                                            break;
                                                    }
                                                }
                                            }, j1, r9);
                                            return;
                                        }
                                        String str5 = str3;
                                        int i3 = r9;
                                        fvVar.d();
                                        Bundle bundle = new Bundle();
                                        if (j >= 0) {
                                            bundle.putLong("user_id", j);
                                        } else {
                                            long j3 = -j;
                                            jlb O03 = rd7.w1(launchActivity.S).O0(Long.valueOf(j3));
                                            if (O03 != null && O03.forum) {
                                                final byte b2 = 1;
                                                launchActivity.m0(j, Integer.valueOf(i), str5, num2, bArr3, new Runnable() { // from class: d26
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        byte b22 = b2;
                                                        fv fvVar2 = fvVar;
                                                        switch (b22) {
                                                            case 0:
                                                                String str52 = LaunchActivity.I1;
                                                                fvVar2.c(false);
                                                                break;
                                                            default:
                                                                String str6 = LaunchActivity.I1;
                                                                fvVar2.c(false);
                                                                break;
                                                        }
                                                    }
                                                }, j1, i3);
                                                return;
                                            }
                                            bundle.putLong("chat_id", j3);
                                        }
                                        bundle.putInt("message_id", i);
                                        e eVar = !arrayList.isEmpty() ? (e) b50.g(1, arrayList) : null;
                                        if (eVar == null || rd7.w1(launchActivity.S).C(bundle, eVar, null, null)) {
                                            pm.h3(new y16(launchActivity, bundle, bArr3, i, num2, str5, i3, j, fvVar, eVar));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            a9cVar2 = messageObject.k;
                            if (a9cVar2 != null || (agcVar4 = a9cVar2.reply_to) == null || TextUtils.isEmpty(agcVar4.quote_text) || !messageObject.c1 || messageObject.d1 || messageObject.f6()) {
                                a9c a9cVar6 = messageObject.k;
                                d41.b0(ku1Var).Q(R.raw.error, 36, md6.M0((a9cVar6 == null && (agcVar3 = a9cVar6.reply_to) != null && agcVar3.quote) ? (O0 == null || !O0.megagroup) ? lc2.T(O0) ? 2131745963 : 2131745964 : 2131745962 : (O0 == null && O0.megagroup) ? 2131745785 : !lc2.T(O0) ? 2131745786 : 2131745787, null)).k(true);
                            } else {
                                messageObject.d1 = true;
                                ku1Var.td(messageObject, true);
                                return;
                            }
                        }
                        str3 = str2;
                    }
                    z2 = false;
                    if (j >= 0) {
                    }
                    if (j != Long.MAX_VALUE) {
                    }
                    a9cVar2 = messageObject.k;
                    if (a9cVar2 != null) {
                    }
                    a9c a9cVar62 = messageObject.k;
                    d41.b0(ku1Var).Q(R.raw.error, 36, md6.M0((a9cVar62 == null && (agcVar3 = a9cVar62.reply_to) != null && agcVar3.quote) ? (O0 == null || !O0.megagroup) ? lc2.T(O0) ? 2131745963 : 2131745964 : 2131745962 : (O0 == null && O0.megagroup) ? 2131745785 : !lc2.T(O0) ? 2131745786 : 2131745787, null)).k(true);
                }
                str3 = str2;
                j = j2;
                z2 = false;
                if (j >= 0) {
                }
                if (j != Long.MAX_VALUE) {
                }
                a9cVar2 = messageObject.k;
                if (a9cVar2 != null) {
                }
                a9c a9cVar622 = messageObject.k;
                d41.b0(ku1Var).Q(R.raw.error, 36, md6.M0((a9cVar622 == null && (agcVar3 = a9cVar622.reply_to) != null && agcVar3.quote) ? (O0 == null || !O0.megagroup) ? lc2.T(O0) ? 2131745963 : 2131745964 : 2131745962 : (O0 == null && O0.megagroup) ? 2131745785 : !lc2.T(O0) ? 2131745786 : 2131745787, null)).k(true);
            }
            num = Integer.valueOf(agcVar7.todo_item_id);
            str = null;
            str2 = str;
            bArr = str;
            long j22 = ku1Var.q6;
            a9cVar = messageObject.k;
            if (a9cVar == null) {
            }
            str3 = str2;
            j = j22;
            z2 = false;
            if (j >= 0) {
            }
            if (j != Long.MAX_VALUE) {
            }
            a9cVar2 = messageObject.k;
            if (a9cVar2 != null) {
            }
            a9c a9cVar6222 = messageObject.k;
            d41.b0(ku1Var).Q(R.raw.error, 36, md6.M0((a9cVar6222 == null && (agcVar3 = a9cVar6222.reply_to) != null && agcVar3.quote) ? (O0 == null || !O0.megagroup) ? lc2.T(O0) ? 2131745963 : 2131745964 : 2131745962 : (O0 == null && O0.megagroup) ? 2131745785 : !lc2.T(O0) ? 2131745786 : 2131745787, null)).k(true);
        }
    }

    @Override // gb2
    public final int Z0() {
        ku1 ku1Var = this.a;
        cr1 cr1Var = ku1Var.E0;
        if (cr1Var == null) {
            return 0;
        }
        return (cr1Var.getMeasuredHeight() - ku1Var.E0.getPaddingBottom()) - ((int) ku1Var.Y9);
    }

    @Override // gb2
    public final jt1 Z2() {
        return this.a.D9;
    }

    public final void a(jlb jlbVar) {
        SpannableStringBuilder spannableStringBuilder;
        ku1 ku1Var = this.a;
        pr1 pr1Var = ku1Var.e0;
        if (pr1Var != null) {
            CharSequence fieldText = pr1Var.getFieldText();
            if (fieldText != null) {
                spannableStringBuilder = new SpannableStringBuilder(fieldText);
                if (fieldText.charAt(fieldText.length() - 1) != ' ') {
                    spannableStringBuilder.append((CharSequence) " ");
                }
            } else {
                spannableStringBuilder = new SpannableStringBuilder();
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != ' ') {
                spannableStringBuilder.append(' ');
            }
            String K = lc2.K(false, jlbVar);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                ku1Var.e0.setFieldText(spannableStringBuilder);
                pm.i3(new nt1(this, (byte) 8), 200L);
            }
        }
    }

    @Override // gb2
    public final void a2(nb2 nb2Var, int i) {
        int i2;
        int i3;
        fec fecVar;
        ddd dddVar;
        i0d i0dVar;
        a9c a9cVar;
        fec fecVar2;
        w8d w8dVar;
        String f;
        int i4;
        w8d w8dVar2;
        int i5;
        xcd xcdVar;
        sec secVar;
        n57 messageObject = nb2Var.getMessageObject();
        File file = null;
        byte b = 1;
        if (i == 19) {
            o11 o11Var = this.a.Kc;
            if (o11Var != null) {
                o11Var.a(true);
            }
            this.a.Kc = nb2Var.getMessageObject() != null ? new tt1(this, nb2Var, (byte) 2) : null;
            ku1 ku1Var = this.a;
            final o11 o11Var2 = ku1Var.Kc;
            final Activity parentActivity = ku1Var.getParentActivity();
            final ave resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            o11Var2.d();
            o11Var2.b = new ko0(atomicBoolean, (byte) 0);
            fec fecVar3 = messageObject.k.media;
            if (fecVar3 instanceof tec) {
                tec tecVar = (tec) fecVar3;
                secVar = new sec();
                secVar.prize_description = tecVar.prize_description;
                secVar.months = tecVar.months;
                secVar.quantity = tecVar.winners_count + tecVar.unclaimed_count;
                secVar.only_new_subscribers = tecVar.only_new_subscribers;
                secVar.until_date = tecVar.until_date;
                secVar.stars = tecVar.stars;
                secVar.flags = tecVar.flags;
            } else {
                secVar = (sec) fecVar3;
            }
            final sec secVar2 = secVar;
            final String b2 = q3h.b(messageObject);
            jlb O0 = rd7.w1(yhf.w0).O0(Long.valueOf(-messageObject.d1()));
            final boolean z = O0 != null && lc2.V(O0);
            final long j = messageObject.k.date * 1000;
            cp0.e(messageObject, new xjf(atomicBoolean, o11Var2, z, b2, j, secVar2, parentActivity, resourceProvider) { // from class: lo0
                public final /* synthetic */ AtomicBoolean a;
                public final /* synthetic */ o11 b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ String d;
                public final /* synthetic */ sec e;
                public final /* synthetic */ Activity f;
                public final /* synthetic */ ave g;

                {
                    this.e = secVar2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override // xjf
                public final void a(Object obj) {
                    jqd jqdVar = (jqd) obj;
                    if (this.a.get()) {
                        return;
                    }
                    this.b.b();
                    boolean z2 = jqdVar instanceof kqd;
                    boolean z3 = this.c;
                    String str = this.d;
                    sec secVar3 = this.e;
                    Activity activity = this.f;
                    ave aveVar = this.g;
                    if (z2) {
                        q3h.d(z3, str, (kqd) jqdVar, secVar3, activity, aveVar);
                    } else if (jqdVar instanceof lqd) {
                        q3h.e(z3, str, (lqd) jqdVar, secVar3, activity, aveVar);
                    }
                }
            }, new eo0(atomicBoolean, o11Var2, (byte) 0));
            return;
        }
        if (i == 21) {
            a.t();
            boolean z2 = i21.a;
            a.q();
            i4h.u(this.a.getParentActivity(), i21.g);
            return;
        }
        if (i == 84) {
            this.a.Va(nb2Var);
            return;
        }
        if (i == 80) {
            ku1 ku1Var2 = this.a;
            eo eoVar = el8.K1;
            if (ku1Var2.getParentActivity() != null) {
                ku1Var2.showDialog(new el8(ku1Var2.getContext(), ku1Var2.getCurrentAccount(), messageObject, ku1Var2.getResourceProvider()));
                return;
            }
            return;
        }
        if (i == 0) {
            fec fecVar4 = messageObject.k.media;
            if (fecVar4 == null || (xcdVar = fecVar4.webpage) == null || xcdVar.cached_page == null) {
                return;
            }
            gz1 gz1Var = this.a.g4;
            if (gz1Var != null) {
                String str = xcdVar.url;
                ib4 ib4Var = gz1Var.n;
                long uptimeMillis = SystemClock.uptimeMillis();
                if (str == null || !str.equals(ib4Var.a) || uptimeMillis - ib4Var.b >= 1000) {
                    ib4Var.a = str;
                    ib4Var.b = uptimeMillis;
                    gz1Var.a(messageObject, "open_iv", null, null, false);
                }
            }
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(messageObject) == null) {
                this.a.createArticleViewer(false).L(messageObject, null, null, null);
                return;
            }
            return;
        }
        byte b3 = 5;
        if (i == 5) {
            long j2 = messageObject.k.media.user_id;
            if (j2 != 0) {
                i5 = ((e) this.a).currentAccount;
                w8dVar2 = rd7.w1(i5).b2(Long.valueOf(j2));
            } else {
                w8dVar2 = null;
            }
            ku1 ku1Var3 = this.a;
            fec fecVar5 = messageObject.k.media;
            String str2 = fecVar5.phone_number;
            String str3 = fecVar5.vcard;
            String str4 = fecVar5.first_name;
            String str5 = fecVar5.last_name;
            if (w8dVar2 != null) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", w8dVar2.id);
                bundle.putBoolean("show_add_to_contacts", true);
                bundle.putString("vcard", str3);
                bundle.putString("vcard_phone", str2);
                bundle.putString("vcard_first_name", str4);
                bundle.putString("vcard_last_name", str5);
                ku1Var3.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File j1 = pm.j1();
                    j1.mkdirs();
                    file = new File(j1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                ku1Var3.showDialog(new ea8(ku1Var3, null, w8dVar2, null, file, x98.i(str2, false), str4, str5, ku1Var3.Na));
                return;
            } catch (Exception e) {
                xc4.g(e, true);
                return;
            }
        }
        if (i == 30) {
            this.a.presentFragment(new ku1(s98.i(messageObject.k.media.user_id, "user_id")));
            return;
        }
        if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                w8dVar = rd7.w1(i4).b2(Long.valueOf(j3));
            } else {
                w8dVar = null;
            }
            if (w8dVar != null) {
                if (!TextUtils.isEmpty(messageObject.a2)) {
                    f = messageObject.a2.toString();
                } else if (TextUtils.isEmpty(w8dVar.phone)) {
                    String str6 = n57.s1(messageObject.k).phone_number;
                    f = !TextUtils.isEmpty(str6) ? x98.g().f(str6) : md6.M0(2131747364, null);
                } else {
                    f = dja.l(new StringBuilder("+"), w8dVar.phone, x98.g());
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", w8dVar.id);
                bundle2.putString("phone", f);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new pt2(bundle2));
                return;
            }
            return;
        }
        if (i == 23 || i == 24) {
            boolean z3 = i == 24;
            a9c a9cVar2 = messageObject.k;
            xcd xcdVar2 = (a9cVar2 == null || (fecVar = a9cVar2.media) == null) ? null : fecVar.webpage;
            if (xcdVar2 == null || xcdVar2.url == null) {
                return;
            }
            Matcher matcher = Pattern.compile("^https?\\:\\/\\/t\\.me\\/add(?:emoji|stickers)\\/(.+)$").matcher(xcdVar2.url);
            o11 o11Var3 = this.a.Kc;
            if (o11Var3 != null) {
                o11Var3.a(true);
            }
            this.a.Kc = nb2Var.getMessageObject() != null ? new tt1(this, nb2Var, (byte) 3) : null;
            if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                String group = matcher.group(1);
                i2 = ((e) this.a).currentAccount;
                if (ut6.e0(i2).r0(group) == null) {
                    this.a.Kc.d();
                    lce lceVar = new lce();
                    m5c m5cVar = new m5c();
                    m5cVar.short_name = group;
                    lceVar.stickerset = m5cVar;
                    i3 = ((e) this.a).currentAccount;
                    this.a.Kc.b = new ze((Object) this, ConnectionsManager.getInstance(i3).sendRequest(lceVar, new r91(this, z3, b)), (byte) 22);
                    return;
                }
            }
            i4h.t(this.a.getParentActivity(), Uri.parse(xcdVar2.url), true, true, false, this.a.Kc, null, false, true, false, false);
            return;
        }
        if (messageObject.E4()) {
            this.a.ja(messageObject, false, false);
            if (messageObject.T0 != null) {
                o11 o11Var4 = this.a.Kc;
                if (o11Var4 != null) {
                    o11Var4.a(true);
                }
                this.a.Kc = nb2Var.getMessageObject() != null ? new tt1(this, nb2Var, (byte) 4) : null;
                Activity parentActivity2 = this.a.getParentActivity();
                Uri parse = Uri.parse(messageObject.T0);
                ku1 ku1Var4 = this.a;
                i4h.t(parentActivity2, parse, true, false, false, ku1Var4.Kc, null, false, ku1Var4.getMessagesController().r4.S2.f, false, false);
                return;
            }
            return;
        }
        xcd e2 = messageObject.e2();
        if (e2 == null && (a9cVar = messageObject.k) != null && (fecVar2 = a9cVar.media) != null) {
            e2 = fecVar2.webpage;
        }
        xcd xcdVar3 = e2;
        if (xcdVar3 != null) {
            if (xcdVar3.attributes != null) {
                for (int i6 = 0; i6 < xcdVar3.attributes.size(); i6++) {
                    if ((xcdVar3.attributes.get(i6) instanceof ddd) && (i0dVar = (dddVar = (ddd) xcdVar3.attributes.get(i6)).storyItem) != null) {
                        i0dVar.dialogId = pth.n(dddVar.peer);
                        dddVar.storyItem.messageId = messageObject.j1();
                        dddVar.storyItem.messageType = 1;
                        this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), dddVar.storyItem, w3b.a(this.a.E0));
                        return;
                    }
                }
            }
            if (this.a.Ea(xcdVar3.url, nb2Var, null, messageObject.j1(), 2)) {
                return;
            }
            o11 o11Var5 = this.a.Kc;
            if (o11Var5 != null) {
                o11Var5.a(true);
            }
            this.a.Kc = nb2Var.getMessageObject() != null ? new tt1(this, nb2Var, b3) : null;
            i4h.t(this.a.getParentActivity(), Uri.parse(xcdVar3.url), true, true, false, this.a.Kc, null, false, true, false, false);
        }
    }

    @Override // gb2
    public final void a3(nb2 nb2Var) {
        this.a.Wa(nb2Var);
    }

    public final void b(w8d w8dVar) {
        SpannableStringBuilder spannableStringBuilder;
        ku1 ku1Var = this.a;
        pr1 pr1Var = ku1Var.e0;
        if (pr1Var != null) {
            CharSequence fieldText = pr1Var.getFieldText();
            if (fieldText != null) {
                spannableStringBuilder = new SpannableStringBuilder(fieldText);
                if (fieldText.charAt(fieldText.length() - 1) != ' ') {
                    spannableStringBuilder.append((CharSequence) " ");
                }
            } else {
                spannableStringBuilder = new SpannableStringBuilder();
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != ' ') {
                spannableStringBuilder.append(' ');
            }
            String p = hif.p(w8dVar);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(vd4.r(hif.k(w8dVar, false), " "));
                spannableString.setSpan(new gff(String.valueOf(w8dVar.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            ku1Var.e0.setFieldText(spannableStringBuilder);
            pm.i3(new nt1(this, (byte) 7), 200L);
        }
    }

    @Override // gb2
    public final void b2(nb2 nb2Var, boolean z, boolean z2) {
        e(nb2Var, z, false, z2);
    }

    @Override // gb2
    public final boolean c() {
        org.telegram.ui.ActionBar.a aVar;
        org.telegram.ui.ActionBar.a aVar2;
        boolean z;
        ku1 ku1Var = this.a;
        aVar = ((e) ku1Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) ku1Var).actionBar;
        if (aVar2.D() || ku1Var.m8()) {
            return false;
        }
        z = ((e) ku1Var).inPreviewMode;
        return !z;
    }

    @Override // gb2
    public final boolean c0() {
        SparseArray[] sparseArrayArr = this.a.t6;
        return sparseArrayArr[1].size() + sparseArrayArr[0].size() > 0;
    }

    @Override // gb2
    public final void c2(nb2 nb2Var, xcd xcdVar, String str, boolean z) {
        Uri parse;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        boolean z2 = (z || !i4h.j(str, false, false)) ? z : true;
        ku1 ku1Var = this.a;
        gz1 gz1Var = ku1Var.g4;
        if (gz1Var != null) {
            gz1Var.b(nb2Var.getMessageObject(), str);
        }
        o11 o11Var = ku1Var.Kc;
        if (o11Var != null) {
            o11Var.a(true);
        }
        ku1Var.Kc = nb2Var.getMessageObject() == null ? null : new tt1(this, nb2Var, (byte) 6);
        if (z2 || i4h.g(parse, false, null)) {
            i4h.t(ku1Var.getParentActivity(), parse, true, true, false, ku1Var.Kc, null, false, true, false, false);
        } else {
            sk.o0(ku1Var, str, true, true, true, !z2, ku1Var.Kc, xcdVar, ku1Var.Na);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(nb2 nb2Var, TLObject tLObject) {
        jlb jlbVar;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        ave aveVar;
        w8d currentUser = nb2Var.getCurrentUser();
        ku1 ku1Var = this.a;
        ku1Var.getUserConfig().f();
        if (!pm.G1(ku1Var.getParentActivity()) || (jlbVar = ku1Var.e) == null || currentUser == null || lc2.V(jlbVar)) {
            return;
        }
        boolean z4 = true;
        byte b = 0;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                z = false;
                b = 1;
            } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                z = channelParticipant.promoted_by == ku1Var.getUserConfig().e();
            } else {
                z = false;
                z4 = false;
            }
            str = channelParticipant.rank;
        } else {
            if (tLObject instanceof TLRPC.TL_chatChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant2 = ((TLRPC.TL_chatChannelParticipant) tLObject).channelParticipant;
                if (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) {
                    z2 = false;
                    b = 1;
                } else if (channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) {
                    z2 = channelParticipant2.promoted_by == ku1Var.getUserConfig().e();
                } else {
                    z2 = false;
                    z4 = false;
                }
                str2 = channelParticipant2.rank;
                z3 = z2;
                boolean z5 = z4;
                boolean z6 = b;
                Activity parentActivity = ku1Var.getParentActivity();
                i = ((e) ku1Var).currentAccount;
                long j = -ku1Var.e.id;
                aveVar = ((e) ku1Var).resourceProvider;
                xqe.b(parentActivity, i, j, currentUser, str2, z5, z6, z3, aveVar);
            }
            if (!(tLObject instanceof qnb)) {
                if (lc2.T(ku1Var.e)) {
                    a3e a3eVar = new a3e();
                    ku1Var.getMessagesController();
                    a3eVar.channel = rd7.k1(ku1Var.e);
                    a3eVar.participant = ku1Var.getMessagesController().n1(currentUser.id);
                    ku1Var.getConnectionsManager().sendRequestTyped(a3eVar, new mc(b), new de2((Object) this, (Object) nb2Var, (byte) 8));
                    return;
                }
                return;
            }
            if (tLObject instanceof unb) {
                z = false;
                b = 1;
            } else if (tLObject instanceof snb) {
                z = ((snb) tLObject).inviter_id == ku1Var.getUserConfig().e();
            } else {
                z = false;
                z4 = false;
            }
            str = ((qnb) tLObject).rank;
        }
        z3 = z;
        str2 = str;
        boolean z52 = z4;
        boolean z62 = b;
        Activity parentActivity2 = ku1Var.getParentActivity();
        i = ((e) ku1Var).currentAccount;
        long j2 = -ku1Var.e.id;
        aveVar = ((e) ku1Var).resourceProvider;
        xqe.b(parentActivity2, i, j2, currentUser, str2, z52, z62, z3, aveVar);
    }

    @Override // gb2
    public final void d0(nb2 nb2Var, CharacterStyle characterStyle, boolean z) {
        gz1 gz1Var;
        ku1 ku1Var = this.a;
        if (!z && (gz1Var = ku1Var.g4) != null) {
            gz1Var.b(nb2Var.getMessageObject(), characterStyle instanceof gff ? "@" : (!(characterStyle instanceof URLSpan) || (characterStyle instanceof zo4)) ? null : ((URLSpan) characterStyle).getURL());
        }
        ku1Var.t6(characterStyle, z, nb2Var.getMessageObject(), nb2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gb2
    public final boolean d2(nb2 nb2Var, jlb jlbVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        td0 td0Var;
        int i6;
        int i7;
        sr1 sr1Var;
        qq1 qq1Var;
        if (!f()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(lc2.K(false, jlbVar));
        ku1 ku1Var = this.a;
        byte b = 1;
        int i8 = (isEmpty || ku1Var.e == null || ((sr1Var = ku1Var.h1) != null && sr1Var.getVisibility() == 0) || ((qq1Var = ku1Var.X) != null && qq1Var.getVisibility() == 0)) ? 0 : 1;
        jlb jlbVar2 = ku1Var.e;
        int i9 = (jlbVar2 == null || !(ku1Var.w4 == 0 || ku1Var.B4) || (lc2.T(jlbVar2) && !ku1Var.e.megagroup)) ? 0 : 1;
        jlb jlbVar3 = ku1Var.e;
        int i10 = (jlbVar3 == null || jlbVar3.id != jlbVar.id || ku1Var.u8()) ? 1 : 0;
        yd0[] yd0VarArr = new yd0[i10 + 1 + i8 + i9];
        yd0VarArr[0] = yd0.d;
        if (i10 != 0) {
            yd0VarArr[1] = jlbVar.broadcast ? yd0.e : yd0.f;
            i = 2;
        } else {
            i = 1;
        }
        if (i8 != 0) {
            yd0VarArr[i] = yd0.n;
            i++;
        }
        if (i9 != 0) {
            yd0VarArr[i] = yd0.r;
        }
        nlb P0 = ku1Var.getMessagesController().P0(jlbVar.id);
        if (P0 != null) {
            td0Var = td0.a(jlbVar, P0, yd0VarArr);
            i4 = i8;
            i5 = i9;
            i3 = i10;
            str = null;
        } else {
            i2 = ((e) ku1Var).classGuid;
            vo5 m = vo5.m(yhf.w0, 0, jlbVar);
            vo5 m2 = vo5.m(yhf.w0, 1, jlbVar);
            String str2 = (m2 == null || !(m2.k instanceof znc)) ? null : "b";
            cob cobVar = jlbVar.photo;
            i3 = i10;
            i4 = i8;
            i5 = i9;
            str = null;
            td0Var = new td0(m, m2, null, str2, null, null, cobVar != null ? cobVar.strippedBitmap : null, jlbVar, yd0VarArr, new sd0(jlbVar, i2, jq7.V, (byte) 0));
        }
        if (mi4.p(td0Var)) {
            mi4.G().p0((ViewGroup) ku1Var.fragmentView, ku1Var.Na, td0Var, new eg((Object) this, (Object) jlbVar, (Object) nb2Var, (byte) 16));
            return true;
        }
        uv5 K = uv5.K(ku1Var, nb2Var);
        K.b(R.drawable.msg_openprofile, md6.M0(2131747318, str), new qt1(this, jlbVar, b), false);
        if (jlbVar.broadcast) {
            i6 = R.drawable.msg_channel;
            i7 = 2131747343;
        } else {
            i6 = R.drawable.msg_discussion;
            i7 = 2131747331;
        }
        K.l(i6, md6.M0(i7, str), new jo1((Object) this, (Object) nb2Var, (Object) jlbVar, (byte) 6), i3);
        K.l(R.drawable.msg_mention, md6.M0(2131748215, str), new qt1(this, jlbVar, (byte) 2), i4);
        K.l(R.drawable.msg_search, md6.M0(2131753712, str), new qt1(this, jlbVar, (byte) 3), i5);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -pm.M(48.0f));
        K.c0();
        return true;
    }

    public final void e(nb2 nb2Var, boolean z, boolean z2, boolean z3) {
        n57 primaryMessageObject;
        int i;
        int i2;
        fr1 fr1Var;
        if (nb2Var == null || (primaryMessageObject = nb2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        ku1 ku1Var = this.a;
        cr1 cr1Var = ku1Var.E0;
        if (cr1Var != null && (fr1Var = ku1Var.G0) != null && fr1Var.y < 0) {
            for (int childCount = cr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = ku1Var.E0.getChildAt(childCount);
                ku1Var.E0.getClass();
                i = RecyclerView.U(childAt);
                if (i >= 0 && kmh.d(childAt)) {
                    i2 = ku1Var.r7(childAt);
                    break;
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && nb2Var.getCurrentMessagesGroup() == null) {
            fr1 fr1Var2 = ku1Var.G0;
            if (z3) {
                ku1Var.E0.getClass();
                fr1Var2.h1(RecyclerView.U(nb2Var), nb2Var.getTop() - ((int) ku1Var.Y9), false);
            } else {
                fr1Var2.g1(i, i2);
            }
        }
        ku1Var.g1 = z2;
        ku1Var.ud(primaryMessageObject, false);
        ku1Var.g1 = false;
    }

    @Override // gb2
    public final boolean e0() {
        ku1 ku1Var = this.a;
        return hif.B(ku1Var.f) || hif.D(ku1Var.f);
    }

    @Override // gb2
    public final void e2(n57 n57Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            ku1 ku1Var = this.a;
            ew3.E0(ku1Var, n57Var, ku1Var.pb, str2, str3, str4, str, i, i2, -1, ku1Var.g8());
        } catch (Throwable th) {
            xc4.g(th, true);
        }
    }

    public final boolean f() {
        ku1 ku1Var = this.a;
        if (hif.D(ku1Var.f)) {
            return true;
        }
        jlb jlbVar = ku1Var.e;
        if (jlbVar != null) {
            return !lc2.T(jlbVar) || ku1Var.e.megagroup;
        }
        return false;
    }

    @Override // gb2
    public final boolean f1(long j) {
        nlb P0;
        ku1 ku1Var = this.a;
        jlb jlbVar = ku1Var.e;
        if (jlbVar == null || lc2.V(jlbVar)) {
            return false;
        }
        rd7 messagesController = ku1Var.getMessagesController();
        long j2 = ku1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        jlb O0 = messagesController.O0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && O0 != null && O0.creator) {
            return true;
        }
        xj6 xj6Var = (xj6) messagesController.v1.f(j2);
        if (xj6Var == null && (P0 = messagesController.P0(j2)) != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                qnb qnbVar = P0.participants.participants.get(i);
                if (qnbVar.user_id == j) {
                    return qnbVar instanceof unb;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) xj6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(nb2 nb2Var, jlb jlbVar, int i, boolean z) {
        int i2;
        nq1 nq1Var;
        nq1 nq1Var2;
        db4 db4Var;
        ku1 ku1Var = this.a;
        jlb jlbVar2 = ku1Var.e;
        if (jlbVar2 != null) {
            long j = jlbVar.id;
            long j2 = jlbVar2.id;
            if (j == j2) {
                yq1 yq1Var = ku1Var.t1;
                if (yq1Var != null && i == 0) {
                    yq1Var.e(false, false);
                    return;
                } else {
                    if (nb2Var.getMessageObject() != null) {
                        ku1Var.m(i, nb2Var.getMessageObject().j1(), true, 0, false, 0);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            if (j == j2 && !ku1Var.u8()) {
                return;
            }
        } else {
            i2 = i;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", jlbVar.id);
        if (i2 != 0) {
            bundle.putInt("message_id", i2);
        }
        gz1 gz1Var = ku1Var.g4;
        if (gz1Var != null) {
            n57 messageObject = nb2Var.getMessageObject();
            cec cecVar = (messageObject == null || messageObject.j1() <= 0) ? null : messageObject.k.fwd_from;
            if (cecVar != null) {
                ylc ylcVar = cecVar.from_id;
                if ((ylcVar instanceof qmc) && ylcVar.channel_id == jlbVar.id) {
                    int currentAccount = gz1Var.r.getCurrentAccount();
                    String str = gz1Var.y;
                    long E0 = n57.E0(messageObject.k);
                    int j1 = messageObject.j1();
                    long j3 = jlbVar.id;
                    int i3 = cecVar.channel_post;
                    int g = ab4.g(currentAccount);
                    long nextLong = Utilities.b.nextLong();
                    if (str.equals("saved")) {
                        db4Var = null;
                    } else {
                        db4Var = new db4(-j3, 0L, i3, "open_channel", null, str, null, g, nextLong);
                        db4Var.k = E0;
                        db4Var.l = j1;
                    }
                    if (db4Var != null) {
                        nf3 nf3Var = ab4.h;
                        ze zeVar = new ze(currentAccount, (Object) db4Var, (byte) 25);
                        nf3Var.b = bundle;
                        nf3Var.c = zeVar;
                    }
                }
            }
        }
        if (z) {
            o11 o11Var = ku1Var.Kc;
            if (o11Var != null) {
                o11Var.a(true);
                ku1Var.Kc = null;
            }
            if (nb2Var != null && nb2Var.getMessageObject() != null) {
                nq1Var2 = new nq1(ku1Var, nb2Var.getMessageObject().j1(), nb2Var, (byte) 0);
                ku1Var.Kc = nq1Var2;
                if (ku1Var.getMessagesController().C(bundle, ku1Var, nb2Var.getMessageObject(), nq1Var2)) {
                    return;
                }
                ku1 ku1Var2 = new ku1(bundle);
                if (nq1Var2 == null || i2 == 0) {
                    ku1Var.presentFragment(ku1Var2);
                    return;
                }
                nq1 nq1Var3 = nq1Var2;
                pm.i3(new h87((Object) this, (Object) nq1Var3, (Object) jlbVar, i2, (Object) ku1Var2, (byte) 9), 5000L);
                nq1Var3.d();
                return;
            }
            nq1Var = null;
            ku1Var.Kc = null;
        } else {
            nq1Var = null;
        }
        nq1Var2 = nq1Var;
        if (ku1Var.getMessagesController().C(bundle, ku1Var, nb2Var.getMessageObject(), nq1Var2)) {
        }
    }

    @Override // gb2
    public final int g0() {
        return this.a.k4;
    }

    @Override // gb2
    public final void g2(nb2 nb2Var) {
        n57 messageObject = nb2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    public final void h(nb2 nb2Var, w8d w8dVar) {
        if (w8dVar != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", w8dVar.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, nb2Var.getMessageObject(), null)) {
                eVar.presentFragment(new ku1(bundle));
            }
        }
    }

    @Override // gb2
    public final void h0(nb2 nb2Var) {
        n57 primaryMessageObject = nb2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.ud(primaryMessageObject, false);
    }

    @Override // gb2
    public final void h1(nb2 nb2Var, boolean z) {
        e(nb2Var, z, true, false);
    }

    public final void i(jlb jlbVar) {
        if (jlbVar != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", jlbVar.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override // gb2
    public final int i0(nb2 nb2Var) {
        nj8 nj8Var;
        ku1 ku1Var = this.a;
        if (!ku1Var.Nd.f || (nj8Var = ku1Var.Wd) == null || nj8Var.n != nb2Var || nj8Var.a.getWidth() <= 0) {
            return 0;
        }
        return ku1Var.Wd.a.getHeight();
    }

    @Override // gb2
    public final boolean i2() {
        ku1 ku1Var = this.a;
        return ku1Var.q1.getKeyboardHeight() + ku1Var.Xa >= pm.M(20.0f);
    }

    public final void j(w8d w8dVar, boolean z) {
        int i;
        int i2;
        int i3;
        if (w8dVar != null) {
            long j = w8dVar.id;
            if (j != 489000) {
                u9d u9dVar = w8dVar.photo;
                int i4 = 0;
                if (u9dVar == null || (u9dVar instanceof w9d)) {
                    z = false;
                }
                ku1 ku1Var = this.a;
                w8d w8dVar2 = ku1Var.f;
                if (w8dVar2 != null && w8dVar2.id == j && ku1Var.k4 == 0 && ku1Var.t1 != null) {
                    i3 = ((e) ku1Var).currentAccount;
                    if (ws0.l0(i3, w8dVar.id) != null) {
                        ku1Var.t1.e(false, false);
                        return;
                    }
                } else if (w8dVar.bot) {
                    i = ((e) ku1Var).currentAccount;
                    ws0 l0 = ws0.l0(i, w8dVar.id);
                    if (l0 != null) {
                        ku1Var.presentFragment(l0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", w8dVar.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                w8d w8dVar3 = ku1Var.f;
                if (w8dVar3 != null && w8dVar3.id == w8dVar.id) {
                    i4 = 1;
                }
                profileActivity.V3(i4);
                Activity parentActivity = ku1Var.getParentActivity();
                i2 = ((e) ku1Var).classGuid;
                pm.l3(parentActivity, i2);
                ku1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override // gb2
    public final void j0(nb2 nb2Var) {
        klb klbVar;
        ku1 ku1Var = this.a;
        if (ku1Var.getParentActivity() != null) {
            if (ku1Var.Ga == null) {
                s47 s47Var = new s47(ku1Var.getParentActivity());
                ku1Var.Ga = s47Var;
                ku1Var.q1.addView(s47Var, f2i.e(-1, -1, 48));
            }
            s47 s47Var2 = ku1Var.Ga;
            HashMap hashMap = (HashMap) s47Var2.d;
            ArrayList arrayList = (ArrayList) s47Var2.e;
            arrayList.clear();
            int i = s47Var2.c;
            yhf h = yhf.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.Z) {
                ArrayList arrayList2 = ut6.e0(i).m1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    z1d z1dVar = (z1d) obj;
                    long j2 = z1dVar.peer.user_id;
                    if (j2 != 0 && rd7.w1(i).b2(Long.valueOf(z1dVar.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = rd7.w1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                krb krbVar = (krb) arrayList4.get(i3);
                if (krbVar instanceof yrb) {
                    long j3 = krbVar.id;
                    if (j3 != j && !pth.B(j3)) {
                        if (pth.D(krbVar.id)) {
                            w8d b2 = rd7.w1(i).b2(Long.valueOf(krbVar.id));
                            if (b2 != null && !hif.v(b2) && !hif.z(b2) && !hif.C(b2.id)) {
                                int i4 = krbVar.folder_id;
                                long j4 = krbVar.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            jlb O0 = rd7.w1(i).O0(Long.valueOf(-krbVar.id));
                            if (O0 != null && !O0.forum && !lc2.r0(O0) && ((!O0.gigagroup || lc2.N(O0)) && (!lc2.T(O0) || O0.creator || (((klbVar = O0.admin_rights) != null && klbVar.post_messages) || O0.megagroup)))) {
                                int i5 = krbVar.folder_id;
                                long j5 = krbVar.id;
                                if (i5 == 1) {
                                    arrayList3.add(Long.valueOf(j5));
                                } else {
                                    arrayList.add(Long.valueOf(j5));
                                }
                            }
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
            String c = s47.c(nb2Var);
            if (c != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && pth.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                v29 v29Var = new v29(s47Var2, nb2Var, arrayList5, new u09(s47Var2, c, (byte) 13));
                v29Var.setBounds(0, 0, s47Var2.getMeasuredWidth(), s47Var2.getMeasuredHeight());
                v29Var.setCallback(s47Var2);
                if (hashMap.containsKey(c)) {
                    return;
                }
                hashMap.put(c, v29Var);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // gb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j1(nb2 nb2Var) {
        n57 messageObject;
        xfc xfcVar;
        int i;
        long j;
        i57 currentMessagesGroup = nb2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (n57) arrayList.get(0);
                n57 n57Var = messageObject;
                xfcVar = n57Var.k.replies;
                if (xfcVar == null) {
                    i = xfcVar.read_max_id;
                    j = xfcVar.channel_id;
                } else {
                    i = -1;
                    j = 0;
                }
                int i2 = i;
                long j2 = j;
                ku1 ku1Var = this.a;
                ku1Var.Aa(ku1Var.e.id, n57Var, n57Var.j1(), j2, i2, 0, null);
            }
        }
        messageObject = nb2Var.getMessageObject();
        n57 n57Var2 = messageObject;
        xfcVar = n57Var2.k.replies;
        if (xfcVar == null) {
        }
        int i22 = i;
        long j22 = j;
        ku1 ku1Var2 = this.a;
        ku1Var2.Aa(ku1Var2.e.id, n57Var2, n57Var2.j1(), j22, i22, 0, null);
    }

    @Override // gb2
    public final void j2(nb2 nb2Var, tr0 tr0Var) {
        a9c a9cVar;
        int i;
        int i2;
        n57 messageObject = nb2Var.getMessageObject();
        if (messageObject == null || (a9cVar = messageObject.k) == null) {
            return;
        }
        byte b = tr0Var.a;
        byte b2 = 1;
        ku1 ku1Var = this.a;
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    ku1Var.f6(nb2Var, true, false, nb2Var.getLastTouchX(), nb2Var.getLastTouchY(), true, false, true);
                    return;
                } else {
                    if (b == 4) {
                        ku1Var.k2.k(messageObject.g2(), true);
                        return;
                    }
                    return;
                }
            }
            if (a9cVar.suggested_post != null) {
                i = ((e) ku1Var).currentAccount;
                boolean A = lc2.A(i, ku1Var.e, 24);
                if (A) {
                    i2 = ((e) ku1Var).currentAccount;
                    lc2.A(i2, ku1Var.e, 5);
                }
                hi hiVar = new hi((Object) this, (Object) a9cVar, A, (Object) messageObject, (byte) 6);
                g1d g1dVar = a9cVar.suggested_post;
                ku1Var.z5(hiVar, wk.m(g1dVar != null ? g1dVar.price : null), !A);
                return;
            }
            return;
        }
        long n = pth.n(a9cVar.from_id);
        x0 x0Var = new x0(this, a9cVar, (byte) 29);
        Pattern pattern = sk.a;
        Activity parentActivity = ku1Var.getParentActivity();
        byte b3 = 0;
        gf gfVar = new gf(0, null, parentActivity);
        String M0 = md6.M0(2131743738, null);
        bf bfVar = gfVar.a;
        bfVar.V = M0;
        bfVar.X = pm.X2(md6.a0(null, null, 2131743737, rd7.w1(yhf.w0).E1(n, false)));
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        frameLayout.setClipChildren(false);
        EditText editText = new EditText(parentActivity);
        fwe.X(editText, eve.A6, null);
        editText.setHint(md6.M0(2131743736, null));
        fwe.D(editText, eve.B6, null);
        editText.setTextSize(1, 16.0f);
        editText.setBackground(eve.R(parentActivity));
        editText.setMaxLines(4);
        editText.setRawInputType(147457);
        editText.setImeOptions(6);
        editText.setFilters(new InputFilter[]{new lk(parentActivity)});
        editText.setPadding(md6.a0 ? pm.M(24.0f) : 0, pm.M(8.0f), md6.a0 ? 0 : pm.M(24.0f), pm.M(8.0f));
        editText.setSelection(editText.getText().toString().length());
        gfVar.n(frameLayout);
        gfVar.j(md6.M0(2131751527, null), new n(x0Var, editText, b2));
        gfVar.g(md6.M0(2131752532, null), null);
        bfVar.R = new qg(editText, b3);
        frameLayout.addView(editText, f2i.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
        editText.requestFocus();
        pm.i3(new b1(editText, (byte) 15), 100L);
        ku1Var.showDialog(bfVar);
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            fwe.X(textView, eve.k7, null);
        }
    }

    @Override // gb2
    public final tu1 k0() {
        return this.a.ad;
    }

    @Override // gb2
    public final boolean l() {
        return false;
    }

    @Override // gb2
    public final void n0(n57 n57Var) {
        this.a.s.put(n57Var, Boolean.TRUE);
    }

    @Override // gb2
    public final void p() {
        a.t();
        boolean z = i21.a;
        a.q();
        i4h.u(this.a.getParentActivity(), i21.g);
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x068d, code lost:
    
        if (r9.paid_reactions_available == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0693, code lost:
    
        if (r7.isEmpty() != false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x06cd, code lost:
    
        if (r5.f != null) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x06d5, code lost:
    
        if (lc2.p0(r5.e) == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x06db, code lost:
    
        if (r7.isEmpty() != false) goto L183;
     */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x09b3 A[LOOP:3: B:262:0x09b1->B:263:0x09b3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0a19  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0a33  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0ac0  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0954  */
    @Override // gb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p0(nb2 nb2Var, boc bocVar) {
        tk8 tk8Var;
        boc bocVar2;
        tk8 tk8Var2;
        ku1 ku1Var;
        qk8 qk8Var;
        n57 n57Var;
        bn0 bn0Var;
        qk8 qk8Var2;
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList;
        tk8 tk8Var3;
        ArrayList arrayList2;
        sl1 sl1Var;
        ku1 ku1Var2;
        n57 n57Var2;
        uv5 uv5Var;
        int size;
        int i;
        ViewGroup viewGroup;
        tk8 tk8Var4;
        boolean z4;
        w8d w8dVar;
        x8d x8dVar;
        nlb nlbVar;
        boolean z5;
        byte[] bArr;
        qk8 qk8Var3;
        coc cocVar;
        boolean z6;
        tk8 tk8Var5;
        ArrayList arrayList3;
        byte[] bArr2;
        boc bocVar3;
        boolean z7;
        String str;
        ArrayList<coc> arrayList4;
        qk8 qk8Var4;
        ku1 ku1Var3 = this.a;
        if (ku1Var3.getParentActivity() != null && ku1Var3.getParentActivity() != null) {
            yh5 yh5Var = ku1Var3.Q1;
            if (yh5Var != null && yh5Var.c0) {
                yh5Var.f(true);
            }
            us1 us1Var = ku1Var3.U1;
            if (us1Var != null && us1Var.c0) {
                us1Var.f(true);
            }
            n57 primaryMessageObject = nb2Var.getPrimaryMessageObject();
            fec r1 = n57.r1(primaryMessageObject);
            if (primaryMessageObject != null && (r1 instanceof bfc)) {
                ku1Var3.A5 = primaryMessageObject;
                ku1Var3.B5 = null;
                tk8 tk8Var6 = new tk8(ku1Var3.getParentActivity(), ku1Var3.getResourceProvider());
                byte[] bArr3 = bocVar.option;
                tk8Var6.P = nb2Var;
                tk8Var6.T = bArr3;
                n57 messageObject = nb2Var.getMessageObject();
                tk8Var6.L = messageObject;
                tk8Var6.M = messageObject != null && messageObject.c4();
                nb2 nb2Var2 = tk8Var6.P;
                byte b = 24;
                qk8 qk8Var5 = tk8Var6.d;
                if (nb2Var2 != null) {
                    tk8Var6.Q = ku1Var3.Y9 - pm.M(4.0f);
                    tk8Var6.R = nb2Var.h;
                    if (nb2Var.getParent() instanceof View) {
                        View view = (View) nb2Var.getParent();
                        tk8Var6.Q = view.getY() + tk8Var6.Q;
                        tk8Var6.R = view.getY() + tk8Var6.R;
                    }
                    int width = tk8Var6.P.getWidth();
                    int height = tk8Var6.P.getHeight();
                    tk8Var6.P.getHeight();
                    rk8 rk8Var = new rk8(tk8Var6, tk8Var6.getContext(), yhf.w0, tk8Var6.P.getResourcesProvider(), bArr3, width, height);
                    tk8Var = tk8Var6;
                    tk8Var.N = rk8Var;
                    tk8Var.P.r0(rk8Var);
                    tk8Var.N.s0(tk8Var.P);
                    tk8Var.N.setDelegate(new asi((byte) 24));
                    rk8 rk8Var2 = tk8Var.N;
                    n57 n57Var3 = tk8Var.L;
                    i57 currentMessagesGroup = tk8Var.P.getCurrentMessagesGroup();
                    nb2 nb2Var3 = tk8Var.P;
                    rk8Var2.P3(n57Var3, currentMessagesGroup, nb2Var3.I, nb2Var3.H, nb2Var3.J, false);
                    rk8 rk8Var3 = tk8Var.N;
                    rk8Var3.k6 = bArr3;
                    qk8Var5.addView(rk8Var3, new FrameLayout.LayoutParams(tk8Var.P.getWidth(), height, 51));
                    sk8 sk8Var = new sk8(tk8Var.getContext(), yhf.w0, tk8Var.P.getResourcesProvider(), width, height, (byte) 0);
                    tk8Var.O = sk8Var;
                    tk8Var.P.t0(sk8Var);
                    tk8Var.P.r0(tk8Var.O);
                    tk8Var.O.s0(tk8Var.P);
                    tk8Var.O.setDelegate(new cri(b));
                    sk8 sk8Var2 = tk8Var.O;
                    n57 n57Var4 = tk8Var.L;
                    i57 currentMessagesGroup2 = tk8Var.P.getCurrentMessagesGroup();
                    nb2 nb2Var4 = tk8Var.P;
                    sk8Var2.P3(n57Var4, currentMessagesGroup2, nb2Var4.I, nb2Var4.H, nb2Var4.J, false);
                    qk8Var5.addView(tk8Var.O, new FrameLayout.LayoutParams(tk8Var.P.getWidth(), height, 51));
                } else {
                    tk8Var = tk8Var6;
                }
                lr1 lr1Var = tk8Var.f;
                lr1Var.bringToFront();
                qk8 qk8Var6 = tk8Var.e;
                qk8Var6.bringToFront();
                tk8Var.n.bringToFront();
                lr1Var.w(false);
                Activity activity = tk8Var.a;
                View view2 = new View(activity);
                ave aveVar = tk8Var.b;
                uv5 J = uv5.J(qk8Var5, aveVar, view2, true);
                bfc bfcVar = (bfc) n57.r1(tk8Var.L);
                tk8Var.Z = n57.k5(bfcVar);
                int i2 = 0;
                while (true) {
                    if (i2 >= bfcVar.poll.answers.size()) {
                        bocVar2 = null;
                        break;
                    }
                    if (Arrays.equals(bfcVar.poll.answers.get(i2).option, bArr3)) {
                        bocVar2 = bfcVar.poll.answers.get(i2);
                        break;
                    }
                    i2++;
                }
                bn0 bn0Var2 = tk8Var.K;
                if (bocVar2 != null) {
                    aoc aocVar = bfcVar.poll;
                    boolean z8 = (aocVar.closed || aocVar.revoting_disabled) ? false : true;
                    boolean z9 = aocVar.multiple_choice;
                    ArrayList arrayList5 = new ArrayList();
                    ioc iocVar = bfcVar.results;
                    if (iocVar == null || (arrayList4 = iocVar.results) == null) {
                        z5 = z9;
                        bArr = bArr3;
                        qk8Var3 = qk8Var5;
                        cocVar = null;
                        z6 = false;
                    } else {
                        int size2 = arrayList4.size();
                        z5 = z9;
                        int i3 = 0;
                        z6 = false;
                        coc cocVar2 = null;
                        while (i3 < size2) {
                            coc cocVar3 = arrayList4.get(i3);
                            int i4 = i3 + 1;
                            coc cocVar4 = cocVar3;
                            ArrayList<coc> arrayList6 = arrayList4;
                            boolean equals = Arrays.equals(cocVar4.option, bArr3);
                            if (equals) {
                                cocVar2 = cocVar4;
                            }
                            byte[] bArr4 = bArr3;
                            if (cocVar4.chosen) {
                                if (equals) {
                                    z6 = true;
                                }
                                ArrayList<boc> arrayList7 = bfcVar.poll.answers;
                                int size3 = arrayList7.size();
                                qk8Var4 = qk8Var5;
                                int i5 = 0;
                                while (i5 < size3) {
                                    boc bocVar4 = arrayList7.get(i5);
                                    int i6 = i5 + 1;
                                    ArrayList<boc> arrayList8 = arrayList7;
                                    boc bocVar5 = bocVar4;
                                    int i7 = size3;
                                    if (Arrays.equals(bocVar5.option, cocVar4.option)) {
                                        arrayList5.add(bocVar5);
                                    }
                                    size3 = i7;
                                    arrayList7 = arrayList8;
                                    i5 = i6;
                                }
                            } else {
                                qk8Var4 = qk8Var5;
                            }
                            arrayList4 = arrayList6;
                            i3 = i4;
                            bArr3 = bArr4;
                            qk8Var5 = qk8Var4;
                        }
                        bArr = bArr3;
                        qk8Var3 = qk8Var5;
                        cocVar = cocVar2;
                    }
                    if (cocVar == null || cocVar.voters <= 0 || !n57.A(bfcVar)) {
                        tk8Var5 = tk8Var;
                        arrayList3 = arrayList5;
                        n57Var = primaryMessageObject;
                        bArr2 = bArr;
                        qk8Var = qk8Var3;
                    } else {
                        r69 r69Var = new r69(ku1Var3.getCurrentAccount(), aveVar, activity);
                        uv5 M = J.M();
                        M.W(eve.q1(0.06f, eve.u0(eve.y8, aveVar)));
                        rm0 k = n3h.k(aveVar);
                        View view3 = M.I;
                        arrayList3 = arrayList5;
                        byte b2 = 0;
                        if (view3 != null) {
                            zm0 c = bn0Var2.c(view3, null, false);
                            c.q(k);
                            view3.setBackground(c);
                        }
                        M.b(R.drawable.ic_ab_back, md6.M0(2131753710, null), new io1(J, b2), false);
                        M.k();
                        tk8Var5 = tk8Var;
                        n57Var = primaryMessageObject;
                        byte[] bArr5 = bArr;
                        qk8Var = qk8Var3;
                        View a = r69Var.a(ku1Var3, n57.E0(tk8Var.L.k), tk8Var.L.j1(), bArr5, cocVar.voters, new m55((Object) tk8Var, (Object) ku1Var3, (byte) 23));
                        ku1Var3 = ku1Var3;
                        bArr2 = bArr5;
                        M.q(a);
                        r69Var.setMinimumHeight(pm.M(48.0f));
                        r69Var.setText(md6.G(cocVar.voters, "PollVotesCount", new Object[0]));
                        r69Var.a.d(cocVar.recent_voters, false);
                        r69Var.setLayoutParams(f2i.o(-1, 48));
                        int i8 = eve.C5;
                        km9 W = eve.W(eve.v0(null, i8, false), 12, 0);
                        bwe M2 = fwe.M(i8);
                        r69Var.setBackground(W);
                        fwe.j(r69Var, W, null, M2, null);
                        r69Var.setOnClickListener(new iv5(J, M, (byte) 26));
                        J.q(r69Var);
                        J.k();
                    }
                    if (!z8) {
                        ku1Var = ku1Var3;
                        bocVar3 = bocVar2;
                        tk8Var2 = tk8Var5;
                    } else if (z6) {
                        CharSequence M0 = md6.M0(2131743175, null);
                        boc bocVar6 = bocVar2;
                        tk8Var2 = tk8Var5;
                        Runnable nk8Var = new nk8(tk8Var2, z5, ku1Var3, arrayList3, bocVar6);
                        ku1Var = ku1Var3;
                        bocVar3 = bocVar6;
                        J.b(R.drawable.msg_unvote, M0, nk8Var, false);
                    } else {
                        ku1Var = ku1Var3;
                        bocVar3 = bocVar2;
                        tk8Var2 = tk8Var5;
                        if (b7i.a(tk8Var2.L) == 0) {
                            J.b(R.drawable.msg_select, md6.M0(2131746687, null), new nk8(tk8Var2, z5, bocVar3, ku1Var, arrayList3), false);
                        }
                    }
                    byte b3 = 22;
                    if (ku1Var.U4()) {
                        J.b(R.drawable.menu_reply, md6.M0(2131746701, null), new uv7(tk8Var2, ku1Var, bocVar3, b3), false);
                    }
                    if (n57.E0(tk8Var2.L.k) >= 0 || bocVar3.option == null) {
                        bn0Var = bn0Var2;
                        z7 = false;
                        str = null;
                    } else {
                        rd7 w1 = rd7.w1(tk8Var2.L.K1);
                        bn0Var = bn0Var2;
                        String q = pth.q(w1.f2(n57.E0(tk8Var2.L.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(w1.S2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-n57.E0(tk8Var2.L.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(tk8Var2.L.j1());
                        sb.append("?option=");
                        sb.append(new String(Base64.encode(bocVar3.option, 9)));
                        String sb2 = sb.toString();
                        str = null;
                        CharSequence M02 = md6.M0(2131751685, null);
                        Runnable j58Var = new j58(tk8Var2, sb2, b3);
                        z7 = false;
                        J.b(R.drawable.msg_link, M02, j58Var, false);
                    }
                    J.b(R.drawable.msg_copy, md6.M0(2131751690, str), new j58(tk8Var2, bocVar3, (byte) 23), z7);
                    ylc ylcVar = bocVar3.added_by;
                    if (ylcVar != null) {
                        long n = pth.n(ylcVar);
                        long e = yhf.h(tk8Var2.L.K1).e();
                        ku1 ku1Var4 = ku1Var;
                        long currentTime = ConnectionsManager.getInstance(tk8Var2.L.K1).getCurrentTime();
                        long g = rd7.w1(tk8Var2.L.K1).r4.c0.g(TimeUnit.SECONDS) + bocVar3.date;
                        if (!n57.z3(tk8Var2.L.k)) {
                            aoc aocVar2 = bfcVar.poll;
                            if (!aocVar2.closed && (aocVar2.creator || (n == e && currentTime < g))) {
                                J.b(R.drawable.msg_delete, md6.M0(2131751521, null), new j58(tk8Var2, bArr2, (byte) 24), true);
                            }
                        }
                        J.k();
                        TLObject f2 = rd7.w1(tk8Var2.L.K1).f2(n);
                        SpannableStringBuilder W2 = pm.W2(md6.V(null, null, 2131746712, pth.t(f2), md6.x(bocVar3.date, true)));
                        ku1Var = ku1Var4;
                        vd6 vd6Var = new vd6((Object) tk8Var2, n, (Object) ku1Var, (byte) 25);
                        Context context = J.e;
                        FrameLayout frameLayout = new FrameLayout(context);
                        int i9 = eve.c6;
                        ave aveVar2 = J.d;
                        km9 W3 = eve.W(eve.u0(i9, aveVar2), 0, 12);
                        bwe M3 = fwe.M(i9);
                        frameLayout.setBackground(W3);
                        fwe.j(frameLayout, W3, null, M3, aveVar2);
                        vf0 vf0Var = new vf0(context);
                        vf0Var.setRoundRadius(pm.M(17.0f));
                        md0 md0Var = new md0((ave) null);
                        md0Var.n(f2);
                        vf0Var.h(f2, md0Var);
                        frameLayout.addView(vf0Var, f2i.d(34, 34.0f, 51, 13.0f, 11.0f, 0.0f, 11.0f));
                        TextView textView = new TextView(context);
                        fwe.X(textView, eve.d5, aveVar2);
                        textView.setTextSize(1, 14.0f);
                        textView.setText(W2);
                        textView.setMaxWidth(pm.M(150.0f));
                        textView.setLineSpacing(pm.M(3.0f), 1.0f);
                        frameLayout.addView(textView, f2i.d(-2, -2.0f, 55, 59.0f, 8.0f, 16.0f, 0.0f));
                        frameLayout.setOnClickListener(new iv5(J, vd6Var, (byte) 1));
                        J.r(frameLayout, f2i.o(-1, -2));
                    }
                } else {
                    tk8Var2 = tk8Var;
                    ku1Var = ku1Var3;
                    qk8Var = qk8Var5;
                    n57Var = primaryMessageObject;
                    bn0Var = bn0Var2;
                }
                J.W(eve.q1(0.06f, eve.u0(eve.y8, aveVar)));
                bn0 bn0Var3 = bn0Var;
                J.T(bn0Var3, n3h.k(aveVar), false);
                J.b0();
                ViewGroup viewGroup2 = J.H;
                tk8Var2.V = viewGroup2;
                viewGroup2.setPivotX(0.0f);
                tk8Var2.V.setPivotY(0.0f);
                qk8Var6.addView(tk8Var2.V, f2i.e(-2, -2, 51));
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ku1Var.Q6(n57Var, arrayList9, arrayList10, arrayList11);
                sl1 sl1Var2 = new sl1(ku1Var, (byte) 11);
                n57 n57Var5 = tk8Var2.L;
                ArrayList arrayList12 = ku1Var.getMediaDataController().n;
                boolean z10 = (ku1Var.B() || ku1Var.f8() || ku1Var.f != null || !n57Var5.H2() || (lc2.T(ku1Var.e) && !ku1Var.e.megagroup) || lc2.p0(ku1Var.e) || arrayList12.isEmpty() || !n57Var5.k.reactions.can_see_list || n57Var5.y4()) ? false : true;
                if (n57Var5.y3()) {
                    qk8Var2 = qk8Var6;
                    nlb P0 = ku1Var.getMessagesController().P0(-n57Var5.d1());
                    if (P0 != null) {
                        if (!ku1Var.B()) {
                            if (ku1Var.k4 != 5) {
                                if (!ku1Var.f8()) {
                                    if (n57Var5.q4()) {
                                        if (P0.available_reactions instanceof hob) {
                                        }
                                    }
                                }
                            }
                        }
                        z = false;
                    }
                    z = true;
                } else {
                    qk8Var2 = qk8Var6;
                    if (!n57Var5.y4() && ku1Var.k4 != 5 && !ku1Var.B() && !ku1Var.f8() && n57Var5.q4()) {
                        if ((r9 = ku1Var.y8) != null) {
                        }
                    }
                    z = false;
                }
                boolean z11 = z;
                boolean z12 = (z10 || ku1Var.f8() || ku1Var.e == null || !n57Var5.c4() || !n57Var5.D4() || n57Var5.m3() || n57Var5.B4() || n57Var5.A4() || n57Var5.k.media_unread || n57Var5.T4() || ConnectionsManager.getInstance(ku1Var.getCurrentAccount()).getCurrentTime() - n57Var5.k.date >= ku1Var.getMessagesController().r4.g1.f() || (!lc2.n0(ku1Var.e) && lc2.T(ku1Var.e)) || (nlbVar = ku1Var.y8) == null || nlbVar.participants_count > ku1Var.getMessagesController().r4.f1.f() || (n57Var5.k.action instanceof x9c) || ku1Var.k4 == 3 || !n57Var5.z() || lc2.p0(ku1Var.e)) ? false : true;
                if (ku1Var.e == null || n57Var5.b4() || !lc2.p0(ku1Var.e) || !lc2.A(ku1Var.getCurrentAccount(), ku1Var.e, 24)) {
                    z2 = z11;
                } else {
                    z2 = z11;
                    long j = ku1Var.e.linked_monoforum_id;
                    n57Var5.d1();
                }
                if (!z10 && ku1Var.e == null && ku1Var.h == null && (w8dVar = ku1Var.f) != null && !hif.D(w8dVar) && !hif.B(ku1Var.f) && !hif.u(ku1Var.f)) {
                    w8d w8dVar2 = ku1Var.f;
                    if (!w8dVar2.bot && !hif.C(w8dVar2.id) && (((x8dVar = ku1Var.z8) == null || !x8dVar.read_dates_private) && !ku1Var.f8() && n57Var5.c4() && n57Var5.D4() && !n57Var5.m3() && !n57Var5.B4() && !n57Var5.A4() && !n57Var5.k.media_unread && !n57Var5.T4() && ku1Var.getConnectionsManager().getCurrentTime() - n57Var5.k.date < ku1Var.getMessagesController().r4.h1.f() && !(n57Var5.k.action instanceof x9c))) {
                        z3 = true;
                        w8d w8dVar3 = ku1Var.f;
                        boolean z13 = ((w8dVar3 == null && (hif.B(w8dVar3) || hif.u(ku1Var.f))) || ku1Var.f8() || !n57Var5.l3() || (n57Var5.k.action instanceof x9c)) ? false : true;
                        uv5 J2 = uv5.J(qk8Var, ku1Var.getResourceProvider(), null, !z10 || z12);
                        if (z12) {
                            arrayList = arrayList10;
                            tk8Var3 = tk8Var2;
                            arrayList2 = arrayList11;
                            sl1Var = sl1Var2;
                            ku1Var2 = ku1Var;
                            n57Var2 = n57Var5;
                            uv5Var = J2;
                            if (z3) {
                                uv5Var.r(new m67(tk8Var3.getContext(), 0, n57Var2, new lk8(tk8Var3, (byte) 1), tk8Var3.b), f2i.o(-1, 36));
                                uv5Var.k();
                            } else if (z13) {
                                uv5Var.r(new m67(tk8Var3.getContext(), 1, n57Var2, new lk8(tk8Var3, (byte) 2), tk8Var3.b), f2i.o(-1, 36));
                                uv5Var.k();
                            }
                        } else {
                            s67 s67Var = new s67(tk8Var2.getContext(), ku1Var.getCurrentAccount(), n57Var5, ku1Var.e);
                            FrameLayout frameLayout2 = new FrameLayout(tk8Var2.getContext());
                            frameLayout2.addView(s67Var, f2i.c(36.0f, -1));
                            uv5 M4 = J2.M();
                            c8 c8Var = new c8(0, tk8Var2.b, tk8Var2.getContext(), true, false);
                            c8Var.setItemHeight(44);
                            c8Var.k(md6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                            tk8 tk8Var7 = tk8Var2;
                            c8Var.getTextView().setPadding(md6.a0 ? 0 : pm.M(40.0f), 0, md6.a0 ? pm.M(40.0f) : 0, 0);
                            FrameLayout frameLayout3 = new FrameLayout(tk8Var7.getContext());
                            n57Var2 = n57Var5;
                            LinearLayout linearLayout = new LinearLayout(tk8Var7.getContext());
                            fwe.h(eve.A8, aveVar, linearLayout);
                            linearLayout.setOrientation(1);
                            ku1 ku1Var5 = ku1Var;
                            a89 a2 = s67Var.a();
                            frameLayout3.addView(c8Var);
                            linearLayout.addView(frameLayout3);
                            linearLayout.addView(new l8(tk8Var7.getContext(), aveVar), f2i.o(-1, 8));
                            frameLayout3.setOnClickListener(new ok8(J2, (byte) 0));
                            sl1Var = sl1Var2;
                            arrayList2 = arrayList11;
                            arrayList = arrayList10;
                            ku1Var2 = ku1Var5;
                            uv5Var = J2;
                            tk8Var3 = tk8Var7;
                            s67Var.setOnClickListener(new pk8(tk8Var7, s67Var, ku1Var2, a2, linearLayout, J2, M4, (byte) 0));
                            linearLayout.addView(a2, f2i.o(-1, -2));
                            M4.q(linearLayout);
                            uv5Var.q(frameLayout2);
                            uv5Var.k();
                        }
                        size = arrayList9.size();
                        for (i = 0; i < size; i++) {
                            uv5Var.b(((Integer) arrayList9.get(i)).intValue(), (CharSequence) arrayList.get(i), new x65((Object) tk8Var3, (Object) sl1Var, ((Integer) arrayList2.get(i)).intValue(), (byte) 28), false);
                        }
                        uv5Var.W(eve.q1(0.06f, eve.u0(eve.y8, aveVar)));
                        uv5Var.T(bn0Var3, n3h.k(aveVar), false);
                        uv5Var.b0();
                        ViewGroup viewGroup3 = uv5Var.H;
                        tk8Var3.X = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        tk8Var3.X.setPivotY(0.0f);
                        ViewGroup viewGroup4 = qk8Var2;
                        viewGroup4.addView(tk8Var3.X, f2i.e(-2, -2, 51));
                        viewGroup = tk8Var3.X;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new ws7(tk8Var3, (byte) 21));
                            tk8Var3.X.setOnTouchListener(new d7(tk8Var3, (byte) 13));
                        }
                        if (z2) {
                            tk8Var4 = tk8Var3;
                            z4 = true;
                        } else {
                            ku1 ku1Var6 = ku1Var2;
                            o59 o59Var = new o59((ku1Var2.getUserConfig().e() > ku1Var2.a() ? 1 : (ku1Var2.getUserConfig().e() == ku1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, ku1Var2.getCurrentAccount(), tk8Var3.b, tk8Var3.getContext(), ku1Var6);
                            o59Var.a = true;
                            o59Var.setPadding(pm.M(4.0f) + (md6.a0 ? 0 : 24), pm.M(4.0f), pm.M(4.0f) + (md6.a0 ? 24 : 0), pm.M(22.0f));
                            tk8Var4 = tk8Var3;
                            n57 n57Var6 = n57Var2;
                            o59Var.setDelegate(new m7g(tk8Var4, ku1Var6, n57Var6, o59Var, false, (byte) 15));
                            tk8Var4.U = o59Var;
                            viewGroup4.addView(o59Var, f2i.e(-2, (int) ((o59Var.getTopOffset() / pm.p) + 52.0f + 22.0f), 51));
                            nlb nlbVar2 = ku1Var6.y8;
                            z4 = true;
                            o59Var.m(n57Var6, nlbVar2, true);
                            tk8Var4.U.setTransitionProgress(1.0f);
                        }
                        tk8Var4.e();
                        tk8Var4.i0 = new nt1(this, (byte) 5);
                        tk8Var4.show();
                        return z4;
                    }
                }
                z3 = false;
                w8d w8dVar32 = ku1Var.f;
                if (w8dVar32 == null) {
                }
                uv5 J22 = uv5.J(qk8Var, ku1Var.getResourceProvider(), null, !z10 || z12);
                if (z12) {
                }
                size = arrayList9.size();
                while (i < size) {
                }
                uv5Var.W(eve.q1(0.06f, eve.u0(eve.y8, aveVar)));
                uv5Var.T(bn0Var3, n3h.k(aveVar), false);
                uv5Var.b0();
                ViewGroup viewGroup32 = uv5Var.H;
                tk8Var3.X = viewGroup32;
                viewGroup32.setPivotX(0.0f);
                tk8Var3.X.setPivotY(0.0f);
                ViewGroup viewGroup42 = qk8Var2;
                viewGroup42.addView(tk8Var3.X, f2i.e(-2, -2, 51));
                viewGroup = tk8Var3.X;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z2) {
                }
                tk8Var4.e();
                tk8Var4.i0 = new nt1(this, (byte) 5);
                tk8Var4.show();
                return z4;
            }
        }
        return false;
    }

    @Override // gb2
    public final void p1(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        ku1 ku1Var = this.a;
        if (ku1Var.l8()) {
            return;
        }
        ixb ixbVar = (ixb) ovd.b(keyboardButtonProto, ixb.class);
        if (ku1Var.getParentActivity() != null) {
            if (ku1Var.h1.getVisibility() != 0 || ixbVar != null || ovd.d(keyboardButtonProto, hxb.class) || ovd.d(keyboardButtonProto, dxb.class) || ovd.d(keyboardButtonProto, gxb.class) || ovd.d(keyboardButtonProto, cxb.class) || ovd.d(keyboardButtonProto, jxb.class) || ovd.d(keyboardButtonProto, kxb.class) || ovd.d(keyboardButtonProto, mib.class) || ovd.d(keyboardButtonProto, exb.class)) {
                pr1 pr1Var = ku1Var.e0;
                n57 messageObject = nb2Var.getMessageObject();
                n57 messageObject2 = nb2Var.getMessageObject();
                mq1 mq1Var = null;
                String str = ixbVar != null ? ixbVar.url : null;
                o11 o11Var = ku1Var.Kc;
                if (o11Var != null) {
                    o11Var.a(true);
                    ku1Var.Kc = null;
                }
                if (str == null || nb2Var.getMessageObject() == null) {
                    ku1Var.Kc = null;
                } else {
                    mq1Var = new mq1(ku1Var, nb2Var.getMessageObject().j1(), str, nb2Var, (byte) 1);
                    ku1Var.Kc = mq1Var;
                }
                pr1Var.w0(keyboardButtonProto, messageObject, messageObject2, mq1Var);
            }
        }
    }

    @Override // gb2
    public final void p2() {
        ave aveVar;
        ku1 ku1Var = this.a;
        if (ku1Var.q1 == null || ku1Var.getParentActivity() == null) {
            return;
        }
        Context context = ku1Var.q1.getContext();
        aveVar = ((e) ku1Var).resourceProvider;
        pf5.V0(context, ku1Var, aveVar, null);
    }

    @Override // gb2
    public final void q(nb2 nb2Var, aqc aqcVar, boolean z, float f, float f2) {
        this.a.v6(nb2Var, aqcVar, z, f, f2);
    }

    @Override // gb2
    public final void q1(nb2 nb2Var, boc bocVar, fec fecVar, int i) {
        ArrayList arrayList;
        int i2;
        dsb dsbVar;
        int i3;
        ioc iocVar;
        fec fecVar2;
        dsb dsbVar2;
        int i4;
        dsb dsbVar3;
        int i5;
        int i6;
        int i7;
        long j;
        long j2;
        long j3;
        int i8;
        ave aveVar;
        ave aveVar2;
        h1d h1dVar;
        n57 messageObject = nb2Var.getMessageObject();
        fec r1 = n57.r1(messageObject);
        if (fecVar == null || messageObject == null || !(r1 instanceof bfc)) {
            return;
        }
        bfc bfcVar = (bfc) r1;
        xcd xcdVar = fecVar.webpage;
        if (xcdVar != null) {
            c2(nb2Var, xcdVar, xcdVar.url, fecVar.safe);
            return;
        }
        dwb dwbVar = fecVar.geo;
        int i9 = -1;
        boolean z = false;
        ku1 ku1Var = this.a;
        if (dwbVar != null) {
            if (pm.L1(ku1Var)) {
                vt1 vt1Var = new vt1(3);
                aveVar2 = ((e) ku1Var).resourceProvider;
                vt1Var.setResourceProvider(aveVar2);
                lgc lgcVar = new lgc();
                lgcVar.local_id = -1;
                lgcVar.peer_id = ku1Var.getMessagesController().C1(ku1Var.a());
                pec pecVar = new pec();
                pecVar.geo = fecVar.geo;
                String str = fecVar.address;
                if (str == null) {
                    str = (bocVar == null || (h1dVar = bocVar.text) == null) ? "" : h1dVar.text;
                }
                pecVar.address = str;
                lgcVar.media = pecVar;
                vt1Var.Y0 = false;
                vt1Var.O0(new n57(yhf.w0, lgcVar, false, false));
                ku1Var.presentFragment(vt1Var);
                return;
            }
            return;
        }
        if (n57.Z2(fecVar.document)) {
            aw2.e().m(ku1Var.getParentActivity());
            aw2.e().l(new f8a(this, bfcVar, bocVar, nb2Var));
            aw2 e = aw2.e();
            dsb dsbVar4 = fecVar.document;
            int i10 = n57.T2(dsbVar4) ? 2 : 0;
            n57 messageObject2 = nb2Var.getMessageObject();
            aveVar = ((e) ku1Var).resourceProvider;
            e.j(dsbVar4, null, "", null, null, i10, false, messageObject2, aveVar, jq7.d3);
            return;
        }
        boolean z2 = true;
        if (n57.X3(fecVar.document)) {
            n57 n57Var = MediaController.x().y0;
            if (MediaController.x().H(messageObject) && n57Var != null) {
                if (n57Var.m0 == (i == -3)) {
                    if (MediaController.x().G()) {
                        MediaController.x().Q(n57Var);
                        return;
                    } else {
                        MediaController.x().P(n57Var, true);
                        return;
                    }
                }
            }
            a9c a9cVar = messageObject.k;
            lgc V5 = ku1.V5(a9cVar);
            V5.media = fecVar;
            V5.attachPath = i88.Z(i, a9cVar);
            ArrayList arrayList2 = new ArrayList();
            i8 = ((e) ku1Var).currentAccount;
            n57 n57Var2 = new n57(i8, V5, false, true);
            n57Var2.m0 = i == -3;
            arrayList2.add(n57Var2);
            if (MediaController.x().H(messageObject)) {
                MediaController.x().l(false, true, false, false);
            }
            MediaController.x().m0(arrayList2, n57Var2, 0L, true, null, 0L);
            return;
        }
        dsb dsbVar5 = fecVar.document;
        if (dsbVar5 != null && !n57.Y4(dsbVar5)) {
            i6 = ((e) ku1Var).currentAccount;
            dsb dsbVar6 = fecVar.document;
            wd4 wd4Var = new wd4(i6, messageObject, dsbVar6, i88.Z(i, messageObject.k));
            if (wd4Var.g) {
                sc4.I(i6).g(dsbVar6);
                wd4Var.a();
                nb2Var.V();
                return;
            }
            if (!wd4Var.f) {
                sc4.I(i6).a0(dsbVar6, messageObject, 2, 0);
                wd4Var.a();
                nb2Var.V();
                return;
            }
            a9c a9cVar2 = messageObject.k;
            lgc V52 = ku1.V5(a9cVar2);
            V52.media = fecVar;
            V52.attachPath = i88.Z(i, a9cVar2);
            i7 = ((e) ku1Var).currentAccount;
            ms0 ms0Var = new ms0(i7, (a9c) V52, z, z2, (byte) 4);
            if (!n57.y(fecVar.document)) {
                try {
                    pm.v2(ms0Var, ku1Var.getParentActivity(), ku1Var.Na, false);
                    return;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    ku1Var.L4(ms0Var);
                    return;
                }
            }
            PhotoViewer.s0().U1(null, ku1Var, ku1Var.Na);
            PhotoViewer s0 = PhotoViewer.s0();
            if (ms0Var.D != 0) {
                j = ku1Var.q6;
                j2 = ku1Var.i7;
                j3 = ku1Var.b();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            s0.m1(ms0Var, ku1Var, j, j2, j3, ku1Var.pb);
            return;
        }
        a9c a9cVar3 = messageObject.k;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        fec fecVar3 = bfcVar.attached_media;
        if (fecVar3 != null && fecVar3.geo == null && ((dsbVar3 = fecVar3.document) == null || n57.Y4(dsbVar3))) {
            i2 = fecVar3 == fecVar ? arrayList4.size() : -1;
            lgc V53 = ku1.V5(a9cVar3);
            V53.media = fecVar3;
            V53.attachPath = i88.Z(-2, a9cVar3);
            i5 = ((e) ku1Var).currentAccount;
            arrayList = arrayList4;
            arrayList.add(new ms0(i5, (a9c) V53, z, z2, (byte) 1));
            arrayList3.add(-2);
        } else {
            arrayList = arrayList4;
            i2 = -1;
        }
        if (messageObject.L0 && (iocVar = bfcVar.results) != null && (fecVar2 = iocVar.solution_media) != null && fecVar2.geo == null && ((dsbVar2 = fecVar2.document) == null || n57.Y4(dsbVar2))) {
            if (fecVar2 == fecVar) {
                i2 = arrayList.size();
            }
            lgc V54 = ku1.V5(a9cVar3);
            V54.media = fecVar2;
            V54.attachPath = i88.Z(-3, a9cVar3);
            ioc iocVar2 = bfcVar.results;
            V54.message = iocVar2.solution;
            V54.entities = iocVar2.solution_entities;
            i4 = ((e) ku1Var).currentAccount;
            arrayList.add(new ms0(i4, (a9c) V54, z, z2, (byte) 2));
            arrayList3.add(-3);
        }
        dj0.c(bfcVar.poll, ku1Var.getUserConfig().e());
        aoc aocVar = bfcVar.poll;
        ArrayList<boc> arrayList5 = aocVar.shuffled_answers;
        if (arrayList5 == null) {
            arrayList5 = aocVar.answers;
        }
        int i11 = 0;
        int i12 = i2;
        while (i11 < arrayList5.size()) {
            boc bocVar2 = arrayList5.get(i11);
            fec fecVar4 = bocVar2.media;
            if (fecVar4 != null && fecVar4.geo == null && ((dsbVar = fecVar4.document) == null || n57.Y4(dsbVar))) {
                if (bocVar2.unshuffled_index == i) {
                    i12 = arrayList.size();
                }
                lgc V55 = ku1.V5(a9cVar3);
                V55.media = fecVar4;
                h1d h1dVar2 = bocVar2.text;
                V55.message = h1dVar2.text;
                V55.entities = h1dVar2.entities;
                V55.attachPath = i88.Z(bocVar2.unshuffled_index, a9cVar3);
                i3 = ((e) ku1Var).currentAccount;
                arrayList.add(new ms0(i3, (a9c) V55, z, z2, (byte) 3));
                arrayList3.add(Integer.valueOf(bocVar2.unshuffled_index));
            }
            i11++;
            i9 = -1;
        }
        if (i12 <= i9 || arrayList.isEmpty()) {
            return;
        }
        messageObject.s0 = arrayList3;
        PhotoViewer.s0().U1(null, ku1Var, ku1Var.Na);
        PhotoViewer.s0().o1(arrayList, i12, ku1Var.a(), 0L, 0L, ku1Var.qb);
    }

    @Override // gb2
    public final boolean q2(pn pnVar) {
        a5c n1;
        int i;
        ku1 ku1Var = this.a;
        if (!ku1Var.getMessagesController().R3() && pnVar != null && !pnVar.standard) {
            long documentId = pnVar.getDocumentId();
            dsb dsbVar = pnVar.document;
            if (dsbVar == null) {
                i = ((e) ku1Var).currentAccount;
                dsbVar = en.e(i, documentId);
            }
            if (dsbVar != null && (n1 = n57.n1(dsbVar)) != null) {
                ut6.e0(yhf.w0).o0(n1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(n1);
                wy3 wy3Var = new wy3(ku1Var, ku1Var.getParentActivity(), ku1Var.Na, arrayList);
                py3 py3Var = wy3Var.o1;
                py3Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(py3Var);
                py3Var.r = imageReceiver;
                if (py3Var.d) {
                    imageReceiver.H();
                }
                py3Var.s = true;
                py3Var.w.f(true, 1.0f);
                py3Var.r.X(vo5.b(dsbVar), "140_140", vo5.c(sc4.y(dsbVar.thumbs, 90, false, null, false), dsbVar), "140_140", iuh.f(dsbVar.thumbs, eve.g6, 0.2f, true), 0L, null, null, 0);
                py3Var.r.k0(7);
                ImageReceiver imageReceiver2 = py3Var.r;
                imageReceiver2.y0 = true;
                imageReceiver2.x0 = true;
                imageReceiver2.L(1);
                ImageReceiver imageReceiver3 = py3Var.r;
                imageReceiver3.A0 = true;
                imageReceiver3.n0(py3Var);
                boolean g8 = ku1Var.g8();
                wy3Var.j0 = g8;
                wy3Var.h = g8;
                ku1Var.showDialog(wy3Var);
                return true;
            }
        }
        return false;
    }

    @Override // gb2
    public final void r1(nb2 nb2Var) {
        int i;
        int i2;
        fr1 fr1Var;
        n57 primaryMessageObject = nb2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.l3 = !primaryMessageObject.l3;
            primaryMessageObject.M1 = true;
            ku1 ku1Var = this.a;
            cr1 cr1Var = ku1Var.E0;
            if (cr1Var != null && (fr1Var = ku1Var.G0) != null && fr1Var.y < 0) {
                for (int childCount = cr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = ku1Var.E0.getChildAt(childCount);
                    ku1Var.E0.getClass();
                    i = RecyclerView.U(childAt);
                    if (i >= 0 && kmh.d(childAt)) {
                        i2 = ku1Var.r7(childAt);
                        break;
                    }
                }
            }
            i = -1;
            i2 = 0;
            ku1Var.ud(primaryMessageObject, false);
            yh5 yh5Var = ku1Var.T1;
            if (yh5Var != null) {
                yh5Var.f(true);
            }
            if (i < 0 || nb2Var.getCurrentMessagesGroup() != null) {
                return;
            }
            ku1Var.G0.g1(i, i2);
        }
    }

    @Override // gb2
    public final void s(nb2 nb2Var) {
        ku1 ku1Var = this.a;
        ku1Var.getNotificationCenter().k(jq7.t3, Long.valueOf(ku1Var.q6), nb2Var);
    }

    @Override // gb2
    public final void s1(nb2 nb2Var, float f, float f2) {
        this.a.f6(nb2Var, true, false, f, f2, false, false, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x04f2, code lost:
    
        if (r12.paid_reactions_available == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x04f8, code lost:
    
        if (r4.isEmpty() != false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0533, code lost:
    
        if (r6.f != null) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x053b, code lost:
    
        if (lc2.p0(r6.e) == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x0541, code lost:
    
        if (r4.isEmpty() != false) goto L159;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0607  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x06c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0827 A[LOOP:2: B:229:0x0825->B:230:0x0827, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x088f  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x08a9  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x092c  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x07c2  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x04c2  */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    @Override // gb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t1(nb2 nb2Var, t1d t1dVar) {
        t1d t1dVar2;
        final int i;
        q1d q1dVar;
        n0f n0fVar;
        n0f n0fVar2;
        boolean z;
        String str;
        t1d t1dVar3;
        ku1 ku1Var;
        n0f n0fVar3;
        n57 n57Var;
        boolean z2;
        ave aveVar;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        uv5 uv5Var;
        ArrayList arrayList;
        ku1 ku1Var2;
        n0f n0fVar4;
        sl1 sl1Var;
        n57 n57Var2;
        bn0 bn0Var;
        ave aveVar2;
        p0f p0fVar;
        ArrayList arrayList2;
        n57 n57Var3;
        int size;
        int i2;
        ViewGroup viewGroup;
        boolean z7;
        w8d w8dVar;
        w8d w8dVar2;
        x8d x8dVar;
        nlb nlbVar;
        String str2;
        boolean z8;
        final byte b;
        String str3;
        Calendar calendar;
        int i3;
        int i4;
        final ku1 ku1Var3 = this.a;
        if (ku1Var3.getParentActivity() != null && ku1Var3.getParentActivity() != null) {
            yh5 yh5Var = ku1Var3.Q1;
            if (yh5Var != null && yh5Var.c0) {
                yh5Var.f(true);
            }
            us1 us1Var = ku1Var3.U1;
            if (us1Var != null && us1Var.c0) {
                us1Var.f(true);
            }
            n57 primaryMessageObject = nb2Var.getPrimaryMessageObject();
            fec r1 = n57.r1(primaryMessageObject);
            if (primaryMessageObject != null && (r1 instanceof efc)) {
                ku1Var3.A5 = primaryMessageObject;
                ku1Var3.B5 = null;
                final p0f p0fVar2 = new p0f(ku1Var3.getParentActivity(), ku1Var3.getResourceProvider());
                final int i5 = t1dVar.id;
                p0fVar2.O = nb2Var;
                p0fVar2.S = i5;
                n57 messageObject = nb2Var.getMessageObject();
                p0fVar2.K = messageObject;
                p0fVar2.L = messageObject != null && messageObject.c4();
                nb2 nb2Var2 = p0fVar2.O;
                n0f n0fVar5 = p0fVar2.c;
                if (nb2Var2 != null) {
                    p0fVar2.P = ku1Var3.Y9 - pm.M(4.0f);
                    p0fVar2.Q = nb2Var.h;
                    if (nb2Var.getParent() instanceof View) {
                        View view = (View) nb2Var.getParent();
                        p0fVar2.P = view.getY() + p0fVar2.P;
                        p0fVar2.Q = view.getY() + p0fVar2.Q;
                    }
                    int width = p0fVar2.O.getWidth();
                    int height = p0fVar2.O.getHeight();
                    p0fVar2.O.getHeight();
                    o0f o0fVar = new o0f(p0fVar2, p0fVar2.getContext(), yhf.w0, p0fVar2.O.getResourcesProvider(), i5, width, height);
                    p0fVar2.M = o0fVar;
                    p0fVar2.O.r0(o0fVar);
                    p0fVar2.M.s0(p0fVar2.O);
                    p0fVar2.M.setDelegate(new pcb(p0fVar2, (byte) 4));
                    o0f o0fVar2 = p0fVar2.M;
                    n57 n57Var4 = p0fVar2.K;
                    i57 currentMessagesGroup = p0fVar2.O.getCurrentMessagesGroup();
                    nb2 nb2Var3 = p0fVar2.O;
                    o0fVar2.P3(n57Var4, currentMessagesGroup, nb2Var3.I, nb2Var3.H, nb2Var3.J, false);
                    n0fVar5.addView(p0fVar2.M, new FrameLayout.LayoutParams(p0fVar2.O.getWidth(), height, 51));
                    sk8 sk8Var = new sk8(p0fVar2.getContext(), yhf.w0, p0fVar2.O.getResourcesProvider(), width, height, (byte) 1);
                    p0fVar2.N = sk8Var;
                    p0fVar2.O.t0(sk8Var);
                    p0fVar2.O.r0(p0fVar2.N);
                    p0fVar2.N.s0(p0fVar2.O);
                    p0fVar2.N.setDelegate(new qh7((byte) 29));
                    sk8 sk8Var2 = p0fVar2.N;
                    n57 n57Var5 = p0fVar2.K;
                    i57 currentMessagesGroup2 = p0fVar2.O.getCurrentMessagesGroup();
                    nb2 nb2Var4 = p0fVar2.O;
                    sk8Var2.P3(n57Var5, currentMessagesGroup2, nb2Var4.I, nb2Var4.H, nb2Var4.J, false);
                    n0fVar5.addView(p0fVar2.N, new FrameLayout.LayoutParams(p0fVar2.O.getWidth(), height, 51));
                }
                lr1 lr1Var = p0fVar2.e;
                lr1Var.bringToFront();
                n0f n0fVar6 = p0fVar2.d;
                n0fVar6.bringToFront();
                p0fVar2.h.bringToFront();
                lr1Var.w(false);
                ave aveVar3 = p0fVar2.a;
                uv5 I = uv5.I(n0fVar5, aveVar3, null);
                efc efcVar = (efc) n57.r1(p0fVar2.K);
                int i6 = 0;
                while (true) {
                    if (i6 >= efcVar.todo.list.size()) {
                        t1dVar2 = null;
                        i = -1;
                        break;
                    }
                    if (efcVar.todo.list.get(i6).id == i5) {
                        t1dVar2 = efcVar.todo.list.get(i6);
                        i = i6;
                        break;
                    }
                    i6++;
                }
                int i7 = 0;
                while (true) {
                    if (i7 >= efcVar.completions.size()) {
                        q1dVar = null;
                        break;
                    }
                    if (efcVar.completions.get(i7).id == i5) {
                        q1dVar = efcVar.completions.get(i7);
                        break;
                    }
                    i7++;
                }
                if (!p0fVar2.K.q()) {
                    n0fVar = n0fVar5;
                    n0fVar2 = n0fVar6;
                    z = false;
                    str = null;
                } else if (q1dVar != null) {
                    n0fVar2 = n0fVar6;
                    long j = q1dVar.date * 1000;
                    try {
                        calendar = Calendar.getInstance();
                        i3 = calendar.get(6);
                        i4 = calendar.get(1);
                        calendar.setTimeInMillis(j);
                        n0fVar = n0fVar5;
                    } catch (Exception e) {
                        e = e;
                        n0fVar = n0fVar5;
                    }
                    try {
                        int i8 = calendar.get(6);
                        int i9 = calendar.get(1);
                        str3 = (i8 == i3 && i4 == i9) ? md6.a0(null, null, 2131743430, md6.D0().o0().format(new Date(j))) : (i8 + 1 == i3 && i4 == i9) ? md6.a0(null, null, 2131743429, md6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? md6.a0(null, null, 2131743431, md6.D0().p0().format(new Date(j)), md6.D0().o0().format(new Date(j))) : md6.a0(null, null, 2131743431, md6.D0().B0().format(new Date(j)), md6.D0().o0().format(new Date(j)));
                        b = 1;
                    } catch (Exception e2) {
                        e = e2;
                        b = 1;
                        xc4.g(e, true);
                        str3 = "LOC_ERR";
                        I.p(14, -1, str3);
                        I.k();
                        str = null;
                        z = false;
                        I.b(R.drawable.msg_cancel, md6.M0(2131743401, null), new Runnable() { // from class: k0f
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                int i10 = i5;
                                ku1 ku1Var4 = ku1Var3;
                                p0f p0fVar3 = p0fVar2;
                                switch (b2) {
                                    case 0:
                                        gk8 gk8Var = new gk8(ku1Var4);
                                        gk8Var.A0(n57.r1(p0fVar3.K), false, i10);
                                        gk8Var.i0 = new qo9(p0fVar3, ku1Var4, (byte) 18);
                                        ku1Var4.presentFragment(gk8Var);
                                        p0fVar3.b(false);
                                        break;
                                    case 1:
                                        if (ku1Var4.f8()) {
                                            Toast.makeText(p0fVar3.getContext(), md6.M0(2131748099, null), 1).show();
                                        } else {
                                            o0f o0fVar3 = p0fVar3.M;
                                            o0fVar3.k4(o0fVar3.l2(i10), false);
                                        }
                                        p0fVar3.b(true);
                                        break;
                                    default:
                                        if (ku1Var4.f8()) {
                                            Toast.makeText(p0fVar3.getContext(), md6.M0(2131748099, null), 1).show();
                                        } else {
                                            o0f o0fVar4 = p0fVar3.M;
                                            o0fVar4.k4(o0fVar4.l2(i10), false);
                                        }
                                        p0fVar3.b(true);
                                        break;
                                }
                            }
                        }, false);
                        t1dVar3 = t1dVar2;
                        final ?? r12 = z;
                        if (t1dVar3 != null) {
                        }
                        if (p0fVar2.K.u(ku1Var3.e)) {
                        }
                        ku1Var = ku1Var3;
                        n0fVar3 = n0fVar;
                        I.W(eve.q1(0.06f, eve.u0(eve.y8, aveVar3)));
                        en0 k = n3h.k(aveVar3);
                        bn0 bn0Var2 = p0fVar2.J;
                        I.T(bn0Var2, k, r12);
                        I.b0();
                        ViewGroup viewGroup2 = I.H;
                        p0fVar2.U = viewGroup2;
                        viewGroup2.setPivotX(0.0f);
                        p0fVar2.U.setPivotY(0.0f);
                        n0f n0fVar7 = n0fVar2;
                        n0fVar7.addView(p0fVar2.U, f2i.e(-2, -2, 51));
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        ku1Var.Q6(primaryMessageObject, arrayList3, arrayList4, arrayList5);
                        sl1 sl1Var2 = new sl1(ku1Var, (byte) 11);
                        n57Var = p0fVar2.K;
                        ArrayList arrayList6 = ku1Var.getMediaDataController().n;
                        if (ku1Var.B()) {
                        }
                        if (n57Var.y3()) {
                        }
                        z4 = z3;
                        if (!z2) {
                        }
                        if (ku1Var.e != null) {
                        }
                        if (!z2) {
                        }
                        z6 = false;
                        w8d w8dVar3 = ku1Var.f;
                        if (w8dVar3 == null) {
                        }
                        uv5 J = uv5.J(n0fVar3, ku1Var.getResourceProvider(), null, !z2 || z5);
                        if (z5) {
                        }
                        n57Var3 = n57Var2;
                        size = arrayList3.size();
                        i2 = 0;
                        while (i2 < size) {
                        }
                        uv5Var.W(eve.q1(0.06f, eve.u0(eve.y8, aveVar2)));
                        uv5Var.T(bn0Var, n3h.k(aveVar2), false);
                        uv5Var.b0();
                        ViewGroup viewGroup3 = uv5Var.H;
                        p0fVar.W = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        p0fVar.W.setPivotY(0.0f);
                        ViewGroup viewGroup4 = n0fVar4;
                        viewGroup4.addView(p0fVar.W, f2i.e(-2, -2, 51));
                        viewGroup = p0fVar.W;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z4) {
                        }
                        p0fVar.e();
                        p0fVar.g0 = new nt1(this, (byte) 6);
                        p0fVar.show();
                        return z7;
                    }
                    I.p(14, -1, str3);
                    I.k();
                    str = null;
                    z = false;
                    I.b(R.drawable.msg_cancel, md6.M0(2131743401, null), new Runnable() { // from class: k0f
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            int i10 = i5;
                            ku1 ku1Var4 = ku1Var3;
                            p0f p0fVar3 = p0fVar2;
                            switch (b2) {
                                case 0:
                                    gk8 gk8Var = new gk8(ku1Var4);
                                    gk8Var.A0(n57.r1(p0fVar3.K), false, i10);
                                    gk8Var.i0 = new qo9(p0fVar3, ku1Var4, (byte) 18);
                                    ku1Var4.presentFragment(gk8Var);
                                    p0fVar3.b(false);
                                    break;
                                case 1:
                                    if (ku1Var4.f8()) {
                                        Toast.makeText(p0fVar3.getContext(), md6.M0(2131748099, null), 1).show();
                                    } else {
                                        o0f o0fVar3 = p0fVar3.M;
                                        o0fVar3.k4(o0fVar3.l2(i10), false);
                                    }
                                    p0fVar3.b(true);
                                    break;
                                default:
                                    if (ku1Var4.f8()) {
                                        Toast.makeText(p0fVar3.getContext(), md6.M0(2131748099, null), 1).show();
                                    } else {
                                        o0f o0fVar4 = p0fVar3.M;
                                        o0fVar4.k4(o0fVar4.l2(i10), false);
                                    }
                                    p0fVar3.b(true);
                                    break;
                            }
                        }
                    }, false);
                } else {
                    n0fVar = n0fVar5;
                    n0fVar2 = n0fVar6;
                    z = false;
                    str = null;
                    final byte b2 = 2;
                    I.b(R.drawable.msg_select, md6.M0(2131743438, null), new Runnable() { // from class: k0f
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            int i10 = i5;
                            ku1 ku1Var4 = ku1Var3;
                            p0f p0fVar3 = p0fVar2;
                            switch (b22) {
                                case 0:
                                    gk8 gk8Var = new gk8(ku1Var4);
                                    gk8Var.A0(n57.r1(p0fVar3.K), false, i10);
                                    gk8Var.i0 = new qo9(p0fVar3, ku1Var4, (byte) 18);
                                    ku1Var4.presentFragment(gk8Var);
                                    p0fVar3.b(false);
                                    break;
                                case 1:
                                    if (ku1Var4.f8()) {
                                        Toast.makeText(p0fVar3.getContext(), md6.M0(2131748099, null), 1).show();
                                    } else {
                                        o0f o0fVar3 = p0fVar3.M;
                                        o0fVar3.k4(o0fVar3.l2(i10), false);
                                    }
                                    p0fVar3.b(true);
                                    break;
                                default:
                                    if (ku1Var4.f8()) {
                                        Toast.makeText(p0fVar3.getContext(), md6.M0(2131748099, null), 1).show();
                                    } else {
                                        o0f o0fVar4 = p0fVar3.M;
                                        o0fVar4.k4(o0fVar4.l2(i10), false);
                                    }
                                    p0fVar3.b(true);
                                    break;
                            }
                        }
                    }, false);
                }
                t1dVar3 = t1dVar2;
                final ?? r122 = z;
                if (t1dVar3 != null) {
                    I.b(R.drawable.menu_reply, md6.M0(2131743422, str), new r2b((Object) p0fVar2, (Object) ku1Var3, (Object) t1dVar3, (byte) 17), z);
                    if (n57.E0(p0fVar2.K.k) < 0) {
                        rd7 w1 = rd7.w1(p0fVar2.K.K1);
                        String q = pth.q(w1.f2(n57.E0(p0fVar2.K.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(w1.S2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-n57.E0(p0fVar2.K.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(p0fVar2.K.j1());
                        sb.append("?task=");
                        sb.append(t1dVar3.id);
                        String sb2 = sb.toString();
                        str2 = null;
                        z8 = false;
                        I.b(R.drawable.msg_link, md6.M0(2131751685, null), new qwe((Object) p0fVar2, (Object) sb2, (byte) 5), false);
                    } else {
                        str2 = null;
                        z8 = false;
                    }
                    I.b(R.drawable.msg_copy, md6.M0(2131751690, str2), new qwe((Object) p0fVar2, (Object) t1dVar3, (byte) 6), z8);
                    r122 = z8;
                }
                if (p0fVar2.K.u(ku1Var3.e)) {
                    I.b(R.drawable.msg_edit, md6.M0(2131743425, null), new Runnable() { // from class: k0f
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = r122;
                            int i10 = i;
                            ku1 ku1Var4 = ku1Var3;
                            p0f p0fVar3 = p0fVar2;
                            switch (b22) {
                                case 0:
                                    gk8 gk8Var = new gk8(ku1Var4);
                                    gk8Var.A0(n57.r1(p0fVar3.K), false, i10);
                                    gk8Var.i0 = new qo9(p0fVar3, ku1Var4, (byte) 18);
                                    ku1Var4.presentFragment(gk8Var);
                                    p0fVar3.b(false);
                                    break;
                                case 1:
                                    if (ku1Var4.f8()) {
                                        Toast.makeText(p0fVar3.getContext(), md6.M0(2131748099, null), 1).show();
                                    } else {
                                        o0f o0fVar3 = p0fVar3.M;
                                        o0fVar3.k4(o0fVar3.l2(i10), false);
                                    }
                                    p0fVar3.b(true);
                                    break;
                                default:
                                    if (ku1Var4.f8()) {
                                        Toast.makeText(p0fVar3.getContext(), md6.M0(2131748099, null), 1).show();
                                    } else {
                                        o0f o0fVar4 = p0fVar3.M;
                                        o0fVar4.k4(o0fVar4.l2(i10), false);
                                    }
                                    p0fVar3.b(true);
                                    break;
                            }
                        }
                    }, r122);
                    if (efcVar.todo.list.size() > 1) {
                        ku1Var = ku1Var3;
                        n0fVar3 = n0fVar;
                        I.b(R.drawable.msg_delete, md6.M0(2131743426, null), new yba((Object) p0fVar2, (Object) efcVar, i5, (Object) ku1Var, (byte) 16), r122);
                        I.W(eve.q1(0.06f, eve.u0(eve.y8, aveVar3)));
                        en0 k2 = n3h.k(aveVar3);
                        bn0 bn0Var22 = p0fVar2.J;
                        I.T(bn0Var22, k2, r122);
                        I.b0();
                        ViewGroup viewGroup22 = I.H;
                        p0fVar2.U = viewGroup22;
                        viewGroup22.setPivotX(0.0f);
                        p0fVar2.U.setPivotY(0.0f);
                        n0f n0fVar72 = n0fVar2;
                        n0fVar72.addView(p0fVar2.U, f2i.e(-2, -2, 51));
                        ArrayList arrayList32 = new ArrayList();
                        ArrayList arrayList42 = new ArrayList();
                        ArrayList arrayList52 = new ArrayList();
                        ku1Var.Q6(primaryMessageObject, arrayList32, arrayList42, arrayList52);
                        sl1 sl1Var22 = new sl1(ku1Var, (byte) 11);
                        n57Var = p0fVar2.K;
                        ArrayList arrayList62 = ku1Var.getMediaDataController().n;
                        z2 = ku1Var.B() && !ku1Var.f8() && ku1Var.f == null && n57Var.H2() && !((lc2.T(ku1Var.e) && !ku1Var.e.megagroup) || lc2.p0(ku1Var.e) || arrayList62.isEmpty() || !n57Var.k.reactions.can_see_list || n57Var.y4());
                        if (n57Var.y3()) {
                            aveVar = aveVar3;
                            nlb P0 = ku1Var.getMessagesController().P0(-n57Var.d1());
                            if (P0 != null) {
                                if (!ku1Var.B()) {
                                    if (ku1Var.k4 != 5) {
                                        if (!ku1Var.f8()) {
                                            if (n57Var.q4()) {
                                                if (P0.available_reactions instanceof hob) {
                                                }
                                            }
                                        }
                                    }
                                }
                                z3 = false;
                            }
                            z3 = true;
                        } else {
                            aveVar = aveVar3;
                            if (!n57Var.y4() && ku1Var.k4 != 5 && !ku1Var.B() && !ku1Var.f8() && n57Var.q4()) {
                                if ((r12 = ku1Var.y8) != null) {
                                }
                            }
                            z3 = false;
                        }
                        z4 = z3;
                        z5 = (!z2 || ku1Var.f8() || ku1Var.e == null || !n57Var.c4() || !n57Var.D4() || n57Var.m3() || n57Var.B4() || n57Var.A4() || n57Var.k.media_unread || n57Var.T4() || ConnectionsManager.getInstance(ku1Var.getCurrentAccount()).getCurrentTime() - n57Var.k.date >= ku1Var.getMessagesController().r4.g1.f() || (!lc2.n0(ku1Var.e) && lc2.T(ku1Var.e)) || (nlbVar = ku1Var.y8) == null || nlbVar.participants_count > ku1Var.getMessagesController().r4.f1.f() || (n57Var.k.action instanceof x9c) || ku1Var.k4 == 3 || !n57Var.z() || lc2.p0(ku1Var.e)) ? false : true;
                        if (ku1Var.e != null && !n57Var.b4() && lc2.p0(ku1Var.e) && lc2.A(ku1Var.getCurrentAccount(), ku1Var.e, 24)) {
                            long j2 = ku1Var.e.linked_monoforum_id;
                            n57Var.d1();
                        }
                        if (!z2 && ku1Var.e == null && ku1Var.h == null && (w8dVar = ku1Var.f) != null && !hif.D(w8dVar) && !hif.B(ku1Var.f) && !hif.u(ku1Var.f)) {
                            w8dVar2 = ku1Var.f;
                            if (!w8dVar2.bot && !hif.C(w8dVar2.id) && (((x8dVar = ku1Var.z8) == null || !x8dVar.read_dates_private) && !ku1Var.f8() && n57Var.c4() && n57Var.D4() && !n57Var.m3() && !n57Var.B4() && !n57Var.A4() && !n57Var.k.media_unread && !n57Var.T4() && ku1Var.getConnectionsManager().getCurrentTime() - n57Var.k.date < ku1Var.getMessagesController().r4.h1.f() && !(n57Var.k.action instanceof x9c))) {
                                z6 = true;
                                w8d w8dVar32 = ku1Var.f;
                                boolean z9 = ((w8dVar32 == null && (hif.B(w8dVar32) || hif.u(ku1Var.f))) || ku1Var.f8() || !n57Var.l3() || (n57Var.k.action instanceof x9c)) ? false : true;
                                uv5 J2 = uv5.J(n0fVar3, ku1Var.getResourceProvider(), null, !z2 || z5);
                                if (z5) {
                                    s67 s67Var = new s67(p0fVar2.getContext(), ku1Var.getCurrentAccount(), n57Var, ku1Var.e);
                                    FrameLayout frameLayout = new FrameLayout(p0fVar2.getContext());
                                    frameLayout.addView(s67Var, f2i.c(36.0f, -1));
                                    uv5 M = J2.M();
                                    c8 c8Var = new c8(0, p0fVar2.a, p0fVar2.getContext(), true, false);
                                    c8Var.setItemHeight(44);
                                    c8Var.k(md6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                                    c8Var.getTextView().setPadding(md6.a0 ? 0 : pm.M(40.0f), 0, md6.a0 ? pm.M(40.0f) : 0, 0);
                                    FrameLayout frameLayout2 = new FrameLayout(p0fVar2.getContext());
                                    LinearLayout linearLayout = new LinearLayout(p0fVar2.getContext());
                                    ave aveVar4 = aveVar;
                                    fwe.h(eve.A8, aveVar4, linearLayout);
                                    linearLayout.setOrientation(1);
                                    ku1Var2 = ku1Var;
                                    a89 a = s67Var.a();
                                    frameLayout2.addView(c8Var);
                                    linearLayout.addView(frameLayout2);
                                    linearLayout.addView(new l8(p0fVar2.getContext(), aveVar4), f2i.o(-1, 8));
                                    frameLayout2.setOnClickListener(new ok8(J2, (byte) 1));
                                    bn0Var = bn0Var22;
                                    n0fVar4 = n0fVar72;
                                    n57Var2 = n57Var;
                                    arrayList = arrayList42;
                                    uv5Var = J2;
                                    p0fVar = p0fVar2;
                                    s67Var.setOnClickListener(new pk8(p0fVar2, s67Var, ku1Var2, a, linearLayout, J2, M, (byte) 1));
                                    linearLayout.addView(a, f2i.o(-1, -2));
                                    M.q(linearLayout);
                                    uv5Var.q(frameLayout);
                                    uv5Var.k();
                                    sl1Var = sl1Var22;
                                    aveVar2 = aveVar4;
                                    arrayList2 = arrayList52;
                                } else {
                                    uv5Var = J2;
                                    arrayList = arrayList42;
                                    ku1Var2 = ku1Var;
                                    n0fVar4 = n0fVar72;
                                    sl1Var = sl1Var22;
                                    n57Var2 = n57Var;
                                    bn0Var = bn0Var22;
                                    aveVar2 = aveVar;
                                    p0fVar = p0fVar2;
                                    arrayList2 = arrayList52;
                                    if (z6) {
                                        uv5Var.r(new m67(p0fVar.getContext(), 0, n57Var2, new j0f(p0fVar, (byte) 0), p0fVar.a), f2i.o(-1, 36));
                                        uv5Var.k();
                                    } else if (z9) {
                                        n57Var3 = n57Var2;
                                        uv5Var.r(new m67(p0fVar.getContext(), 1, n57Var2, new j0f(p0fVar, (byte) 2), p0fVar.a), f2i.o(-1, 36));
                                        uv5Var.k();
                                        size = arrayList32.size();
                                        i2 = 0;
                                        while (i2 < size) {
                                            uv5Var.b(((Integer) arrayList32.get(i2)).intValue(), (CharSequence) arrayList.get(i2), new m0f((Object) p0fVar, (Object) sl1Var, ((Integer) arrayList2.get(i2)).intValue(), (byte) 0), false);
                                            i2++;
                                            arrayList = arrayList;
                                        }
                                        uv5Var.W(eve.q1(0.06f, eve.u0(eve.y8, aveVar2)));
                                        uv5Var.T(bn0Var, n3h.k(aveVar2), false);
                                        uv5Var.b0();
                                        ViewGroup viewGroup32 = uv5Var.H;
                                        p0fVar.W = viewGroup32;
                                        viewGroup32.setPivotX(0.0f);
                                        p0fVar.W.setPivotY(0.0f);
                                        ViewGroup viewGroup42 = n0fVar4;
                                        viewGroup42.addView(p0fVar.W, f2i.e(-2, -2, 51));
                                        viewGroup = p0fVar.W;
                                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new d4b((Object) p0fVar, (byte) 11));
                                            p0fVar.W.setOnTouchListener(new d7(p0fVar, (byte) 16));
                                        }
                                        if (z4) {
                                            z7 = true;
                                        } else {
                                            ku1 ku1Var4 = ku1Var2;
                                            o59 o59Var = new o59((ku1Var2.getUserConfig().e() > ku1Var2.a() ? 1 : (ku1Var2.getUserConfig().e() == ku1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, ku1Var2.getCurrentAccount(), p0fVar.a, p0fVar.getContext(), ku1Var4);
                                            o59Var.a = true;
                                            o59Var.setPadding(pm.M(4.0f) + (md6.a0 ? 0 : 24), pm.M(4.0f), pm.M(4.0f) + (md6.a0 ? 24 : 0), pm.M(22.0f));
                                            o59Var.setDelegate(new f8a(p0fVar, ku1Var4, n57Var3, o59Var));
                                            p0fVar.T = o59Var;
                                            viewGroup42.addView(o59Var, f2i.e(-2, (int) ((o59Var.getTopOffset() / pm.p) + 52.0f + 22.0f), 51));
                                            z7 = true;
                                            o59Var.m(n57Var3, ku1Var4.y8, true);
                                            p0fVar.T.setTransitionProgress(1.0f);
                                        }
                                        p0fVar.e();
                                        p0fVar.g0 = new nt1(this, (byte) 6);
                                        p0fVar.show();
                                        return z7;
                                    }
                                }
                                n57Var3 = n57Var2;
                                size = arrayList32.size();
                                i2 = 0;
                                while (i2 < size) {
                                }
                                uv5Var.W(eve.q1(0.06f, eve.u0(eve.y8, aveVar2)));
                                uv5Var.T(bn0Var, n3h.k(aveVar2), false);
                                uv5Var.b0();
                                ViewGroup viewGroup322 = uv5Var.H;
                                p0fVar.W = viewGroup322;
                                viewGroup322.setPivotX(0.0f);
                                p0fVar.W.setPivotY(0.0f);
                                ViewGroup viewGroup422 = n0fVar4;
                                viewGroup422.addView(p0fVar.W, f2i.e(-2, -2, 51));
                                viewGroup = p0fVar.W;
                                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                }
                                if (z4) {
                                }
                                p0fVar.e();
                                p0fVar.g0 = new nt1(this, (byte) 6);
                                p0fVar.show();
                                return z7;
                            }
                        }
                        z6 = false;
                        w8d w8dVar322 = ku1Var.f;
                        if (w8dVar322 == null) {
                        }
                        uv5 J22 = uv5.J(n0fVar3, ku1Var.getResourceProvider(), null, !z2 || z5);
                        if (z5) {
                        }
                        n57Var3 = n57Var2;
                        size = arrayList32.size();
                        i2 = 0;
                        while (i2 < size) {
                        }
                        uv5Var.W(eve.q1(0.06f, eve.u0(eve.y8, aveVar2)));
                        uv5Var.T(bn0Var, n3h.k(aveVar2), false);
                        uv5Var.b0();
                        ViewGroup viewGroup3222 = uv5Var.H;
                        p0fVar.W = viewGroup3222;
                        viewGroup3222.setPivotX(0.0f);
                        p0fVar.W.setPivotY(0.0f);
                        ViewGroup viewGroup4222 = n0fVar4;
                        viewGroup4222.addView(p0fVar.W, f2i.e(-2, -2, 51));
                        viewGroup = p0fVar.W;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z4) {
                        }
                        p0fVar.e();
                        p0fVar.g0 = new nt1(this, (byte) 6);
                        p0fVar.show();
                        return z7;
                    }
                }
                ku1Var = ku1Var3;
                n0fVar3 = n0fVar;
                I.W(eve.q1(0.06f, eve.u0(eve.y8, aveVar3)));
                en0 k22 = n3h.k(aveVar3);
                bn0 bn0Var222 = p0fVar2.J;
                I.T(bn0Var222, k22, r122);
                I.b0();
                ViewGroup viewGroup222 = I.H;
                p0fVar2.U = viewGroup222;
                viewGroup222.setPivotX(0.0f);
                p0fVar2.U.setPivotY(0.0f);
                n0f n0fVar722 = n0fVar2;
                n0fVar722.addView(p0fVar2.U, f2i.e(-2, -2, 51));
                ArrayList arrayList322 = new ArrayList();
                ArrayList arrayList422 = new ArrayList();
                ArrayList arrayList522 = new ArrayList();
                ku1Var.Q6(primaryMessageObject, arrayList322, arrayList422, arrayList522);
                sl1 sl1Var222 = new sl1(ku1Var, (byte) 11);
                n57Var = p0fVar2.K;
                ArrayList arrayList622 = ku1Var.getMediaDataController().n;
                if (ku1Var.B()) {
                }
                if (n57Var.y3()) {
                }
                z4 = z3;
                if (!z2) {
                }
                if (ku1Var.e != null) {
                    long j22 = ku1Var.e.linked_monoforum_id;
                    n57Var.d1();
                }
                if (!z2) {
                    w8dVar2 = ku1Var.f;
                    if (!w8dVar2.bot) {
                        z6 = true;
                        w8d w8dVar3222 = ku1Var.f;
                        if (w8dVar3222 == null) {
                        }
                        uv5 J222 = uv5.J(n0fVar3, ku1Var.getResourceProvider(), null, !z2 || z5);
                        if (z5) {
                        }
                        n57Var3 = n57Var2;
                        size = arrayList322.size();
                        i2 = 0;
                        while (i2 < size) {
                        }
                        uv5Var.W(eve.q1(0.06f, eve.u0(eve.y8, aveVar2)));
                        uv5Var.T(bn0Var, n3h.k(aveVar2), false);
                        uv5Var.b0();
                        ViewGroup viewGroup32222 = uv5Var.H;
                        p0fVar.W = viewGroup32222;
                        viewGroup32222.setPivotX(0.0f);
                        p0fVar.W.setPivotY(0.0f);
                        ViewGroup viewGroup42222 = n0fVar4;
                        viewGroup42222.addView(p0fVar.W, f2i.e(-2, -2, 51));
                        viewGroup = p0fVar.W;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z4) {
                        }
                        p0fVar.e();
                        p0fVar.g0 = new nt1(this, (byte) 6);
                        p0fVar.show();
                        return z7;
                    }
                }
                z6 = false;
                w8d w8dVar32222 = ku1Var.f;
                if (w8dVar32222 == null) {
                }
                uv5 J2222 = uv5.J(n0fVar3, ku1Var.getResourceProvider(), null, !z2 || z5);
                if (z5) {
                }
                n57Var3 = n57Var2;
                size = arrayList322.size();
                i2 = 0;
                while (i2 < size) {
                }
                uv5Var.W(eve.q1(0.06f, eve.u0(eve.y8, aveVar2)));
                uv5Var.T(bn0Var, n3h.k(aveVar2), false);
                uv5Var.b0();
                ViewGroup viewGroup322222 = uv5Var.H;
                p0fVar.W = viewGroup322222;
                viewGroup322222.setPivotX(0.0f);
                p0fVar.W.setPivotY(0.0f);
                ViewGroup viewGroup422222 = n0fVar4;
                viewGroup422222.addView(p0fVar.W, f2i.e(-2, -2, 51));
                viewGroup = p0fVar.W;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z4) {
                }
                p0fVar.e();
                p0fVar.g0 = new nt1(this, (byte) 6);
                p0fVar.show();
                return z7;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // gb2
    public final boolean t2(nb2 nb2Var, final w8d w8dVar) {
        char c;
        int i;
        td0 b;
        int i2;
        sr1 sr1Var;
        qq1 qq1Var;
        final byte b2 = 0;
        if (!f()) {
            return false;
        }
        ku1 ku1Var = this.a;
        final byte b3 = 1;
        ?? r2 = (ku1Var.e == null || ((sr1Var = ku1Var.h1) != null && sr1Var.getVisibility() == 0) || ((qq1Var = ku1Var.X) != null && qq1Var.getVisibility() == 0)) ? 0 : 1;
        jlb jlbVar = ku1Var.e;
        ?? r4 = (jlbVar == null || !(ku1Var.w4 == 0 || ku1Var.B4) || (lc2.T(jlbVar) && !ku1Var.e.megagroup)) ? 0 : 1;
        yd0[] yd0VarArr = new yd0[r2 + 2 + r4];
        yd0VarArr[0] = yd0.d;
        yd0VarArr[1] = yd0.h;
        final byte b4 = 2;
        if (r2 != 0) {
            yd0VarArr[2] = yd0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            yd0VarArr[c] = yd0.r;
        }
        x8d c2 = ku1Var.getMessagesController().c2(w8dVar.id);
        if (c2 != null) {
            b = td0.c(w8dVar, c2, yd0VarArr);
            if (!mi4.p(b)) {
                i2 = ((e) ku1Var).classGuid;
                b = td0.b(w8dVar, i2, yd0VarArr);
            }
        } else {
            i = ((e) ku1Var).classGuid;
            b = td0.b(w8dVar, i, yd0VarArr);
        }
        if (mi4.p(b)) {
            mi4.G().p0((ViewGroup) ku1Var.fragmentView, ku1Var.Na, b, new eg((Object) this, (Object) nb2Var, (Object) w8dVar, (byte) 15));
            return true;
        }
        uv5 K = uv5.K(ku1Var, nb2Var);
        K.b(R.drawable.msg_openprofile, md6.M0(2131747318, null), new Runnable(this) { // from class: ot1
            public final /* synthetic */ wt1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b2;
                w8d w8dVar2 = w8dVar;
                wt1 wt1Var = this.b;
                switch (b5) {
                    case 0:
                        wt1Var.j(w8dVar2, false);
                        break;
                    case 1:
                        wt1Var.b(w8dVar2);
                        break;
                    default:
                        wt1Var.a.Na(w8dVar2);
                        break;
                }
            }
        }, false);
        K.b(R.drawable.msg_discussion, md6.M0(2131745124, null), new jo1((Object) this, (Object) nb2Var, (Object) w8dVar, (byte) 5), false);
        K.l(R.drawable.msg_mention, md6.M0(2131748215, null), new Runnable(this) { // from class: ot1
            public final /* synthetic */ wt1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b3;
                w8d w8dVar2 = w8dVar;
                wt1 wt1Var = this.b;
                switch (b5) {
                    case 0:
                        wt1Var.j(w8dVar2, false);
                        break;
                    case 1:
                        wt1Var.b(w8dVar2);
                        break;
                    default:
                        wt1Var.a.Na(w8dVar2);
                        break;
                }
            }
        }, r2);
        K.l(R.drawable.msg_search, md6.M0(2131753712, null), new Runnable(this) { // from class: ot1
            public final /* synthetic */ wt1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                w8d w8dVar2 = w8dVar;
                wt1 wt1Var = this.b;
                switch (b5) {
                    case 0:
                        wt1Var.j(w8dVar2, false);
                        break;
                    case 1:
                        wt1Var.b(w8dVar2);
                        break;
                    default:
                        wt1Var.a.Na(w8dVar2);
                        break;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -pm.M(48.0f));
        K.c0();
        return true;
    }

    @Override // gb2
    public final void u0(int i) {
        int i2;
        SpannableStringBuilder X2;
        int i3;
        byte b = 2;
        byte b2 = 0;
        ku1 ku1Var = this.a;
        try {
            if (i == 0) {
                ku1Var.A5();
                is1 is1Var = ku1Var.S3;
                if (is1Var != null) {
                    is1Var.l(0L, 84, null, new nt1(this, b2));
                    ku1Var.S3.performHapticFeedback(3, 2);
                    return;
                }
                return;
            }
            byte b3 = 1;
            if (i == 1) {
                String x = md6.x(ku1Var.getMessagesController().N3, true);
                if (ku1Var.getMessagesController().N3 > 0) {
                    i3 = ((e) ku1Var).currentAccount;
                    X2 = pm.X2(md6.G(l9f.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) ku1Var).currentAccount;
                    X2 = pm.X2(md6.G(l9f.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                d41.b0(ku1Var).G(R.raw.transcribe, 6, X2).k(true);
                ku1Var.fragmentView.performHapticFeedback(3, 2);
                return;
            }
            if (i == 2 || i == 3) {
                String x2 = md6.x(ku1Var.getMessagesController().N3, true);
                d41 b0 = d41.b0(ku1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) pm.X2(md6.G(ku1Var.getMessagesController().M3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ").append(i == 2 ? pm.S2(md6.M0(2131743319, null), -1, 0, new nt1(this, b3), null) : ku1Var.getMessagesController().N3 <= 0 ? "" : pm.S2(md6.a0(null, null, 2131743318, x2), -1, 0, new nt1(this, b), null));
                b0.getClass();
                e31 e31Var = new e31(b0.X(), b0.c);
                e31Var.g(R.raw.transcribe, 36, 36, new String[0]);
                if (append != null) {
                    String charSequence = append.toString();
                    int i4 = 0;
                    for (int indexOf = charSequence.indexOf(10); indexOf >= 0 && indexOf < append.length(); indexOf = charSequence.indexOf(10, indexOf + 1)) {
                        if (i4 >= 6) {
                            append.replace(indexOf, indexOf + 1, (CharSequence) " ");
                        }
                        i4++;
                    }
                }
                e31Var.b.setText(append);
                e31Var.b.setSingleLine(false);
                e31Var.b.setMaxLines(6);
                b0.b(e31Var, 7000).k(true);
                yx0.H.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override // gb2
    public final String u1(nb2 nb2Var) {
        ku1 ku1Var;
        int i;
        if (nb2Var.getMessageObject() == null || (i = (ku1Var = this.a).Gc) == 0 || i != nb2Var.getMessageObject().j1() || ku1Var.Hc != 3) {
            return null;
        }
        return ku1Var.Jc;
    }

    @Override // gb2
    public final boolean v0() {
        return this.a.k4 == 0;
    }

    @Override // gb2
    public final void v1(nb2 nb2Var) {
        if (nb2Var.getMessageObject().M3()) {
            y1();
            return;
        }
        ku1 ku1Var = this.a;
        if (ku1Var.E3 || ku1Var.E0 == null || ku1Var.getParentActivity() == null || ku1Var.fragmentView == null) {
            return;
        }
        if (ku1Var.N2 == null) {
            int indexOfChild = ku1Var.q1.indexOfChild(ku1Var.Y);
            if (indexOfChild == -1) {
                return;
            }
            yh5 D4 = ku1Var.D4(250.0f, 3, indexOfChild + 1, false);
            ku1Var.N2 = D4;
            D4.v(md6.M0(2131748971, null));
        }
        n57 messageObject = nb2Var.getMessageObject();
        if (messageObject != null) {
            w8d currentUser = nb2Var.getCurrentUser();
            float compactForwardHintTop = nb2Var.getCompactForwardHintTop();
            if (Float.isNaN(compactForwardHintTop)) {
                if (currentUser == null || currentUser.id != 0) {
                    compactForwardHintTop = pm.M(22.0f);
                    if (!messageObject.c4() && nb2Var.R9 && nb2Var.C9 != null) {
                        compactForwardHintTop += pm.M(20.0f);
                    }
                } else {
                    compactForwardHintTop = (nb2Var.getMeasuredHeight() - Math.max(0, nb2Var.getBottom() - ((View) nb2Var.getParent()).getMeasuredHeight())) - pm.M(50.0f);
                }
            }
            if (ku1Var.F7(nb2Var, compactForwardHintTop) > pm.M(80.0f)) {
                ku1Var.N2.z(ku1Var.E7(nb2Var, nb2Var.getForwardNameCenterX()), ku1Var.F7(nb2Var, compactForwardHintTop) - pm.M(4.0f), true);
            }
        }
    }

    @Override // gb2
    public final void v2(nb2 nb2Var, TLObject tLObject, boolean z) {
        hm5 hm5Var;
        int i;
        int i2;
        hm5 hm5Var2;
        ku1 ku1Var = this.a;
        if (ku1Var.getParentActivity() == null || tLObject == null) {
            return;
        }
        hm5Var = ((e) ku1Var).parentLayout;
        if (hm5Var != null) {
            hm5Var2 = ((e) ku1Var).parentLayout;
            if (((ActionBarLayout) hm5Var2).w()) {
                return;
            }
        }
        Bundle bundle = new Bundle();
        boolean z2 = tLObject instanceof jlb;
        if (z2) {
            bundle.putLong("chat_id", ((jlb) tLObject).id);
        } else if (!(tLObject instanceof w8d)) {
            return;
        } else {
            bundle.putLong("user_id", ((w8d) tLObject).id);
        }
        if (!z || !z2) {
            if (lc2.V(z2 ? (jlb) tLObject : null)) {
                jlb jlbVar = (jlb) tLObject;
                i = ((e) ku1Var).currentAccount;
                long j = -jlbVar.id;
                long j2 = jlbVar.min ? 0L : jlbVar.access_hash;
                i2 = ((e) ku1Var).currentAccount;
                db4 db4Var = new db4(j, j2, 0, "open_channel", null, "channel_rec", null, ab4.g(i2), Utilities.b.nextLong());
                String i3 = ab4.i(i);
                if (i3 != null) {
                    ab4.e.postRunnable(new va4(i3, db4Var, (byte) 0));
                }
            }
            ku1Var.presentFragment(new ku1(bundle));
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, ku1Var.getResourceProvider(), ku1Var.getParentActivity());
        fwe.h(eve.A8, ku1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        c8 c8Var = new c8(ku1Var.getParentActivity(), false, false);
        c8Var.k(md6.M0(2131747343, null), R.drawable.msg_channel, null);
        c8Var.setMinimumWidth(jq7.p2);
        c8Var.setOnClickListener(new x71(this, (byte) 11));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        c8 c8Var2 = new c8(ku1Var.getParentActivity(), false, false);
        c8Var2.k(md6.M0(2131746193, null), R.drawable.msg_addbot, null);
        c8Var2.setMinimumWidth(jq7.p2);
        c8Var2.setOnClickListener(new b0(this, (jlb) tLObject, nb2Var, (byte) 19));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
        ku1 ku1Var2 = new ku1(bundle);
        ku1Var2.sa = true;
        ku1Var.presentFragmentAsPreviewWithMenu(ku1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
        ku1Var.w5();
    }

    @Override // gb2
    public final CharacterStyle w0(nb2 nb2Var) {
        ku1 ku1Var;
        int i;
        if (nb2Var.getMessageObject() == null || (i = (ku1Var = this.a).Gc) == 0 || i != nb2Var.getMessageObject().j1() || ku1Var.Hc != 1) {
            return null;
        }
        return ku1Var.Ic;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v9, types: [qnb] */
    /* JADX WARN: Type inference failed for: r8v0, types: [wt1] */
    @Override // gb2
    public final void w2(nb2 nb2Var) {
        jlb jlbVar;
        qnb qnbVar;
        nlb P0;
        w8d currentUser = nb2Var.getCurrentUser();
        ku1 ku1Var = this.a;
        if (!pm.G1(ku1Var.getParentActivity()) || (jlbVar = ku1Var.e) == null || currentUser == null || lc2.V(jlbVar)) {
            return;
        }
        rd7 messagesController = ku1Var.getMessagesController();
        long j = ku1Var.e.id;
        long j2 = currentUser.id;
        xj6 xj6Var = (xj6) messagesController.v1.f(j);
        if (xj6Var == null && (P0 = messagesController.P0(j)) != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                qnbVar = P0.participants.participants.get(i);
                if (qnbVar.user_id == j2) {
                    break;
                }
            }
        }
        qnbVar = (TLObject) xj6Var.f(j2);
        d(nb2Var, qnbVar);
    }

    @Override // gb2
    public final void x2(nb2 nb2Var) {
        n57 messageObject = nb2Var.getMessageObject();
        ku1 ku1Var = this.a;
        ku1Var.A5 = messageObject;
        ku1Var.L7();
    }

    @Override // gb2
    public final void y1() {
        ku1 ku1Var = this.a;
        ku1Var.o6();
        UndoView undoView = ku1Var.R3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, ku1Var.q6, null);
    }

    @Override // gb2
    public final void z() {
        this.a.Vc();
    }

    @Override // gb2
    public final void z1(nb2 nb2Var) {
        ku1 ku1Var = this.a;
        if (!ku1Var.getMessagesController().l5()) {
            bf bfVar = new bf(3, null, ku1Var.getParentActivity());
            bfVar.r(200L);
            ku1Var.getMessagesController().T0(new ec7(this, bfVar, nb2Var, (byte) 13));
        } else {
            if (nb2Var.getMessageObject() != null) {
                nb2Var.getMessageObject().u2 = Boolean.FALSE;
            }
            nb2Var.e4();
        }
    }

    @Override // gb2
    public final sg8 z2() {
        return this.a.fb;
    }
}
