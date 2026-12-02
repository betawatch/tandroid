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
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class yu1 implements sc2 {
    public final /* synthetic */ ov1 a;

    public yu1(ov1 ov1Var) {
        this.a = ov1Var;
    }

    @Override // sc2
    public final void A(yc2 yc2Var) {
        z77 messageObject;
        if (yc2Var == null || (messageObject = yc2Var.getMessageObject()) == null || messageObject.k == null) {
            return;
        }
        int e1 = messageObject.e1();
        ov1 ov1Var = this.a;
        if (ov1Var.pc == e1 && ov1Var.qc == 7) {
            return;
        }
        TLRPC.InputPeer j1 = ov1Var.getMessagesController().j1(z77.B0(messageObject.k));
        TL_iv.getRichMessage getrichmessage = new TL_iv.getRichMessage();
        getrichmessage.peer = j1;
        getrichmessage.id = e1;
        x01 x01Var = ov1Var.tc;
        if (x01Var != null) {
            x01Var.a(true);
            ov1Var.tc = null;
        }
        int[] iArr = new int[1];
        rq1 rq1Var = new rq1(ov1Var, e1, yc2Var, (byte) 2);
        rq1Var.b = new xj1(ov1Var, iArr, (byte) 14);
        ov1Var.tc = rq1Var;
        rq1Var.d();
        iArr[0] = ov1Var.getConnectionsManager().sendRequestTyped(getrichmessage, new hc((byte) 0), new dn1(ov1Var, rq1Var, iArr, yc2Var, messageObject, (byte) 2));
    }

    @Override // sc2
    public final boolean A0(long j) {
        TLRPC.ChatFull N0;
        ov1 ov1Var = this.a;
        TLRPC.Chat chat = ov1Var.e;
        if (chat == null || ae2.V(chat)) {
            return false;
        }
        fg7 messagesController = ov1Var.getMessagesController();
        long j2 = ov1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && M0 != null && M0.creator) {
            return true;
        }
        fl6 fl6Var = (fl6) messagesController.q1.f(j2);
        if (fl6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) fl6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override // sc2
    public final void B1(yc2 yc2Var, tq0 tq0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        z77 messageObject = yc2Var.getMessageObject();
        if (messageObject == null || (message = messageObject.k) == null) {
            return;
        }
        byte b = tq0Var.a;
        byte b2 = 4;
        ov1 ov1Var = this.a;
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    ov1Var.Y5(yc2Var, true, false, yc2Var.getLastTouchX(), yc2Var.getLastTouchY(), true, false, true);
                    return;
                } else {
                    if (b == 4) {
                        ov1Var.g2.k(messageObject.Y1(), true);
                        return;
                    }
                    return;
                }
            }
            if (message.suggested_post != null) {
                i = ((e) ov1Var).currentAccount;
                boolean A = ae2.A(i, ov1Var.e, 24);
                if (A) {
                    i2 = ((e) ov1Var).currentAccount;
                    ae2.A(i2, ov1Var.e, 5);
                }
                kg kgVar = new kg((Object) this, (Object) message, A, (Object) messageObject, (byte) 6);
                TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                ov1Var.s5(kgVar, nj.m(suggestedPost != null ? suggestedPost.price : null), !A);
                return;
            }
            return;
        }
        long n = bh3.n(message.from_id);
        y0 y0Var = new y0(this, message, (byte) 28);
        Pattern pattern = ij.a;
        Activity parentActivity = ov1Var.getParentActivity();
        byte b3 = 0;
        md mdVar = new md(0, null, parentActivity);
        String M0 = ue6.M0(2131744027, null);
        hd hdVar = mdVar.a;
        hdVar.S = M0;
        hdVar.U = gl.T2(ue6.a0(null, null, 2131744026, fg7.s1(dgc.t0).A1(n, false)));
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        frameLayout.setClipChildren(false);
        EditText editText = new EditText(parentActivity);
        cub.X(editText, etb.G6, null);
        editText.setHint(ue6.M0(2131744025, null));
        cub.D(editText, etb.H6, null);
        editText.setTextSize(1, 16.0f);
        editText.setBackground(etb.T(parentActivity));
        editText.setMaxLines(4);
        editText.setRawInputType(147457);
        editText.setImeOptions(6);
        editText.setFilters(new InputFilter[]{new zi(parentActivity)});
        editText.setPadding(ue6.a0 ? gl.M(24.0f) : 0, gl.M(8.0f), ue6.a0 ? 0 : gl.M(24.0f), gl.M(8.0f));
        editText.setSelection(editText.getText().toString().length());
        mdVar.n(frameLayout);
        mdVar.j(ue6.M0(2131751561, null), new o(y0Var, editText, b2));
        mdVar.g(ue6.M0(2131752562, null), null);
        hdVar.O = new ve(editText, b3);
        frameLayout.addView(editText, vxe.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
        editText.requestFocus();
        gl.e3(new c1(editText, (byte) 11), 100L);
        ov1Var.showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            cub.X(textView, etb.q7, null);
        }
    }

    @Override // sc2
    public final void C1() {
        atb atbVar;
        ov1 ov1Var = this.a;
        if (ov1Var.m1 == null || ov1Var.getParentActivity() == null) {
            return;
        }
        Context context = ov1Var.m1.getContext();
        atbVar = ((e) ov1Var).resourceProvider;
        wg5.U0(context, ov1Var, atbVar, null);
    }

    @Override // sc2
    public final void D0(yc2 yc2Var, boolean z) {
        f(yc2Var, z, true, false);
    }

    @Override // sc2
    public final boolean D1(gm gmVar) {
        TLRPC.InputStickerSet i1;
        int i;
        ov1 ov1Var = this.a;
        if (!ov1Var.getMessagesController().M3() && gmVar != null && !gmVar.standard) {
            long documentId = gmVar.getDocumentId();
            TLRPC.Document document = gmVar.document;
            if (document == null) {
                i = ((e) ov1Var).currentAccount;
                document = vl.e(i, documentId);
            }
            if (document != null && (i1 = z77.i1(document)) != null) {
                nv6.d0(dgc.t0).n0(i1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(i1);
                tz3 tz3Var = new tz3(ov1Var, ov1Var.getParentActivity(), ov1Var.Da, arrayList);
                lz3 lz3Var = tz3Var.l1;
                lz3Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(lz3Var);
                lz3Var.w = imageReceiver;
                if (lz3Var.d) {
                    imageReceiver.I();
                }
                lz3Var.x = true;
                lz3Var.y.e(true, 1.0f);
                lz3Var.w.Z(iq5.b(document), "140_140", iq5.c(ud4.x(document.thumbs, 90, false, null, false), document), "140_140", rq3.d(document.thumbs, etb.m6, 0.2f, true), 0L, null, null, 0);
                lz3Var.w.m0(7);
                ImageReceiver imageReceiver2 = lz3Var.w;
                imageReceiver2.v0 = true;
                imageReceiver2.u0 = true;
                imageReceiver2.M(1);
                ImageReceiver imageReceiver3 = lz3Var.w;
                imageReceiver3.x0 = true;
                imageReceiver3.p0(lz3Var);
                boolean X7 = ov1Var.X7();
                tz3Var.g0 = X7;
                tz3Var.h = X7;
                ov1Var.showDialog(tz3Var);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x04f6, code lost:
    
        if (r8.paid_reactions_available == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x04fc, code lost:
    
        if (r11.isEmpty() != false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0536, code lost:
    
        if (r6.f != null) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x053e, code lost:
    
        if (ae2.p0(r6.e) == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x0544, code lost:
    
        if (r11.isEmpty() != false) goto L159;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x05e7  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x06a5  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x06d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x06df  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0826 A[LOOP:2: B:226:0x0824->B:227:0x0826, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x088a  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x08a3  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x092f  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x07c4  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x04c7  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r11v42 */
    @Override // sc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean E(yc2 yc2Var, TLRPC.TodoItem todoItem) {
        nyb nybVar;
        TLRPC.TodoItem todoItem2;
        final int i;
        TLRPC.TodoCompletion todoCompletion;
        z77 z77Var;
        String str;
        boolean z;
        final ?? r11;
        ov1 ov1Var;
        nyb nybVar2;
        int i2;
        wl0 wl0Var;
        z77 z77Var2;
        boolean z2;
        boolean z3;
        boolean z4;
        wl0 wl0Var2;
        ViewGroup viewGroup;
        boolean z5;
        z77 z77Var3;
        qyb qybVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        ov1 ov1Var2;
        ul1 ul1Var;
        hx5 hx5Var;
        boolean z6;
        wl0 wl0Var3;
        int size;
        int i3;
        ViewGroup viewGroup2;
        qyb qybVar2;
        boolean z7;
        TLRPC.User user;
        TLRPC.User user2;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        String str2;
        boolean z8;
        final byte b;
        String str3;
        Calendar calendar;
        final ov1 ov1Var3 = this.a;
        if (ov1Var3.getParentActivity() != null && ov1Var3.getParentActivity() != null) {
            kj5 kj5Var = ov1Var3.M1;
            if (kj5Var != null && kj5Var.W) {
                kj5Var.f(true);
            }
            mt1 mt1Var = ov1Var3.Q1;
            if (mt1Var != null && mt1Var.W) {
                mt1Var.f(true);
            }
            z77 primaryMessageObject = yc2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia m1 = z77.m1(primaryMessageObject);
            if (primaryMessageObject != null && (m1 instanceof TLRPC.TL_messageMediaToDo)) {
                ov1Var3.v5 = primaryMessageObject;
                ov1Var3.w5 = null;
                final qyb qybVar3 = new qyb(ov1Var3.getParentActivity(), ov1Var3.getResourceProvider());
                final int i4 = todoItem.id;
                qybVar3.L = yc2Var;
                qybVar3.P = i4;
                z77 messageObject = yc2Var.getMessageObject();
                qybVar3.H = messageObject;
                qybVar3.I = messageObject != null && messageObject.O3();
                yc2 yc2Var2 = qybVar3.L;
                nyb nybVar3 = qybVar3.c;
                if (yc2Var2 != null) {
                    qybVar3.M = ov1Var3.R9 - gl.M(4.0f);
                    qybVar3.N = yc2Var.n;
                    if (yc2Var.getParent() instanceof View) {
                        View view = (View) yc2Var.getParent();
                        qybVar3.M = view.getY() + qybVar3.M;
                        qybVar3.N = view.getY() + qybVar3.N;
                    }
                    int width = qybVar3.L.getWidth();
                    int height = qybVar3.L.getHeight();
                    qybVar3.L.getHeight();
                    oyb oybVar = new oyb(qybVar3, qybVar3.getContext(), dgc.t0, qybVar3.L.getResourcesProvider(), i4, width, height);
                    qybVar3.J = oybVar;
                    qybVar3.L.r0(oybVar);
                    qybVar3.J.s0(qybVar3.L);
                    qybVar3.J.setDelegate(new pyb(qybVar3));
                    oyb oybVar2 = qybVar3.J;
                    z77 z77Var4 = qybVar3.H;
                    u77 currentMessagesGroup = qybVar3.L.getCurrentMessagesGroup();
                    yc2 yc2Var3 = qybVar3.L;
                    oybVar2.z3(z77Var4, currentMessagesGroup, yc2Var3.G, yc2Var3.F, yc2Var3.H, false);
                    nybVar3.addView(qybVar3.J, new FrameLayout.LayoutParams(qybVar3.L.getWidth(), height, 51));
                    zm8 zm8Var = new zm8(qybVar3.getContext(), dgc.t0, qybVar3.L.getResourcesProvider(), width, height, (byte) 1);
                    qybVar3.K = zm8Var;
                    qybVar3.L.t0(zm8Var);
                    qybVar3.L.r0(qybVar3.K);
                    qybVar3.K.s0(qybVar3.L);
                    qybVar3.K.setDelegate(new mof((byte) 27));
                    zm8 zm8Var2 = qybVar3.K;
                    z77 z77Var5 = qybVar3.H;
                    u77 currentMessagesGroup2 = qybVar3.L.getCurrentMessagesGroup();
                    yc2 yc2Var4 = qybVar3.L;
                    zm8Var2.z3(z77Var5, currentMessagesGroup2, yc2Var4.G, yc2Var4.F, yc2Var4.H, false);
                    nybVar3.addView(qybVar3.K, new FrameLayout.LayoutParams(qybVar3.L.getWidth(), height, 51));
                }
                vr1 vr1Var = qybVar3.e;
                vr1Var.bringToFront();
                nyb nybVar4 = qybVar3.d;
                nybVar4.bringToFront();
                qybVar3.h.bringToFront();
                vr1Var.v(false);
                atb atbVar = qybVar3.a;
                hx5 I = hx5.I(nybVar3, atbVar, null);
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) z77.m1(qybVar3.H);
                int i5 = 0;
                while (true) {
                    nybVar = nybVar3;
                    if (i5 >= tL_messageMediaToDo.todo.list.size()) {
                        todoItem2 = null;
                        i = -1;
                        break;
                    }
                    if (tL_messageMediaToDo.todo.list.get(i5).id == i4) {
                        todoItem2 = tL_messageMediaToDo.todo.list.get(i5);
                        i = i5;
                        break;
                    }
                    i5++;
                    nybVar3 = nybVar;
                }
                int i6 = 0;
                while (true) {
                    if (i6 >= tL_messageMediaToDo.completions.size()) {
                        todoCompletion = null;
                        break;
                    }
                    if (tL_messageMediaToDo.completions.get(i6).id == i4) {
                        todoCompletion = tL_messageMediaToDo.completions.get(i6);
                        break;
                    }
                    i6++;
                }
                if (!qybVar3.H.q()) {
                    z77Var = primaryMessageObject;
                    str = null;
                    z = false;
                } else if (todoCompletion != null) {
                    long j = todoCompletion.date * 1000;
                    try {
                        calendar = Calendar.getInstance();
                        z77Var = primaryMessageObject;
                    } catch (Exception e) {
                        e = e;
                        z77Var = primaryMessageObject;
                    }
                    try {
                        int i7 = calendar.get(6);
                        int i8 = calendar.get(1);
                        calendar.setTimeInMillis(j);
                        int i9 = calendar.get(6);
                        int i10 = calendar.get(1);
                        str3 = (i9 == i7 && i8 == i10) ? ue6.a0(null, null, 2131743721, ue6.D0().o0().format(new Date(j))) : (i9 + 1 == i7 && i8 == i10) ? ue6.a0(null, null, 2131743720, ue6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? ue6.a0(null, null, 2131743722, ue6.D0().p0().format(new Date(j)), ue6.D0().o0().format(new Date(j))) : ue6.a0(null, null, 2131743722, ue6.D0().B0().format(new Date(j)), ue6.D0().o0().format(new Date(j)));
                        b = 1;
                    } catch (Exception e2) {
                        e = e2;
                        b = 1;
                        zd4.g(e, true);
                        str3 = "LOC_ERR";
                        I.p(14, -1, str3);
                        I.k();
                        str = null;
                        z = false;
                        I.b(R.drawable.msg_cancel, ue6.M0(2131743692, null), new Runnable() { // from class: jyb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                int i11 = i4;
                                ov1 ov1Var4 = ov1Var3;
                                qyb qybVar4 = qybVar3;
                                switch (b2) {
                                    case 0:
                                        mm8 mm8Var = new mm8(ov1Var4);
                                        mm8Var.s0(z77.m1(qybVar4.H), false, i11);
                                        mm8Var.f0 = new u1a(qybVar4, ov1Var4, (byte) 13);
                                        ov1Var4.presentFragment(mm8Var);
                                        qybVar4.b(false);
                                        break;
                                    case 1:
                                        if (ov1Var4.W7()) {
                                            Toast.makeText(qybVar4.getContext(), ue6.M0(2131748236, null), 1).show();
                                        } else {
                                            oyb oybVar3 = qybVar4.J;
                                            oybVar3.P3(oybVar3.e2(i11), false);
                                        }
                                        qybVar4.b(true);
                                        break;
                                    default:
                                        if (ov1Var4.W7()) {
                                            Toast.makeText(qybVar4.getContext(), ue6.M0(2131748236, null), 1).show();
                                        } else {
                                            oyb oybVar4 = qybVar4.J;
                                            oybVar4.P3(oybVar4.e2(i11), false);
                                        }
                                        qybVar4.b(true);
                                        break;
                                }
                            }
                        }, false);
                        if (todoItem2 == null) {
                        }
                        if (qybVar3.H.u(ov1Var3.e)) {
                        }
                        ov1Var = ov1Var3;
                        nybVar2 = nybVar;
                        i2 = 51;
                        I.W(etb.p1(0.06f, etb.v0(etb.E8, atbVar)));
                        zl0 k = izd.k(atbVar);
                        wl0Var = qybVar3.G;
                        I.T(wl0Var, k, r11);
                        I.b0();
                        ViewGroup viewGroup3 = I.F;
                        qybVar3.R = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        qybVar3.R.setPivotY(0.0f);
                        nybVar4.addView(qybVar3.R, vxe.e(-2, -2, i2));
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        ov1Var.I6(z77Var, arrayList3, arrayList4, arrayList5);
                        ul1 ul1Var2 = new ul1(ov1Var, (byte) 10);
                        z77Var2 = qybVar3.H;
                        ArrayList arrayList6 = ov1Var.getMediaDataController().n;
                        if (ov1Var.y()) {
                        }
                        if (z77Var2.k3()) {
                        }
                        boolean z9 = z3;
                        if (!z2) {
                        }
                        if (ov1Var.e == null) {
                        }
                        wl0Var2 = wl0Var;
                        viewGroup = nybVar4;
                        if (!z2) {
                        }
                        z5 = false;
                        TLRPC.User user3 = ov1Var.f;
                        if (user3 == null) {
                        }
                        boolean z10 = z5;
                        hx5 J = hx5.J(nybVar2, ov1Var.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList3.size();
                        while (i3 < size) {
                        }
                        hx5Var.W(etb.p1(0.06f, etb.v0(etb.E8, atbVar)));
                        hx5Var.T(wl0Var3, izd.k(atbVar), false);
                        hx5Var.b0();
                        ViewGroup viewGroup4 = hx5Var.F;
                        qybVar.T = viewGroup4;
                        viewGroup4.setPivotX(0.0f);
                        qybVar.T.setPivotY(0.0f);
                        viewGroup.addView(qybVar.T, vxe.e(-2, -2, 51));
                        viewGroup2 = qybVar.T;
                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        qybVar2.e();
                        qybVar2.d0 = new hu1(this, (byte) 5);
                        qybVar2.show();
                        return z7;
                    }
                    I.p(14, -1, str3);
                    I.k();
                    str = null;
                    z = false;
                    I.b(R.drawable.msg_cancel, ue6.M0(2131743692, null), new Runnable() { // from class: jyb
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            int i11 = i4;
                            ov1 ov1Var4 = ov1Var3;
                            qyb qybVar4 = qybVar3;
                            switch (b2) {
                                case 0:
                                    mm8 mm8Var = new mm8(ov1Var4);
                                    mm8Var.s0(z77.m1(qybVar4.H), false, i11);
                                    mm8Var.f0 = new u1a(qybVar4, ov1Var4, (byte) 13);
                                    ov1Var4.presentFragment(mm8Var);
                                    qybVar4.b(false);
                                    break;
                                case 1:
                                    if (ov1Var4.W7()) {
                                        Toast.makeText(qybVar4.getContext(), ue6.M0(2131748236, null), 1).show();
                                    } else {
                                        oyb oybVar3 = qybVar4.J;
                                        oybVar3.P3(oybVar3.e2(i11), false);
                                    }
                                    qybVar4.b(true);
                                    break;
                                default:
                                    if (ov1Var4.W7()) {
                                        Toast.makeText(qybVar4.getContext(), ue6.M0(2131748236, null), 1).show();
                                    } else {
                                        oyb oybVar4 = qybVar4.J;
                                        oybVar4.P3(oybVar4.e2(i11), false);
                                    }
                                    qybVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                } else {
                    z77Var = primaryMessageObject;
                    str = null;
                    z = false;
                    final byte b2 = 2;
                    I.b(R.drawable.msg_select, ue6.M0(2131743729, null), new Runnable() { // from class: jyb
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            int i11 = i4;
                            ov1 ov1Var4 = ov1Var3;
                            qyb qybVar4 = qybVar3;
                            switch (b22) {
                                case 0:
                                    mm8 mm8Var = new mm8(ov1Var4);
                                    mm8Var.s0(z77.m1(qybVar4.H), false, i11);
                                    mm8Var.f0 = new u1a(qybVar4, ov1Var4, (byte) 13);
                                    ov1Var4.presentFragment(mm8Var);
                                    qybVar4.b(false);
                                    break;
                                case 1:
                                    if (ov1Var4.W7()) {
                                        Toast.makeText(qybVar4.getContext(), ue6.M0(2131748236, null), 1).show();
                                    } else {
                                        oyb oybVar3 = qybVar4.J;
                                        oybVar3.P3(oybVar3.e2(i11), false);
                                    }
                                    qybVar4.b(true);
                                    break;
                                default:
                                    if (ov1Var4.W7()) {
                                        Toast.makeText(qybVar4.getContext(), ue6.M0(2131748236, null), 1).show();
                                    } else {
                                        oyb oybVar4 = qybVar4.J;
                                        oybVar4.P3(oybVar4.e2(i11), false);
                                    }
                                    qybVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                }
                if (todoItem2 == null) {
                    I.b(R.drawable.menu_reply, ue6.M0(2131743713, str), new byb((Object) qybVar3, (Object) ov1Var3, (Object) todoItem2, (byte) 1), z);
                    if (z77.B0(qybVar3.H.k) < 0) {
                        fg7 s1 = fg7.s1(qybVar3.H.K1);
                        String q = bh3.q(s1.b2(z77.B0(qybVar3.H.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(s1.N2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-z77.B0(qybVar3.H.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(qybVar3.H.e1());
                        sb.append("?task=");
                        sb.append(todoItem2.id);
                        String sb2 = sb.toString();
                        str2 = null;
                        z8 = false;
                        I.b(R.drawable.msg_link, ue6.M0(2131751719, null), new pdb((Object) qybVar3, (Object) sb2, (byte) 18), false);
                    } else {
                        str2 = null;
                        z8 = false;
                    }
                    I.b(R.drawable.msg_copy, ue6.M0(2131751724, str2), new pdb((Object) qybVar3, (Object) todoItem2, (byte) 19), z8);
                    r11 = z8;
                } else {
                    r11 = z;
                }
                if (qybVar3.H.u(ov1Var3.e)) {
                    I.b(R.drawable.msg_edit, ue6.M0(2131743716, null), new Runnable() { // from class: jyb
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = r11;
                            int i11 = i;
                            ov1 ov1Var4 = ov1Var3;
                            qyb qybVar4 = qybVar3;
                            switch (b22) {
                                case 0:
                                    mm8 mm8Var = new mm8(ov1Var4);
                                    mm8Var.s0(z77.m1(qybVar4.H), false, i11);
                                    mm8Var.f0 = new u1a(qybVar4, ov1Var4, (byte) 13);
                                    ov1Var4.presentFragment(mm8Var);
                                    qybVar4.b(false);
                                    break;
                                case 1:
                                    if (ov1Var4.W7()) {
                                        Toast.makeText(qybVar4.getContext(), ue6.M0(2131748236, null), 1).show();
                                    } else {
                                        oyb oybVar3 = qybVar4.J;
                                        oybVar3.P3(oybVar3.e2(i11), false);
                                    }
                                    qybVar4.b(true);
                                    break;
                                default:
                                    if (ov1Var4.W7()) {
                                        Toast.makeText(qybVar4.getContext(), ue6.M0(2131748236, null), 1).show();
                                    } else {
                                        oyb oybVar4 = qybVar4.J;
                                        oybVar4.P3(oybVar4.e2(i11), false);
                                    }
                                    qybVar4.b(true);
                                    break;
                            }
                        }
                    }, r11);
                    if (tL_messageMediaToDo.todo.list.size() > 1) {
                        ov1Var = ov1Var3;
                        nybVar2 = nybVar;
                        i2 = 51;
                        I.b(R.drawable.msg_delete, ue6.M0(2131743717, null), new dka((Object) qybVar3, (Object) tL_messageMediaToDo, i4, (Object) ov1Var, (byte) 12), r11);
                        I.W(etb.p1(0.06f, etb.v0(etb.E8, atbVar)));
                        zl0 k2 = izd.k(atbVar);
                        wl0Var = qybVar3.G;
                        I.T(wl0Var, k2, r11);
                        I.b0();
                        ViewGroup viewGroup32 = I.F;
                        qybVar3.R = viewGroup32;
                        viewGroup32.setPivotX(0.0f);
                        qybVar3.R.setPivotY(0.0f);
                        nybVar4.addView(qybVar3.R, vxe.e(-2, -2, i2));
                        ArrayList arrayList32 = new ArrayList();
                        ArrayList arrayList42 = new ArrayList();
                        ArrayList arrayList52 = new ArrayList();
                        ov1Var.I6(z77Var, arrayList32, arrayList42, arrayList52);
                        ul1 ul1Var22 = new ul1(ov1Var, (byte) 10);
                        z77Var2 = qybVar3.H;
                        ArrayList arrayList62 = ov1Var.getMediaDataController().n;
                        z2 = ov1Var.y() && !ov1Var.W7() && ov1Var.f == null && z77Var2.w2() && !((ae2.T(ov1Var.e) && !ov1Var.e.megagroup) || ae2.p0(ov1Var.e) || arrayList62.isEmpty() || !z77Var2.k.reactions.can_see_list || z77Var2.k4());
                        if (z77Var2.k3()) {
                            TLRPC.ChatFull N0 = ov1Var.getMessagesController().N0(-z77Var2.Z0());
                            if (N0 != null) {
                                if (ov1Var.y()) {
                                    if (ov1Var.g4 == 5) {
                                        if (ov1Var.W7()) {
                                            if (!z77Var2.c4()) {
                                                if (N0.available_reactions instanceof TLRPC.TL_chatReactionsNone) {
                                                }
                                            }
                                        }
                                    }
                                }
                                z3 = false;
                            }
                            z3 = true;
                        } else {
                            if (!z77Var2.k4() && ov1Var.g4 != 5 && !ov1Var.y() && !ov1Var.W7() && z77Var2.c4()) {
                                if ((r8 = ov1Var.s8) != null) {
                                }
                            }
                            z3 = false;
                        }
                        boolean z92 = z3;
                        z4 = (!z2 || ov1Var.W7() || ov1Var.e == null || !z77Var2.O3() || !z77Var2.p4() || z77Var2.Y2() || z77Var2.n4() || z77Var2.m4() || z77Var2.k.media_unread || z77Var2.E4() || ConnectionsManager.getInstance(ov1Var.getCurrentAccount()).getCurrentTime() - z77Var2.k.date >= ov1Var.getMessagesController().l4.X0.f() || (!ae2.n0(ov1Var.e) && ae2.T(ov1Var.e)) || (chatFull = ov1Var.s8) == null || chatFull.participants_count > ov1Var.getMessagesController().l4.W0.f() || (z77Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || ov1Var.g4 == 3 || !z77Var2.z() || ae2.p0(ov1Var.e)) ? false : true;
                        if (ov1Var.e == null && !z77Var2.N3() && ae2.p0(ov1Var.e)) {
                            wl0Var2 = wl0Var;
                            if (ae2.A(ov1Var.getCurrentAccount(), ov1Var.e, 24)) {
                                viewGroup = nybVar4;
                                long j2 = ov1Var.e.linked_monoforum_id;
                                z77Var2.Z0();
                                if (!z2 && ov1Var.e == null && ov1Var.h == null && (user = ov1Var.f) != null && !rgc.D(user) && !rgc.B(ov1Var.f) && !rgc.u(ov1Var.f)) {
                                    user2 = ov1Var.f;
                                    if (!user2.bot && !rgc.C(user2.id) && (((userFull = ov1Var.t8) == null || !userFull.read_dates_private) && !ov1Var.W7() && z77Var2.O3() && z77Var2.p4() && !z77Var2.Y2() && !z77Var2.n4() && !z77Var2.m4() && !z77Var2.k.media_unread && !z77Var2.E4() && ov1Var.getConnectionsManager().getCurrentTime() - z77Var2.k.date < ov1Var.getMessagesController().l4.Y0.f() && !(z77Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                                        z5 = true;
                                        TLRPC.User user32 = ov1Var.f;
                                        boolean z11 = ((user32 == null && (rgc.B(user32) || rgc.u(ov1Var.f))) || ov1Var.W7() || !z77Var2.X2() || (z77Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                                        boolean z102 = z5;
                                        hx5 J2 = hx5.J(nybVar2, ov1Var.getResourceProvider(), null, !z2 || z4);
                                        if (z4) {
                                            z77Var3 = z77Var2;
                                            qybVar = qybVar3;
                                            arrayList = arrayList42;
                                            arrayList2 = arrayList52;
                                            ov1Var2 = ov1Var;
                                            ul1Var = ul1Var22;
                                            hx5Var = J2;
                                            z6 = z92;
                                            wl0Var3 = wl0Var2;
                                            if (z102) {
                                                hx5Var.r(new d97(qybVar.getContext(), 0, z77Var3, new iyb(qybVar, (byte) 0), qybVar.a), vxe.o(-1, 36));
                                                hx5Var.k();
                                            } else if (z11) {
                                                hx5Var.r(new d97(qybVar.getContext(), 1, z77Var3, new iyb(qybVar, (byte) 2), qybVar.a), vxe.o(-1, 36));
                                                hx5Var.k();
                                            }
                                        } else {
                                            j97 j97Var = new j97(qybVar3.getContext(), ov1Var.getCurrentAccount(), z77Var2, ov1Var.e);
                                            FrameLayout frameLayout = new FrameLayout(qybVar3.getContext());
                                            frameLayout.addView(j97Var, vxe.c(36.0f, -1));
                                            hx5 M = J2.M();
                                            a8 a8Var = new a8(0, qybVar3.a, qybVar3.getContext(), true, false);
                                            a8Var.setItemHeight(44);
                                            z77Var3 = z77Var2;
                                            a8Var.j(ue6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                                            a8Var.getTextView().setPadding(ue6.a0 ? 0 : gl.M(40.0f), 0, ue6.a0 ? gl.M(40.0f) : 0, 0);
                                            FrameLayout frameLayout2 = new FrameLayout(qybVar3.getContext());
                                            LinearLayout linearLayout = new LinearLayout(qybVar3.getContext());
                                            cub.h(etb.G8, atbVar, linearLayout);
                                            linearLayout.setOrientation(1);
                                            arrayList2 = arrayList52;
                                            ov1Var2 = ov1Var;
                                            ub9 a = j97Var.a();
                                            frameLayout2.addView(a8Var);
                                            linearLayout.addView(frameLayout2);
                                            z6 = z92;
                                            linearLayout.addView(new j8(qybVar3.getContext(), atbVar), vxe.o(-1, 8));
                                            frameLayout2.setOnClickListener(new um8(J2, (byte) 1));
                                            ul1Var = ul1Var22;
                                            arrayList = arrayList42;
                                            wl0Var3 = wl0Var2;
                                            myb mybVar = new myb(qybVar3, j97Var, ov1Var2, a, linearLayout, J2, M);
                                            hx5Var = J2;
                                            qybVar = qybVar3;
                                            j97Var.setOnClickListener(mybVar);
                                            linearLayout.addView(a, vxe.o(-1, -2));
                                            M.q(linearLayout);
                                            hx5Var.q(frameLayout);
                                            hx5Var.k();
                                        }
                                        size = arrayList32.size();
                                        for (i3 = 0; i3 < size; i3++) {
                                            hx5Var.b(((Integer) arrayList32.get(i3)).intValue(), (CharSequence) arrayList.get(i3), new z39((Object) qybVar, (Object) ul1Var, ((Integer) arrayList2.get(i3)).intValue(), (byte) 28), false);
                                        }
                                        hx5Var.W(etb.p1(0.06f, etb.v0(etb.E8, atbVar)));
                                        hx5Var.T(wl0Var3, izd.k(atbVar), false);
                                        hx5Var.b0();
                                        ViewGroup viewGroup42 = hx5Var.F;
                                        qybVar.T = viewGroup42;
                                        viewGroup42.setPivotX(0.0f);
                                        qybVar.T.setPivotY(0.0f);
                                        viewGroup.addView(qybVar.T, vxe.e(-2, -2, 51));
                                        viewGroup2 = qybVar.T;
                                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup2).setOnSizeChangedListener(new lyb(qybVar, (byte) 0));
                                            qybVar.T.setOnTouchListener(new a7(qybVar, (byte) 17));
                                        }
                                        if (z6) {
                                            qybVar2 = qybVar;
                                            z7 = true;
                                        } else {
                                            ov1 ov1Var4 = ov1Var2;
                                            a99 a99Var = new a99((ov1Var2.getUserConfig().e() > ov1Var2.a() ? 1 : (ov1Var2.getUserConfig().e() == ov1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, ov1Var2.getCurrentAccount(), qybVar.a, qybVar.getContext(), ov1Var4);
                                            a99Var.a = true;
                                            a99Var.setPadding(gl.M(4.0f) + (ue6.a0 ? 0 : 24), gl.M(4.0f), gl.M(4.0f) + (ue6.a0 ? 24 : 0), gl.M(22.0f));
                                            qybVar2 = qybVar;
                                            z77 z77Var6 = z77Var3;
                                            a99Var.setDelegate(new e4d(qybVar2, ov1Var4, z77Var6, a99Var, false, (byte) 16));
                                            qybVar2.Q = a99Var;
                                            viewGroup.addView(a99Var, vxe.e(-2, (int) ((a99Var.getTopOffset() / gl.p) + 52.0f + 22.0f), 51));
                                            z7 = true;
                                            a99Var.m(z77Var6, ov1Var4.s8, true);
                                            qybVar2.Q.setTransitionProgress(1.0f);
                                        }
                                        qybVar2.e();
                                        qybVar2.d0 = new hu1(this, (byte) 5);
                                        qybVar2.show();
                                        return z7;
                                    }
                                }
                                z5 = false;
                                TLRPC.User user322 = ov1Var.f;
                                if (user322 == null) {
                                }
                                boolean z1022 = z5;
                                hx5 J22 = hx5.J(nybVar2, ov1Var.getResourceProvider(), null, !z2 || z4);
                                if (z4) {
                                }
                                size = arrayList32.size();
                                while (i3 < size) {
                                }
                                hx5Var.W(etb.p1(0.06f, etb.v0(etb.E8, atbVar)));
                                hx5Var.T(wl0Var3, izd.k(atbVar), false);
                                hx5Var.b0();
                                ViewGroup viewGroup422 = hx5Var.F;
                                qybVar.T = viewGroup422;
                                viewGroup422.setPivotX(0.0f);
                                qybVar.T.setPivotY(0.0f);
                                viewGroup.addView(qybVar.T, vxe.e(-2, -2, 51));
                                viewGroup2 = qybVar.T;
                                if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                }
                                if (z6) {
                                }
                                qybVar2.e();
                                qybVar2.d0 = new hu1(this, (byte) 5);
                                qybVar2.show();
                                return z7;
                            }
                        } else {
                            wl0Var2 = wl0Var;
                        }
                        viewGroup = nybVar4;
                        if (!z2) {
                            user2 = ov1Var.f;
                            if (!user2.bot) {
                                z5 = true;
                                TLRPC.User user3222 = ov1Var.f;
                                if (user3222 == null) {
                                }
                                boolean z10222 = z5;
                                hx5 J222 = hx5.J(nybVar2, ov1Var.getResourceProvider(), null, !z2 || z4);
                                if (z4) {
                                }
                                size = arrayList32.size();
                                while (i3 < size) {
                                }
                                hx5Var.W(etb.p1(0.06f, etb.v0(etb.E8, atbVar)));
                                hx5Var.T(wl0Var3, izd.k(atbVar), false);
                                hx5Var.b0();
                                ViewGroup viewGroup4222 = hx5Var.F;
                                qybVar.T = viewGroup4222;
                                viewGroup4222.setPivotX(0.0f);
                                qybVar.T.setPivotY(0.0f);
                                viewGroup.addView(qybVar.T, vxe.e(-2, -2, 51));
                                viewGroup2 = qybVar.T;
                                if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                }
                                if (z6) {
                                }
                                qybVar2.e();
                                qybVar2.d0 = new hu1(this, (byte) 5);
                                qybVar2.show();
                                return z7;
                            }
                        }
                        z5 = false;
                        TLRPC.User user32222 = ov1Var.f;
                        if (user32222 == null) {
                        }
                        boolean z102222 = z5;
                        hx5 J2222 = hx5.J(nybVar2, ov1Var.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList32.size();
                        while (i3 < size) {
                        }
                        hx5Var.W(etb.p1(0.06f, etb.v0(etb.E8, atbVar)));
                        hx5Var.T(wl0Var3, izd.k(atbVar), false);
                        hx5Var.b0();
                        ViewGroup viewGroup42222 = hx5Var.F;
                        qybVar.T = viewGroup42222;
                        viewGroup42222.setPivotX(0.0f);
                        qybVar.T.setPivotY(0.0f);
                        viewGroup.addView(qybVar.T, vxe.e(-2, -2, 51));
                        viewGroup2 = qybVar.T;
                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        qybVar2.e();
                        qybVar2.d0 = new hu1(this, (byte) 5);
                        qybVar2.show();
                        return z7;
                    }
                }
                ov1Var = ov1Var3;
                nybVar2 = nybVar;
                i2 = 51;
                I.W(etb.p1(0.06f, etb.v0(etb.E8, atbVar)));
                zl0 k22 = izd.k(atbVar);
                wl0Var = qybVar3.G;
                I.T(wl0Var, k22, r11);
                I.b0();
                ViewGroup viewGroup322 = I.F;
                qybVar3.R = viewGroup322;
                viewGroup322.setPivotX(0.0f);
                qybVar3.R.setPivotY(0.0f);
                nybVar4.addView(qybVar3.R, vxe.e(-2, -2, i2));
                ArrayList arrayList322 = new ArrayList();
                ArrayList arrayList422 = new ArrayList();
                ArrayList arrayList522 = new ArrayList();
                ov1Var.I6(z77Var, arrayList322, arrayList422, arrayList522);
                ul1 ul1Var222 = new ul1(ov1Var, (byte) 10);
                z77Var2 = qybVar3.H;
                ArrayList arrayList622 = ov1Var.getMediaDataController().n;
                if (ov1Var.y()) {
                }
                if (z77Var2.k3()) {
                }
                boolean z922 = z3;
                if (!z2) {
                }
                if (ov1Var.e == null) {
                }
                wl0Var2 = wl0Var;
                viewGroup = nybVar4;
                if (!z2) {
                }
                z5 = false;
                TLRPC.User user322222 = ov1Var.f;
                if (user322222 == null) {
                }
                boolean z1022222 = z5;
                hx5 J22222 = hx5.J(nybVar2, ov1Var.getResourceProvider(), null, !z2 || z4);
                if (z4) {
                }
                size = arrayList322.size();
                while (i3 < size) {
                }
                hx5Var.W(etb.p1(0.06f, etb.v0(etb.E8, atbVar)));
                hx5Var.T(wl0Var3, izd.k(atbVar), false);
                hx5Var.b0();
                ViewGroup viewGroup422222 = hx5Var.F;
                qybVar.T = viewGroup422222;
                viewGroup422222.setPivotX(0.0f);
                qybVar.T.setPivotY(0.0f);
                viewGroup.addView(qybVar.T, vxe.e(-2, -2, 51));
                viewGroup2 = qybVar.T;
                if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z6) {
                }
                qybVar2.e();
                qybVar2.d0 = new hu1(this, (byte) 5);
                qybVar2.show();
                return z7;
            }
        }
        return false;
    }

    @Override // sc2
    public final void F(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
        if (yc2Var == null || document == null) {
            return;
        }
        ov1 ov1Var = this.a;
        if (ov1Var.getParentLayout() == null || !Z1(yc2Var)) {
            return;
        }
        boolean J3 = z77.J3(document);
        yc2Var.setScrimBlockBounds(rectF);
        hx5 K = hx5.K(ov1Var, yc2Var);
        K.b(R.drawable.msg_download, ue6.M0(J3 ? 2131745626 : 2131745646, null), new co1(this, yc2Var, document, (byte) 6), false);
        K.p = new ju1(yc2Var, rectF, (byte) 0);
        K.c0();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // sc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(yc2 yc2Var) {
        z77 messageObject;
        TLRPC.MessageReplies messageReplies;
        int i;
        long j;
        u77 currentMessagesGroup = yc2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (z77) arrayList.get(0);
                z77 z77Var = messageObject;
                messageReplies = z77Var.k.replies;
                if (messageReplies == null) {
                    i = messageReplies.read_max_id;
                    j = messageReplies.channel_id;
                } else {
                    i = -1;
                    j = 0;
                }
                int i2 = i;
                long j2 = j;
                ov1 ov1Var = this.a;
                ov1Var.pa(ov1Var.e.id, z77Var, z77Var.e1(), j2, i2, 0, null);
            }
        }
        messageObject = yc2Var.getMessageObject();
        z77 z77Var2 = messageObject;
        messageReplies = z77Var2.k.replies;
        if (messageReplies == null) {
        }
        int i22 = i;
        long j22 = j;
        ov1 ov1Var2 = this.a;
        ov1Var2.pa(ov1Var2.e.id, z77Var2, z77Var2.e1(), j22, i22, 0, null);
    }

    @Override // sc2
    public final void G(yc2 yc2Var) {
        z77 messageObject = yc2Var.getMessageObject();
        messageObject.k.summarizedOpen = !r1.summarizedOpen;
        messageObject.f6(true);
        ov1 ov1Var = this.a;
        ov1Var.getMessagesStorage().Z1(z77.B0(messageObject.k), messageObject.k);
        ov1Var.getMessagesController().j4.g(messageObject, true, false);
        f(yc2Var, true, false, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x00ff, code lost:
    
        if (bh3.n(r5) != r8.l6) goto L77;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013f  */
    @Override // sc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(yc2 yc2Var, int i, float f, float f2, boolean z) {
        Integer num;
        String str;
        TLRPC.MessageReplyHeader messageReplyHeader;
        String str2;
        byte[] bArr;
        TLRPC.MessageReplyHeader messageReplyHeader2;
        byte[] bArr2;
        TLRPC.Message message;
        String str3;
        long j;
        boolean z2;
        TLRPC.Chat M0;
        TLRPC.Message message2;
        TLRPC.MessageReplyHeader messageReplyHeader3;
        TLRPC.MessageReplyHeader messageReplyHeader4;
        TLRPC.Chat M02;
        TLRPC.MessageReplyHeader messageReplyHeader5;
        z77 z77Var;
        TLRPC.MessageReplyHeader messageReplyHeader6;
        TLRPC.MessageReplyHeader messageReplyHeader7;
        TLRPC.Message message3;
        TL_stories.StoryItem storyItem;
        a aVar;
        boolean b = b();
        ov1 ov1Var = this.a;
        if (!b && !z) {
            aVar = ((e) ov1Var).actionBar;
            if ((aVar.C() || ov1Var.b8()) && !ov1Var.w9.y(yc2Var.getMessageObject())) {
                ov1Var.Ra(yc2Var, f, f2, !yc2Var.E2(f));
                return;
            }
            return;
        }
        if (rgc.B(ov1Var.f)) {
            Z0(yc2Var);
            return;
        }
        z77 messageObject = yc2Var.getMessageObject();
        if (messageObject != null) {
            if (messageObject.e4() && (storyItem = (message3 = messageObject.k).replyStory) != null) {
                if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    et2.u(null, 2131744247, p31.b0(ov1Var), R.raw.story_bomb1, 36);
                    return;
                }
                storyItem.dialogId = bh3.n(message3.reply_to.peer);
                storyItem.messageId = messageObject.e1();
                storyItem.messageType = 3;
                vbb.b(storyItem, ov1Var.f);
                ov1Var.getOrCreateStoryViewer().J(ov1Var.getParentActivity(), storyItem, mbb.a(ov1Var.A0));
                return;
            }
            TLRPC.Message message4 = messageObject.k;
            if (message4 == null || (messageReplyHeader7 = message4.reply_to) == null || (messageReplyHeader7.flags & 2048) == 0) {
                if (message4 != null && (messageReplyHeader2 = message4.reply_to) != null && (bArr2 = messageReplyHeader2.poll_option) != null) {
                    num = null;
                    str2 = null;
                    bArr = bArr2;
                } else if (message4 == null || (messageReplyHeader = message4.reply_to) == null || !messageReplyHeader.quote) {
                    num = null;
                    str = null;
                } else {
                    String str4 = messageReplyHeader.quote_text;
                    r9 = (messageReplyHeader.flags & 1024) != 0 ? messageReplyHeader.quote_offset : -1;
                    num = null;
                    str2 = str4;
                    bArr = 0;
                }
                long j2 = ov1Var.l6;
                message = messageObject.k;
                if (message == null && (messageReplyHeader6 = message.reply_to) != null) {
                    TLRPC.Peer peer = messageReplyHeader6.reply_to_peer_id;
                    if (peer == null) {
                        str3 = str2;
                        TLRPC.MessageFwdHeader messageFwdHeader = messageReplyHeader6.reply_from;
                        if (messageFwdHeader != null) {
                            TLRPC.Peer peer2 = messageFwdHeader.from_id;
                            if (peer2 != null) {
                                if (!(peer2 instanceof TLRPC.TL_peerUser)) {
                                    j2 = bh3.n(peer2);
                                }
                                j = Long.MAX_VALUE;
                            } else {
                                TLRPC.Peer peer3 = messageFwdHeader.saved_from_peer;
                                if (peer3 != null) {
                                    j2 = bh3.n(peer3);
                                }
                                j = Long.MAX_VALUE;
                            }
                        }
                    } else {
                        if (!(peer instanceof TLRPC.TL_peerUser)) {
                            long n = bh3.n(peer);
                            z2 = true;
                            j = n;
                            str3 = str2;
                            M0 = j >= 0 ? ov1Var.getMessagesController().M0(Long.valueOf(-j)) : null;
                            if (j != Long.MAX_VALUE) {
                                boolean z3 = z2;
                                if (j == ov1Var.l6 || M0 == null || ae2.t0(M0) || (!M0.left && !M0.kicked)) {
                                    if (((j == ov1Var.l6 && (!ae2.c0(ov1Var.e) || !z3)) || j == Long.MAX_VALUE) && (ov1Var.g4 != 3 || ((z77Var = messageObject.C) != null && z77Var.P1() == ov1Var.c()))) {
                                        int i2 = ov1Var.g4;
                                        if (i2 == 2 || i2 == 1) {
                                            ov1Var.p9.m(i);
                                            ov1Var.finishFragment();
                                            return;
                                        }
                                        if (bArr != 0) {
                                            ov1Var.k8 = bArr;
                                        } else if (num != null) {
                                            ov1Var.j8 = num;
                                        } else {
                                            TLRPC.Message message5 = messageObject.k;
                                            if (message5 != null && (messageReplyHeader5 = message5.reply_to) != null && messageReplyHeader5.quote) {
                                                ov1Var.g8 = true;
                                                ov1Var.i8 = messageReplyHeader5.quote_text;
                                                ov1Var.l8 = r9;
                                                ov1Var.f8 = true;
                                            }
                                        }
                                        va7 va7Var = new va7((Object) this, i, (Object) messageObject, (Object) num, (Object) bArr, (byte) 10);
                                        if (!ov1Var.D0.O) {
                                            va7Var.run();
                                            return;
                                        }
                                        ov1Var.G3 = false;
                                        ov1Var.Kb(false, true, false);
                                        ov1Var.md(ov1Var.getMediaDataController().e0(), ov1Var.getMediaDataController().f1, ov1Var.getMediaDataController().k0());
                                        gl.e3(va7Var, 80L);
                                        return;
                                    }
                                    Integer num2 = num;
                                    byte[] bArr3 = bArr;
                                    if (LaunchActivity.H1 != null) {
                                        x01 x01Var = ov1Var.tc;
                                        if (x01Var != null) {
                                            x01Var.a(false);
                                            ov1Var.tc = null;
                                        }
                                        LaunchActivity launchActivity = LaunchActivity.H1;
                                        final ut utVar = new ut(this, messageObject, yc2Var);
                                        ov1Var.tc = utVar;
                                        int e1 = messageObject.e1();
                                        ArrayList arrayList = launchActivity.e0;
                                        if (j < 0 && (M02 = fg7.s1(launchActivity.P).M0(Long.valueOf(-j))) != null && ae2.c0(M02)) {
                                            utVar.d();
                                            final byte b2 = 0;
                                            launchActivity.l0(j, Integer.valueOf(i), str3, num2, bArr3, new Runnable() { // from class: s36
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b3 = b2;
                                                    ut utVar2 = utVar;
                                                    switch (b3) {
                                                        case 0:
                                                            String str5 = LaunchActivity.C1;
                                                            utVar2.c(false);
                                                            break;
                                                        default:
                                                            String str6 = LaunchActivity.C1;
                                                            utVar2.c(false);
                                                            break;
                                                    }
                                                }
                                            }, e1, r9);
                                            return;
                                        }
                                        String str5 = str3;
                                        int i3 = r9;
                                        utVar.d();
                                        Bundle bundle = new Bundle();
                                        if (j >= 0) {
                                            bundle.putLong("user_id", j);
                                        } else {
                                            long j3 = -j;
                                            TLRPC.Chat M03 = fg7.s1(launchActivity.P).M0(Long.valueOf(j3));
                                            if (M03 != null && M03.forum) {
                                                final byte b3 = 1;
                                                launchActivity.l0(j, Integer.valueOf(i), str5, num2, bArr3, new Runnable() { // from class: s36
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        byte b32 = b3;
                                                        ut utVar2 = utVar;
                                                        switch (b32) {
                                                            case 0:
                                                                String str52 = LaunchActivity.C1;
                                                                utVar2.c(false);
                                                                break;
                                                            default:
                                                                String str6 = LaunchActivity.C1;
                                                                utVar2.c(false);
                                                                break;
                                                        }
                                                    }
                                                }, e1, i3);
                                                return;
                                            }
                                            bundle.putLong("chat_id", j3);
                                        }
                                        bundle.putInt("message_id", i);
                                        e eVar = !arrayList.isEmpty() ? (e) m00.g(1, arrayList) : null;
                                        if (eVar == null || fg7.s1(launchActivity.P).C(bundle, eVar, null, null)) {
                                            gl.d3(new f36(launchActivity, bundle, bArr3, i, num2, str5, i3, j, utVar, eVar));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            message2 = messageObject.k;
                            if (message2 != null || (messageReplyHeader4 = message2.reply_to) == null || TextUtils.isEmpty(messageReplyHeader4.quote_text) || !messageObject.c1 || messageObject.d1 || messageObject.O5()) {
                                TLRPC.Message message6 = messageObject.k;
                                p31.b0(ov1Var).Q(R.raw.error, 36, ue6.M0((message6 == null && (messageReplyHeader3 = message6.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? ae2.T(M0) ? 2131746146 : 2131746147 : 2131746145 : (M0 == null && M0.megagroup) ? 2131745970 : !ae2.T(M0) ? 2131745971 : 2131745972, null)).k(true);
                            } else {
                                messageObject.d1 = true;
                                ov1Var.Xc(messageObject, true);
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
                    message2 = messageObject.k;
                    if (message2 != null) {
                    }
                    TLRPC.Message message62 = messageObject.k;
                    p31.b0(ov1Var).Q(R.raw.error, 36, ue6.M0((message62 == null && (messageReplyHeader3 = message62.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? ae2.T(M0) ? 2131746146 : 2131746147 : 2131746145 : (M0 == null && M0.megagroup) ? 2131745970 : !ae2.T(M0) ? 2131745971 : 2131745972, null)).k(true);
                }
                str3 = str2;
                j = j2;
                z2 = false;
                if (j >= 0) {
                }
                if (j != Long.MAX_VALUE) {
                }
                message2 = messageObject.k;
                if (message2 != null) {
                }
                TLRPC.Message message622 = messageObject.k;
                p31.b0(ov1Var).Q(R.raw.error, 36, ue6.M0((message622 == null && (messageReplyHeader3 = message622.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? ae2.T(M0) ? 2131746146 : 2131746147 : 2131746145 : (M0 == null && M0.megagroup) ? 2131745970 : !ae2.T(M0) ? 2131745971 : 2131745972, null)).k(true);
            }
            num = Integer.valueOf(messageReplyHeader7.todo_item_id);
            str = null;
            str2 = str;
            bArr = str;
            long j22 = ov1Var.l6;
            message = messageObject.k;
            if (message == null) {
            }
            str3 = str2;
            j = j22;
            z2 = false;
            if (j >= 0) {
            }
            if (j != Long.MAX_VALUE) {
            }
            message2 = messageObject.k;
            if (message2 != null) {
            }
            TLRPC.Message message6222 = messageObject.k;
            p31.b0(ov1Var).Q(R.raw.error, 36, ue6.M0((message6222 == null && (messageReplyHeader3 = message6222.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? ae2.T(M0) ? 2131746146 : 2131746147 : 2131746145 : (M0 == null && M0.megagroup) ? 2131745970 : !ae2.T(M0) ? 2131745971 : 2131745972, null)).k(true);
        }
    }

    @Override // sc2
    public final void I1(yc2 yc2Var, TLObject tLObject, boolean z) {
        wn5 wn5Var;
        int i;
        int i2;
        wn5 wn5Var2;
        ov1 ov1Var = this.a;
        if (ov1Var.getParentActivity() == null || tLObject == null) {
            return;
        }
        wn5Var = ((e) ov1Var).parentLayout;
        if (wn5Var != null) {
            wn5Var2 = ((e) ov1Var).parentLayout;
            if (((ActionBarLayout) wn5Var2).w()) {
                return;
            }
        }
        Bundle bundle = new Bundle();
        boolean z2 = tLObject instanceof TLRPC.Chat;
        if (z2) {
            bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
        } else if (!(tLObject instanceof TLRPC.User)) {
            return;
        } else {
            bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
        }
        byte b = 0;
        if (!z || !z2) {
            if (ae2.V(z2 ? (TLRPC.Chat) tLObject : null)) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                i = ((e) ov1Var).currentAccount;
                long j = -chat.id;
                long j2 = chat.min ? 0L : chat.access_hash;
                i2 = ((e) ov1Var).currentAccount;
                ec4 ec4Var = new ec4(j, j2, 0, "open_channel", null, "channel_rec", null, bc4.g(i2), Utilities.b.nextLong());
                String i3 = bc4.i(i);
                if (i3 != null) {
                    bc4.e.postRunnable(new ub4(i3, ec4Var, b));
                }
            }
            ov1Var.presentFragment(new ov1(bundle));
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, ov1Var.getResourceProvider(), ov1Var.getParentActivity());
        cub.h(etb.G8, ov1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        a8 a8Var = new a8(ov1Var.getParentActivity(), false, false);
        a8Var.j(ue6.M0(2131747525, null), R.drawable.msg_channel, null);
        a8Var.setMinimumWidth(or7.p2);
        a8Var.setOnClickListener(new f91(this, (byte) 9));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        a8 a8Var2 = new a8(ov1Var.getParentActivity(), false, false);
        a8Var2.j(ue6.M0(2131746376, null), R.drawable.msg_addbot, null);
        a8Var2.setMinimumWidth(or7.p2);
        a8Var2.setOnClickListener(new c0(this, (TLRPC.Chat) tLObject, yc2Var, (byte) 19));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
        ov1 ov1Var2 = new ov1(bundle);
        ov1Var2.ia = true;
        ov1Var.presentFragmentAsPreviewWithMenu(ov1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
        ov1Var.p5();
    }

    @Override // sc2
    public final boolean J0(yc2 yc2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        int i;
        int i2;
        boolean l3 = z77.l3(yc2Var.getMessageObject().k);
        ov1 ov1Var = this.a;
        if (l3) {
            TLRPC.Message message = yc2Var.getMessageObject().k;
            long n = bh3.n(message != null ? message.from_id : null);
            p31 b0 = p31.b0(ov1Var);
            i2 = ((e) ov1Var).currentAccount;
            b0.Q(R.raw.passcode_lock_close, 36, gl.T2(ue6.a0(null, null, 2131743727, bh3.k(i2, n)))).k(true);
            return false;
        }
        if (!yc2Var.getMessageObject().q()) {
            TLRPC.Message message2 = yc2Var.getMessageObject().k;
            long n2 = bh3.n(message2 != null ? message2.from_id : null);
            p31 b02 = p31.b0(ov1Var);
            i = ((e) ov1Var).currentAccount;
            b02.Q(R.raw.passcode_lock_close, 36, gl.T2(ue6.a0(null, null, 2131743728, bh3.k(i, n2)))).k(true);
            return false;
        }
        if (!ov1Var.getUserConfig().p()) {
            p31.b0(ov1Var).Q(R.raw.star_premium_2, 36, gl.O2(ue6.M0(2131743704, null), -1, 2, new hu1(this, (byte) 9), null)).k(true);
            return false;
        }
        final long M = ae2.M(ov1Var.e, ov1Var.s8, true);
        final oca sendMessagesHelper = ov1Var.getSendMessagesHelper();
        final z77 messageObject = yc2Var.getMessageObject();
        sendMessagesHelper.getClass();
        if (messageObject == null) {
            return true;
        }
        final int hash = Objects.hash(Long.valueOf(z77.B0(messageObject.k)), Integer.valueOf(messageObject.e1()), Integer.valueOf(todoItem.id));
        sendMessagesHelper.I.put(Integer.valueOf(hash), Boolean.valueOf(z));
        TLRPC.TL_messages_toggleTodoCompleted tL_messages_toggleTodoCompleted = new TLRPC.TL_messages_toggleTodoCompleted();
        tL_messages_toggleTodoCompleted.msg_id = messageObject.e1();
        tL_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().j1(z77.B0(messageObject.k));
        if (z) {
            tL_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
        } else {
            tL_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
        }
        sendMessagesHelper.getConnectionsManager().sendRequest(tL_messages_toggleTodoCompleted, new RequestDelegate() { // from class: zba
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                oca ocaVar = oca.this;
                final boolean z2 = z;
                if (tL_error == null) {
                    final vi7 messagesStorage = ocaVar.getMessagesStorage();
                    z77 z77Var = messageObject;
                    final long B0 = z77.B0(z77Var.k);
                    final int e1 = z77Var.e1();
                    final int i3 = todoItem.id;
                    final long e = messagesStorage.getUserConfig().e();
                    final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                    zp3 zp3Var = messagesStorage.a;
                    final long j = M;
                    zp3Var.c(new Runnable() { // from class: ai7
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
                            vi7 vi7Var = vi7.this;
                            long j2 = B0;
                            int i4 = e1;
                            long j3 = e;
                            long j4 = j;
                            int i5 = i3;
                            boolean z3 = z2;
                            int i6 = currentTime;
                            SQLiteCursor sQLiteCursor3 = null;
                            try {
                                sQLiteCursor = vi7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                try {
                                    if (sQLiteCursor.next() && (byteBufferValue2 = sQLiteCursor.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), true);
                                        TLdeserialize.readAttachPath(byteBufferValue2, j3);
                                        byteBufferValue2.reuse();
                                        sQLiteCursor.dispose();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                                            z77.Y5(vi7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia, i5, z3, i6);
                                            sQLitePreparedStatement = vi7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                                            try {
                                                sQLitePreparedStatement.requery();
                                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                                z77.p5(TLdeserialize);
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
                                                    zd4.g(e, true);
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                        sQLiteCursor = null;
                                                    }
                                                    if (sQLitePreparedStatement2 != null) {
                                                        sQLitePreparedStatement2.dispose();
                                                        sQLitePreparedStatement3 = null;
                                                        if (vi7Var.u0(5, j2)) {
                                                        }
                                                    } else {
                                                        sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                        if (vi7Var.u0(5, j2)) {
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
                                if (vi7Var.u0(5, j2)) {
                                    try {
                                        sQLiteCursor2 = sQLiteCursor;
                                        try {
                                            queryFinalized = vi7Var.b.queryFinalized("SELECT data FROM messages_topics WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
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
                                            zd4.g(e, true);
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
                                        TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                        TLdeserialize2.readAttachPath(byteBufferValue, j3);
                                        byteBufferValue.reuse();
                                        TLRPC.MessageMedia messageMedia2 = TLdeserialize2.media;
                                        if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                                            z77.Y5(vi7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia2, i5, z3, i6);
                                            queryFinalized.dispose();
                                            try {
                                                SQLitePreparedStatement executeFast = vi7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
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
                                                        zd4.g(e, true);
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
                    ocaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                }
                gl.d3(new z74((Object) ocaVar, hash, z2, (byte) 3));
            }
        });
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v9, types: [org.telegram.tgnet.TLRPC$ChatParticipant] */
    /* JADX WARN: Type inference failed for: r8v0, types: [yu1] */
    @Override // sc2
    public final void J1(yc2 yc2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull N0;
        TLRPC.User currentUser = yc2Var.getCurrentUser();
        ov1 ov1Var = this.a;
        if (!gl.D1(ov1Var.getParentActivity()) || (chat = ov1Var.e) == null || currentUser == null || ae2.V(chat)) {
            return;
        }
        fg7 messagesController = ov1Var.getMessagesController();
        long j = ov1Var.e.id;
        long j2 = currentUser.id;
        fl6 fl6Var = (fl6) messagesController.q1.f(j);
        if (fl6Var == null && (N0 = messagesController.N0(j)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    break;
                }
            }
        }
        chatParticipant = (TLObject) fl6Var.f(j2);
        e(yc2Var, chatParticipant);
    }

    @Override // sc2
    public final boolean K() {
        SparseArray[] sparseArrayArr = this.a.o6;
        return sparseArrayArr[1].size() + sparseArrayArr[0].size() > 0;
    }

    @Override // sc2
    public final void L0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        ov1 ov1Var = this.a;
        if (ov1Var.a8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) hmb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (ov1Var.getParentActivity() != null) {
            if (ov1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                as1 as1Var = ov1Var.a0;
                z77 messageObject = yc2Var.getMessageObject();
                z77 messageObject2 = yc2Var.getMessageObject();
                qq1 qq1Var = null;
                String str = tL_inlineButtonTypeUrl != null ? tL_inlineButtonTypeUrl.url : null;
                x01 x01Var = ov1Var.tc;
                if (x01Var != null) {
                    x01Var.a(true);
                    ov1Var.tc = null;
                }
                if (str == null || yc2Var.getMessageObject() == null) {
                    ov1Var.tc = null;
                } else {
                    qq1Var = new qq1(ov1Var, yc2Var.getMessageObject().e1(), str, yc2Var, (byte) 1);
                    ov1Var.tc = qq1Var;
                }
                as1Var.v0(keyboardButtonProto, messageObject, messageObject2, qq1Var);
            }
        }
    }

    @Override // sc2
    public final void L1(yc2 yc2Var) {
        z77 messageObject = yc2Var.getMessageObject();
        ov1 ov1Var = this.a;
        ov1Var.v5 = messageObject;
        ov1Var.C7();
    }

    @Override // sc2
    public final void M(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
        g02 g02Var;
        ov1 ov1Var = this.a;
        if (!z && (g02Var = ov1Var.c4) != null) {
            g02Var.b(yc2Var.getMessageObject(), characterStyle instanceof odc ? "@" : (!(characterStyle instanceof URLSpan) || (characterStyle instanceof mq4)) ? null : ((URLSpan) characterStyle).getURL());
        }
        ov1Var.m6(characterStyle, z, yc2Var.getMessageObject(), yc2Var);
    }

    @Override // sc2
    public final void M0(yc2 yc2Var) {
        int i;
        int i2;
        mr1 mr1Var;
        z77 primaryMessageObject = yc2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.c3 = !primaryMessageObject.c3;
            primaryMessageObject.M1 = true;
            ov1 ov1Var = this.a;
            jr1 jr1Var = ov1Var.A0;
            if (jr1Var != null && (mr1Var = ov1Var.C0) != null && mr1Var.y < 0) {
                for (int childCount = jr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = ov1Var.A0.getChildAt(childCount);
                    ov1Var.A0.getClass();
                    i = RecyclerView.S(childAt);
                    if (i >= 0) {
                        if (!(childAt instanceof yc2)) {
                            if (childAt instanceof rl1) {
                                i2 = ov1Var.h7(childAt);
                                break;
                            }
                        } else {
                            if (((yc2) childAt).getCurrentMessagesGroup() == null) {
                                i2 = ov1Var.h7(childAt);
                                break;
                            }
                        }
                    }
                }
            }
            i = -1;
            i2 = 0;
            ov1Var.Yc(primaryMessageObject, false);
            kj5 kj5Var = ov1Var.P1;
            if (kj5Var != null) {
                kj5Var.f(true);
            }
            if (i < 0 || yc2Var.getCurrentMessagesGroup() != null) {
                return;
            }
            ov1Var.C0.g1(i, i2);
        }
    }

    @Override // sc2
    public final si8 M1() {
        return this.a.Va;
    }

    @Override // sc2
    public final boolean N() {
        ov1 ov1Var = this.a;
        return rgc.B(ov1Var.f) || rgc.D(ov1Var.f);
    }

    @Override // sc2
    public final void N0(yc2 yc2Var, float f, float f2) {
        this.a.Y5(yc2Var, true, false, f, f2, false, false, false);
    }

    @Override // sc2
    public final void N1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ml2(str2, str, false), 0, spannableString.length(), 33);
        gl.g(spannableString);
        p31.b0(this.a).i(ue6.M0(2131751979, null)).j();
    }

    @Override // sc2
    public final int O() {
        return this.a.g4;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[RETURN] */
    @Override // sc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean O1(long j) {
        TLRPC.ChatFull N0;
        ov1 ov1Var = this.a;
        TLRPC.Chat chat = ov1Var.e;
        if (chat != null && !ae2.V(chat)) {
            fg7 messagesController = ov1Var.getMessagesController();
            long j2 = ov1Var.e.id;
            if (j2 == j) {
                messagesController.getClass();
                return true;
            }
            fl6 fl6Var = (fl6) messagesController.q1.f(j2);
            if (fl6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
                for (int i = 0; i < N0.participants.participants.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                    if (chatParticipant.user_id == j) {
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            return true;
                        }
                    }
                }
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) fl6Var.f(j);
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) {
            }
        }
        return false;
    }

    @Override // sc2
    public final void P(yc2 yc2Var) {
        z77 primaryMessageObject = yc2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.Yc(primaryMessageObject, false);
    }

    @Override // sc2
    public final String P0(yc2 yc2Var) {
        ov1 ov1Var;
        int i;
        if (yc2Var.getMessageObject() == null || (i = (ov1Var = this.a).pc) == 0 || i != yc2Var.getMessageObject().e1() || ov1Var.qc != 3) {
            return null;
        }
        return ov1Var.sc;
    }

    @Override // sc2
    public final void P1(yc2 yc2Var, b88 b88Var) {
        TLRPC.Message message;
        if (yc2Var == null) {
            b88Var.run();
            return;
        }
        z77 messageObject = yc2Var.getMessageObject();
        if (messageObject == null || ((messageObject.n4() && !messageObject.Y2()) || (message = messageObject.k) == null || message.rich_message == null)) {
            b88Var.run();
        } else {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
        }
    }

    @Override // sc2
    public final int Q(yc2 yc2Var) {
        nl8 nl8Var;
        ov1 ov1Var = this.a;
        if (!ov1Var.wd.f || (nl8Var = ov1Var.Cd) == null || nl8Var.n != yc2Var || nl8Var.a.getWidth() <= 0) {
            return 0;
        }
        return ov1Var.Cd.a.getHeight();
    }

    @Override // sc2
    public final void Q0(yc2 yc2Var) {
        float M;
        if (yc2Var.getMessageObject().y3()) {
            T0();
            return;
        }
        ov1 ov1Var = this.a;
        if (ov1Var.A3 || ov1Var.A0 == null || ov1Var.getParentActivity() == null || ov1Var.fragmentView == null) {
            return;
        }
        if (ov1Var.J2 == null) {
            int indexOfChild = ov1Var.m1.indexOfChild(ov1Var.U);
            if (indexOfChild == -1) {
                return;
            }
            kj5 x4 = ov1Var.x4(250.0f, 3, indexOfChild + 1, false);
            ov1Var.J2 = x4;
            x4.u(ue6.M0(2131749075, null));
        }
        z77 messageObject = yc2Var.getMessageObject();
        if (messageObject != null) {
            TLRPC.User currentUser = yc2Var.getCurrentUser();
            if (currentUser == null || currentUser.id != 0) {
                float M2 = gl.M(22.0f);
                M = (messageObject.O3() || !yc2Var.w9 || yc2Var.h9 == null) ? M2 : gl.M(20.0f) + M2;
            } else {
                M = (yc2Var.getMeasuredHeight() - Math.max(0, yc2Var.getBottom() - ((View) yc2Var.getParent()).getMeasuredHeight())) - gl.M(50.0f);
            }
            if (ov1Var.w7(yc2Var, M) > gl.M(80.0f)) {
                ov1Var.J2.x(ov1Var.v7(yc2Var, yc2Var.getForwardNameCenterX()), ov1Var.w7(yc2Var, M) - gl.M(4.0f), true);
            }
        }
    }

    @Override // sc2
    public final void Q1(yc2 yc2Var) {
        z77 messageObject = yc2Var.getMessageObject();
        if (messageObject == null || messageObject.D != 27) {
            return;
        }
        messageObject.X5();
        messageObject.M1 = true;
        yc2Var.J1();
        yc2Var.requestLayout();
        this.a.D0.M(messageObject, false, false);
    }

    @Override // sc2
    public final void R(yc2 yc2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ov1 ov1Var = this.a;
        if (ov1Var.getParentActivity() != null) {
            if (ov1Var.wa == null) {
                b69 b69Var = new b69(ov1Var.getParentActivity());
                ov1Var.wa = b69Var;
                ov1Var.m1.addView(b69Var, vxe.e(-1, -1, 48));
            }
            b69 b69Var2 = ov1Var.wa;
            HashMap hashMap = b69Var2.a;
            ArrayList arrayList = b69Var2.c;
            arrayList.clear();
            int i = b69Var2.d;
            dgc h = dgc.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.W) {
                ArrayList arrayList2 = nv6.d0(i).j1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && fg7.s1(i).X1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = fg7.s1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !bh3.B(j3)) {
                        if (bh3.D(dialog.id)) {
                            TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(dialog.id));
                            if (X1 != null && !rgc.v(X1) && !rgc.z(X1) && !rgc.C(X1.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-dialog.id));
                            if (M0 != null && !M0.forum && !ae2.r0(M0) && ((!M0.gigagroup || ae2.N(M0)) && (!ae2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                                int i5 = dialog.folder_id;
                                long j5 = dialog.id;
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
            String b = b69.b(yc2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && bh3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                a69 a69Var = new a69(b69Var2, yc2Var, arrayList5, new b49(b69Var2, b, (byte) 10));
                a69Var.setBounds(0, 0, b69Var2.getMeasuredWidth(), b69Var2.getMeasuredHeight());
                a69Var.setCallback(b69Var2);
                if (hashMap.containsKey(b)) {
                    return;
                }
                hashMap.put(b, a69Var);
            }
        }
    }

    @Override // sc2
    public final xv1 S() {
        return this.a.Jc;
    }

    @Override // sc2
    public final boolean S0(yc2 yc2Var, TL_iv.PageBlock pageBlock) {
        z77 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (yc2Var != null && pageBlock != null) {
            ov1 ov1Var = this.a;
            if (ov1Var.getParentActivity() != null && (messageObject = yc2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.y2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.y2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    xo9 xo9Var = (xo9) arrayList2.get(i);
                    if (xo9Var instanceof kp9) {
                        arrayList.add(((kp9) xo9Var).t0);
                    } else if (xo9Var instanceof wp9) {
                        arrayList.add(((wp9) xo9Var).t0);
                    } else if (xo9Var instanceof cp9) {
                        ArrayList arrayList3 = ((cp9) xo9Var).a0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((ro9) obj).b);
                        }
                    } else if (xo9Var instanceof op9) {
                        ArrayList arrayList4 = ((op9) xo9Var).a0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((ro9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.T1(null, ov1Var, null);
                    return r0.m1(null, null, null, null, null, null, null, indexOf, new fu1(ov1Var, arrayList), null, 0L, 0L, 0L, true, new eu1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override // sc2
    public final void T(z77 z77Var) {
        this.a.s.put(z77Var, Boolean.TRUE);
    }

    @Override // sc2
    public final void T0() {
        ov1 ov1Var = this.a;
        ov1Var.i6();
        UndoView undoView = ov1Var.N3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, ov1Var.l6, null);
    }

    @Override // sc2
    public final void U(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        rq1 rq1Var;
        int i;
        xh7 xh7Var;
        z77 messageObject = yc2Var.getMessageObject();
        byte b = 1;
        if (!(messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview)) {
            TLRPC.Message message = messageObject.k;
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
                ArrayList arrayList = new ArrayList();
                int i2 = -1;
                for (int i3 = 0; i3 < tL_messageMediaPaidMedia.extended_media.size(); i3++) {
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = tL_messageMediaPaidMedia.extended_media.get(i3);
                    if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMedia) {
                        TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia = (TLRPC.TL_messageExtendedMedia) messageExtendedMedia2;
                        if (tL_messageExtendedMedia == messageExtendedMedia) {
                            i2 = arrayList.size();
                        }
                        TLRPC.TL_message O5 = ov1.O5(message);
                        if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                            O5.attachPath = tL_messageExtendedMedia.attachPath;
                        } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                            O5.attachPath = message.attachPath;
                        }
                        O5.media = tL_messageExtendedMedia.media;
                        O5.noforwards = true;
                        arrayList.add(new z77(messageObject.K1, O5, false, true));
                    }
                }
                if (i2 <= -1 || arrayList.isEmpty()) {
                    return;
                }
                PhotoViewer r0 = PhotoViewer.r0();
                ov1 ov1Var = this.a;
                r0.T1(null, ov1Var, ov1Var.Da);
                PhotoViewer.r0().n1(arrayList, i2, this.a.a(), 0L, 0L, this.a.gb);
                return;
            }
            return;
        }
        ov1 ov1Var2 = this.a;
        x01 x01Var = ov1Var2.tc;
        if (x01Var != null) {
            x01Var.a(true);
            ov1Var2.tc = null;
        }
        if (yc2Var.getMessageObject() == null) {
            ov1Var2.tc = null;
            rq1Var = null;
        } else {
            rq1Var = new rq1(ov1Var2, yc2Var.getMessageObject().e1(), yc2Var, b);
            ov1Var2.tc = rq1Var;
        }
        i = ((e) this.a).currentAccount;
        j2b v = j2b.v(i, false);
        Objects.requireNonNull(rq1Var);
        no1 no1Var = new no1(rq1Var, (byte) 10);
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        atb F = j2b.F();
        if (messageObject == null || context == null) {
            xh7Var = null;
        } else {
            long B0 = z77.B0(messageObject.k);
            int e1 = messageObject.e1();
            TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
            tL_inputInvoiceMessage.peer = fg7.s1(v.a).j1(B0);
            tL_inputInvoiceMessage.msg_id = e1;
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            JSONObject u = ix0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
            xh7Var = new xh7((Object) v, ConnectionsManager.getInstance(v.a).sendRequest(tL_payments_getPaymentForm, new mu0((Object) v, (Object) messageObject, (Object) tL_inputInvoiceMessage, (Object) no1Var, (byte) 22)), (byte) 18);
        }
        if (xh7Var != null) {
            rq1Var.b = xh7Var;
            rq1Var.d();
        }
    }

    @Override // sc2
    public final void U0(yc2 yc2Var) {
        ov1 ov1Var = this.a;
        if (!ov1Var.getMessagesController().g5()) {
            hd hdVar = new hd(3, null, ov1Var.getParentActivity());
            hdVar.q(200L);
            ov1Var.getMessagesController().R0(new et(this, hdVar, yc2Var, (byte) 10));
        } else {
            if (yc2Var.getMessageObject() != null) {
                yc2Var.getMessageObject().t2 = Boolean.FALSE;
            }
            yc2Var.K3();
        }
    }

    @Override // sc2
    public final boolean U1(z77 z77Var) {
        return !this.a.s.containsKey(z77Var);
    }

    @Override // sc2
    public final void V0(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.o6(yc2Var, reactionCount, z, f, f2);
    }

    @Override // sc2
    public final void W(yc2 yc2Var, TLRPC.User user, float f, float f2) {
        a aVar;
        ov1 ov1Var = this.a;
        aVar = ((e) ov1Var).actionBar;
        boolean z = true;
        if (aVar.C() || ov1Var.b8()) {
            ov1Var.Ra(yc2Var, f, f2, true);
            return;
        }
        if (yc2Var != null && yc2Var.getMessageObject() != null && yc2Var.getMessageObject().q4()) {
            t1(yc2Var, 10);
            return;
        }
        if (!ae2.c0(ov1Var.e) && !ov1Var.j8()) {
            z = false;
        }
        o(user, z);
    }

    @Override // sc2
    public final void W1(yc2 yc2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        a aVar;
        z77 messageObject;
        if (chat == null) {
            return;
        }
        ov1 ov1Var = this.a;
        aVar = ((e) ov1Var).actionBar;
        if (aVar.C() || ov1Var.b8()) {
            ov1Var.Ra(yc2Var, f, f2, true);
            return;
        }
        if (z || !chat.signature_profiles || (messageObject = yc2Var.getMessageObject()) == null || z77.B0(messageObject.k) == 1271266957) {
            j(yc2Var, chat, i, z);
        } else {
            ov1Var.Ea(bh3.n(messageObject.k.from_id));
        }
    }

    @Override // sc2
    public final void X0(yc2 yc2Var) {
        int i;
        xf2 xf2Var;
        u77 u77Var;
        int i2;
        ov1 ov1Var = this.a;
        b69 b69Var = ov1Var.wa;
        if (b69Var != null) {
            HashMap hashMap = b69Var.a;
            a69 a69Var = (a69) hashMap.get(b69.b(yc2Var));
            h31 h31Var = null;
            z77 z77Var = a69Var != null ? a69Var.F : null;
            a69 a69Var2 = (a69) ov1Var.wa.a.get(b69.b(yc2Var));
            long j = (a69Var2 == null || (i2 = a69Var2.S) == -1) ? 0L : a69Var2.x[i2].d;
            if (z77Var != null && j != 0) {
                Activity parentActivity = ov1Var.getParentActivity();
                i = ((e) ov1Var).currentAccount;
                if (!ij.h(parentActivity, i, j, false)) {
                    ArrayList arrayList = (z77Var.c1() == 0 || (u77Var = (u77) ov1Var.P6.f(z77Var.c1())) == null) ? null : u77Var.d;
                    if (arrayList == null) {
                        arrayList = nf4.u(z77Var);
                    }
                    boolean z = j == dgc.h(dgc.t0).n;
                    long j2 = j;
                    xf2 xf2Var2 = new xf2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        xf2Var2.run();
                        xf2Var = null;
                    } else {
                        xf2Var = xf2Var2;
                    }
                    h31Var = p31.v(ov1Var.getParentActivity(), ov1Var, null, 1, j2, 1, ov1Var.getThemedColor(etb.wj), ov1Var.getThemedColor(etb.yj), 5000, false, xf2Var);
                    h31Var.k = true;
                    h31Var.k(h31Var.e instanceof s21);
                }
            }
            a69 a69Var3 = (a69) hashMap.get(b69.b(yc2Var));
            if (a69Var3 != null) {
                if (h31Var == null) {
                    a69Var3.S = -1;
                    a69Var3.d();
                    return;
                }
                l21 l21Var = h31Var.e;
                if (!(l21Var instanceof o21)) {
                    a69Var3.d();
                    return;
                }
                o21 o21Var = (o21) l21Var;
                a69Var3.X = o21Var;
                o21Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = a69Var3.X.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new z(a69Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override // sc2
    public final void X1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        ov1 ov1Var = this.a;
        ov1Var.getSendMessagesHelper().m0(true, yc2Var.getMessageObject(), keyboardInlineButton, null, null, ov1Var);
    }

    @Override // sc2
    public final void Y(int i) {
        int i2;
        SpannableStringBuilder T2;
        int i3;
        byte b = 3;
        byte b2 = 2;
        byte b3 = 1;
        ov1 ov1Var = this.a;
        try {
            if (i == 0) {
                ov1Var.t5();
                zs1 zs1Var = ov1Var.O3;
                if (zs1Var != null) {
                    zs1Var.l(0L, 84, null, new hu1(this, b3));
                    ov1Var.O3.performHapticFeedback(3, 2);
                    return;
                }
                return;
            }
            if (i == 1) {
                String x = ue6.x(ov1Var.getMessagesController().I3, true);
                if (ov1Var.getMessagesController().I3 > 0) {
                    i3 = ((e) ov1Var).currentAccount;
                    T2 = gl.T2(ue6.G(z7c.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) ov1Var).currentAccount;
                    T2 = gl.T2(ue6.G(z7c.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                p31.b0(ov1Var).G(R.raw.transcribe, 6, T2).k(true);
                ov1Var.fragmentView.performHapticFeedback(3, 2);
                return;
            }
            if (i == 2 || i == 3) {
                String x2 = ue6.x(ov1Var.getMessagesController().I3, true);
                p31 b0 = p31.b0(ov1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) gl.T2(ue6.G(ov1Var.getMessagesController().H3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ").append(i == 2 ? gl.O2(ue6.M0(2131743610, null), -1, 0, new hu1(this, b2), null) : ov1Var.getMessagesController().I3 <= 0 ? "" : gl.O2(ue6.a0(null, null, 2131743609, x2), -1, 0, new hu1(this, b), null));
                b0.getClass();
                o21 o21Var = new o21(b0.X(), b0.c);
                o21Var.g(R.raw.transcribe, 36, 36, new String[0]);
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
                o21Var.b.setText(append);
                o21Var.b.setSingleLine(false);
                o21Var.b.setMaxLines(6);
                b0.b(o21Var, 7000).k(true);
                jx0.E.a();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // sc2
    public final boolean Y1(yc2 yc2Var, final TLRPC.User user) {
        char c;
        int i;
        ic0 b;
        int i2;
        es1 es1Var;
        ds1 ds1Var;
        final byte b2 = 0;
        if (!i()) {
            return false;
        }
        ov1 ov1Var = this.a;
        final byte b3 = 1;
        ?? r2 = (ov1Var.e == null || ((es1Var = ov1Var.d1) != null && es1Var.getVisibility() == 0) || ((ds1Var = ov1Var.T) != null && ds1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat = ov1Var.e;
        ?? r4 = (chat == null || !(ov1Var.s4 == 0 || ov1Var.x4) || (ae2.T(chat) && !ov1Var.e.megagroup)) ? 0 : 1;
        oc0[] oc0VarArr = new oc0[r2 + 2 + r4];
        oc0VarArr[0] = oc0.d;
        oc0VarArr[1] = oc0.h;
        final byte b4 = 2;
        if (r2 != 0) {
            oc0VarArr[2] = oc0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            oc0VarArr[c] = oc0.r;
        }
        TLRPC.UserFull Y1 = ov1Var.getMessagesController().Y1(user.id);
        if (Y1 != null) {
            b = ic0.c(user, Y1, oc0VarArr);
            if (!wj4.j(b)) {
                i2 = ((e) ov1Var).classGuid;
                b = ic0.b(user, i2, oc0VarArr);
            }
        } else {
            i = ((e) ov1Var).classGuid;
            b = ic0.b(user, i, oc0VarArr);
        }
        if (wj4.j(b)) {
            wj4.t().J((ViewGroup) ov1Var.fragmentView, ov1Var.Da, b, new he((Object) this, (Object) yc2Var, (Object) user, (byte) 15));
            return true;
        }
        hx5 K = hx5.K(ov1Var, yc2Var);
        K.b(R.drawable.msg_openprofile, ue6.M0(2131747500, null), new Runnable(this) { // from class: mu1
            public final /* synthetic */ yu1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b2;
                TLRPC.User user2 = user;
                yu1 yu1Var = this.b;
                switch (b5) {
                    case 0:
                        yu1Var.o(user2, false);
                        break;
                    case 1:
                        yu1Var.c(user2);
                        break;
                    default:
                        yu1Var.a.Ca(user2);
                        break;
                }
            }
        }, false);
        K.b(R.drawable.msg_discussion, ue6.M0(2131745316, null), new co1(this, yc2Var, user, (byte) 7), false);
        K.l(R.drawable.msg_mention, ue6.M0(2131748352, null), new Runnable(this) { // from class: mu1
            public final /* synthetic */ yu1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b3;
                TLRPC.User user2 = user;
                yu1 yu1Var = this.b;
                switch (b5) {
                    case 0:
                        yu1Var.o(user2, false);
                        break;
                    case 1:
                        yu1Var.c(user2);
                        break;
                    default:
                        yu1Var.a.Ca(user2);
                        break;
                }
            }
        }, r2);
        K.l(R.drawable.msg_search, ue6.M0(2131753743, null), new Runnable(this) { // from class: mu1
            public final /* synthetic */ yu1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TLRPC.User user2 = user;
                yu1 yu1Var = this.b;
                switch (b5) {
                    case 0:
                        yu1Var.o(user2, false);
                        break;
                    case 1:
                        yu1Var.c(user2);
                        break;
                    default:
                        yu1Var.a.Ca(user2);
                        break;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.h0 = true;
        K.d0(0.0f, -gl.M(48.0f));
        K.c0();
        return true;
    }

    @Override // sc2
    public final boolean Z() {
        return this.a.g4 == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x010b, code lost:
    
        if (r1.noforwards == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0117, code lost:
    
        if (ae2.t0(r1) != false) goto L82;
     */
    @Override // sc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0(yc2 yc2Var) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        int i;
        TLRPC.MessageFwdHeader messageFwdHeader;
        int i2;
        TLRPC.Message message2;
        int i3;
        TLRPC.Peer peer;
        u77 u77Var;
        int i4;
        ov1 ov1Var = this.a;
        if (ov1Var.getParentActivity() == null) {
            return;
        }
        q6c q6cVar = ov1Var.g2;
        boolean z = true;
        if (q6cVar != null && ov1Var.s4 == 0 && (yc2Var.l6 || yc2Var.m6)) {
            q6cVar.k(yc2Var.getMessageObject().Y1(), true);
            return;
        }
        if (ov1Var.getMessagesController().x2()) {
            i4 = ((e) ov1Var).currentAccount;
            i5.b(i4);
            return;
        }
        as1 as1Var = ov1Var.a0;
        if (as1Var != null) {
            as1Var.V();
        }
        z77 messageObject = yc2Var.getMessageObject();
        int i5 = ov1Var.g4;
        if (i5 == 2) {
            ov1Var.p9.m(messageObject.e1());
            ov1Var.finishFragment();
            return;
        }
        if (i5 == 3 || ((i5 == 7 && ov1Var.d4 == 2) || !((!rgc.B(ov1Var.f) && !rgc.D(ov1Var.f)) || (messageFwdHeader = messageObject.k.fwd_from) == null || messageFwdHeader.saved_from_peer == null))) {
            if (rgc.B(ov1Var.f) && (messageReplyHeader = (message = messageObject.k).reply_to) != null && (i = messageReplyHeader.reply_to_top_id) != 0) {
                ov1Var.pa(messageReplyHeader.reply_to_peer_id.channel_id, null, i, 0L, -1, message.fwd_from.saved_from_msg_id, messageObject);
                return;
            } else if (ov1Var.g4 == 7 && ov1Var.d4 == 2) {
                ov1Var.ua(messageObject);
                return;
            } else {
                ov1Var.va(messageObject);
                return;
            }
        }
        ArrayList arrayList = (messageObject.c1() == 0 || (u77Var = (u77) ov1Var.P6.f(messageObject.c1())) == null) ? null : u77Var.d;
        if (arrayList == null) {
            arrayList = nf4.u(messageObject);
        }
        if (ov1Var.getMessagesController().k5()) {
            int i6 = messageObject.K1;
            if (!messageObject.q4() && (((message2 = messageObject.k) == null || !message2.noforwards) && (i3 = messageObject.D) != 17 && i3 != 12)) {
                long B0 = z77.B0(message2);
                TLRPC.Chat M0 = fg7.s1(i6).M0(Long.valueOf(-B0));
                if (M0 == null || !M0.noforwards) {
                    if (B0 >= 0 || !ae2.V(M0)) {
                        TLRPC.MessageFwdHeader messageFwdHeader2 = messageObject.k.fwd_from;
                        if (messageFwdHeader2 != null && (peer = messageFwdHeader2.from_id) != null && (messageFwdHeader2.flags & 4) != 0) {
                            long n = bh3.n(peer);
                            TLRPC.Chat M02 = fg7.s1(i6).M0(Long.valueOf(-n));
                            if (n < 0) {
                                if (M02 != null) {
                                }
                                if (ae2.V(M02)) {
                                }
                            }
                        }
                    }
                    boolean z2 = z;
                    ov1Var.showDialog(new su1(this, ov1Var.getParentActivity(), ov1Var, arrayList, ae2.T(ov1Var.e), z2, ov1Var.Da, z2, messageObject));
                    Activity parentActivity = ov1Var.getParentActivity();
                    i2 = ((e) ov1Var).classGuid;
                    gl.h3(parentActivity, i2);
                    ov1Var.fragmentView.requestLayout();
                }
            }
        }
        z = false;
        boolean z22 = z;
        ov1Var.showDialog(new su1(this, ov1Var.getParentActivity(), ov1Var, arrayList, ae2.T(ov1Var.e), z22, ov1Var.Da, z22, messageObject));
        Activity parentActivity2 = ov1Var.getParentActivity();
        i2 = ((e) ov1Var).classGuid;
        gl.h3(parentActivity2, i2);
        ov1Var.fragmentView.requestLayout();
    }

    @Override // sc2
    public final boolean Z1(yc2 yc2Var) {
        z77 messageObject = yc2Var == null ? null : yc2Var.getMessageObject();
        if (messageObject == null || messageObject.k == null) {
            return false;
        }
        ov1 ov1Var = this.a;
        return (ov1Var.g4 == 1 || ov1Var.Z7() || messageObject.k.noforwards || messageObject.D == 29) ? false : true;
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        ov1 ov1Var = this.a;
        as1 as1Var = ov1Var.a0;
        if (as1Var != null) {
            CharSequence fieldText = as1Var.getFieldText();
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
            String K = ae2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                ov1Var.a0.setFieldText(spannableStringBuilder);
                gl.e3(new hu1(this, (byte) 6), 200L);
            }
        }
    }

    @Override // sc2
    public final CharacterStyle a0(yc2 yc2Var) {
        ov1 ov1Var;
        int i;
        if (yc2Var.getMessageObject() == null || (i = (ov1Var = this.a).pc) == 0 || i != yc2Var.getMessageObject().e1() || ov1Var.qc != 1) {
            return null;
        }
        return ov1Var.rc;
    }

    @Override // sc2
    public final boolean b() {
        a aVar;
        a aVar2;
        boolean z;
        ov1 ov1Var = this.a;
        aVar = ((e) ov1Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) ov1Var).actionBar;
        if (aVar2.C() || ov1Var.b8()) {
            return false;
        }
        z = ((e) ov1Var).inPreviewMode;
        return !z;
    }

    @Override // sc2
    public final void b1(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
        z77 messageObject = yc2Var.getMessageObject();
        if (messageObject != null) {
            int a = en8.a(messageObject);
            boolean a2 = bzd.a(a, 7);
            ov1 ov1Var = this.a;
            if (a2) {
                p31.b0(ov1Var).Q(R.raw.e_hand_2, 36, en8.b(a, messageObject)).j();
                return;
            }
            if (i < 0 && !arrayList.isEmpty()) {
                ov1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                yc2Var.a0(true);
                return;
            }
            if (ov1Var.getParentActivity() != null) {
                if (ov1Var.C2 == null) {
                    int indexOfChild = ov1Var.m1.indexOfChild(ov1Var.U);
                    if (indexOfChild == -1) {
                        return;
                    }
                    kj5 x4 = ov1Var.x4(250.0f, 3, indexOfChild + 1, false);
                    ov1Var.C2 = x4;
                    x4.v0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<xc2> pollButtons = yc2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        xc2 xc2Var = pollButtons.get(i4);
                        float y = ((yc2Var.getY() + xc2Var.b) - gl.M(4.0f)) - ov1Var.R9;
                        ov1Var.F2 = gl.M(13.3f) + xc2Var.a;
                        int A = m00.A(6.0f, xc2Var.b, i3);
                        ov1Var.G2 = A;
                        if (y > 0.0f) {
                            i2 = ov1Var.F2;
                            i3 = A;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        ov1Var.A0.A0(0, (int) f, null);
                        ov1Var.E2 = yc2Var;
                        return;
                    }
                }
                ov1Var.pc(yc2Var, i, i2, i3);
            }
        }
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        ov1 ov1Var = this.a;
        as1 as1Var = ov1Var.a0;
        if (as1Var != null) {
            CharSequence fieldText = as1Var.getFieldText();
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
            String p = rgc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(nf4.p(rgc.k(user, false), " "));
                spannableString.setSpan(new odc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            ov1Var.a0.setFieldText(spannableStringBuilder);
            gl.e3(new hu1(this, (byte) 7), 200L);
        }
    }

    @Override // sc2
    public final void d() {
        this.a.m1.getClass();
    }

    @Override // sc2
    public final boolean d0() {
        boolean z;
        ov1 ov1Var = this.a;
        if (ov1Var.b8()) {
            return false;
        }
        z = ((e) ov1Var).inPreviewMode;
        return !z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sc2
    public final void d2(yc2 yc2Var, float f, float f2) {
        z77 messageObject = yc2Var.getMessageObject();
        int i = messageObject.D;
        ov1 ov1Var = this.a;
        if (i != 16) {
            ov1Var.Y5(yc2Var, true, false, f, f2, messageObject.I3(), false, false);
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        int i2 = 0;
        if (!(messageAction instanceof TLRPC.TL_messageActionConferenceCall)) {
            TLRPC.User user = ov1Var.f;
            if (user != null) {
                boolean I4 = messageObject.I4();
                TLRPC.UserFull userFull = ov1Var.t8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                gqc.m(user, I4, i2, ov1Var.getParentActivity(), ov1Var.getMessagesController().Y1(ov1Var.f.id), ov1Var.getAccountInstance());
                return;
            }
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(Long.valueOf(ov1Var.a()));
        ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
        int size = arrayList.size();
        while (i2 < size) {
            TLRPC.Peer peer = arrayList.get(i2);
            i2++;
            hashSet.add(Long.valueOf(bh3.n(peer)));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = messageObject.e1();
        hd hdVar = new hd(3, null, ov1Var.getParentActivity());
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallInviteMessage;
        getgroupcall.limit = ov1Var.getMessagesController().l4.F3.f();
        hdVar.setOnCancelListener(new st0(this, ov1Var.getConnectionsManager().sendRequest(getgroupcall, new tn0((Object) this, (Object) hdVar, (Object) hashSet, (Object) tL_inputGroupCallInviteMessage, (Object) messageObject, (byte) 5)), (byte) 2));
        hdVar.q(600L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(yc2 yc2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        atb atbVar;
        TLRPC.User currentUser = yc2Var.getCurrentUser();
        ov1 ov1Var = this.a;
        ov1Var.getUserConfig().f();
        if (!gl.D1(ov1Var.getParentActivity()) || (chat = ov1Var.e) == null || currentUser == null || ae2.V(chat)) {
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
                z = channelParticipant.promoted_by == ov1Var.getUserConfig().e();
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
                    z2 = channelParticipant2.promoted_by == ov1Var.getUserConfig().e();
                } else {
                    z2 = false;
                    z4 = false;
                }
                str2 = channelParticipant2.rank;
                z3 = z2;
                boolean z5 = z4;
                boolean z6 = b;
                Activity parentActivity = ov1Var.getParentActivity();
                i = ((e) ov1Var).currentAccount;
                long j = -ov1Var.e.id;
                atbVar = ((e) ov1Var).resourceProvider;
                wob.b(parentActivity, i, j, currentUser, str2, z5, z6, z3, atbVar);
            }
            if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                if (ae2.T(ov1Var.e)) {
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    ov1Var.getMessagesController();
                    tL_channels_getParticipant.channel = fg7.i1(ov1Var.e);
                    tL_channels_getParticipant.participant = ov1Var.getMessagesController().j1(currentUser.id);
                    ov1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new hc(b), new tf2((Object) this, (Object) yc2Var, (byte) 7));
                    return;
                }
                return;
            }
            if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                z = false;
                b = 1;
            } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                z = ((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == ov1Var.getUserConfig().e();
            } else {
                z = false;
                z4 = false;
            }
            str = ((TLRPC.ChatParticipant) tLObject).rank;
        }
        z3 = z;
        str2 = str;
        boolean z52 = z4;
        boolean z62 = b;
        Activity parentActivity2 = ov1Var.getParentActivity();
        i = ((e) ov1Var).currentAccount;
        long j2 = -ov1Var.e.id;
        atbVar = ((e) ov1Var).resourceProvider;
        wob.b(parentActivity2, i, j2, currentUser, str2, z52, z62, z3, atbVar);
    }

    @Override // sc2
    public final void e0(z77 z77Var) {
        if (z77.K4(z77Var.k)) {
            this.a.Eb(z77Var, true);
        }
    }

    public final void f(yc2 yc2Var, boolean z, boolean z2, boolean z3) {
        z77 primaryMessageObject;
        int i;
        int i2;
        mr1 mr1Var;
        if (yc2Var == null || (primaryMessageObject = yc2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        ov1 ov1Var = this.a;
        jr1 jr1Var = ov1Var.A0;
        if (jr1Var != null && (mr1Var = ov1Var.C0) != null && mr1Var.y < 0) {
            for (int childCount = jr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = ov1Var.A0.getChildAt(childCount);
                ov1Var.A0.getClass();
                i = RecyclerView.S(childAt);
                if (i >= 0) {
                    if (!(childAt instanceof yc2)) {
                        if (childAt instanceof rl1) {
                            i2 = ov1Var.h7(childAt);
                            break;
                        }
                    } else {
                        if (((yc2) childAt).getCurrentMessagesGroup() == null) {
                            i2 = ov1Var.h7(childAt);
                            break;
                        }
                    }
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && yc2Var.getCurrentMessagesGroup() == null) {
            mr1 mr1Var2 = ov1Var.C0;
            if (z3) {
                ov1Var.A0.getClass();
                mr1Var2.h1(RecyclerView.S(yc2Var), yc2Var.getTop() - ((int) ov1Var.R9), false);
            } else {
                mr1Var2.g1(i, i2);
            }
        }
        ov1Var.c1 = z2;
        ov1Var.Yc(primaryMessageObject, false);
        ov1Var.c1 = false;
    }

    @Override // sc2
    public final boolean g() {
        return false;
    }

    @Override // sc2
    public final void g2() {
        this.a.P7();
    }

    @Override // sc2
    public final void h() {
        org.telegram.messenger.a.t();
        boolean z = r11.a;
        org.telegram.messenger.a.q();
        y01.u(this.a.getParentActivity(), r11.g);
    }

    @Override // sc2
    public final void h0(String str) {
        ov1 ov1Var = this.a;
        es1 es1Var = ov1Var.d1;
        if (es1Var == null || es1Var.getVisibility() != 0) {
            ds1 ds1Var = ov1Var.T;
            if ((ds1Var == null || ds1Var.getVisibility() != 0) && ov1Var.a0 != null && str != null && str.length() > 0) {
                ov1Var.a0.setFieldText("@" + str + " ");
                ov1Var.a0.o1();
            }
        }
    }

    public final boolean i() {
        ov1 ov1Var = this.a;
        if (rgc.D(ov1Var.f)) {
            return true;
        }
        TLRPC.Chat chat = ov1Var.e;
        if (chat != null) {
            return !ae2.T(chat) || ov1Var.e.megagroup;
        }
        return false;
    }

    @Override // sc2
    public final void i0(yc2 yc2Var, int i) {
        boolean z = yc2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        ov1 ov1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) yc2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (ov1Var.l6 != j) {
                ov1Var.presentFragment(ov1.ga(j));
            } else {
                ov1Var.p1.e(false, false);
            }
        }
        if (yc2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            ov1Var.presentFragment(ProfileActivity.Q2(((TLRPC.TL_messageMediaGiveawayResults) yc2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override // sc2
    public final void i1(yc2 yc2Var, float f, float f2) {
        a69 a69Var;
        b69 b69Var = this.a.wa;
        if (b69Var == null || (a69Var = (a69) b69Var.a.get(b69.b(yc2Var))) == null) {
            return;
        }
        x59[] x59VarArr = a69Var.x;
        RectF rectF = a69Var.r;
        if (a69Var.N) {
            float f3 = (f - rectF.left) + a69Var.V;
            float f4 = (f2 - rectF.top) + a69Var.W;
            int b = (((float) (-gl.M(37.0f))) >= f4 || f4 >= rectF.height()) ? -1 : bze.b((int) Math.floor((f3 - (gl.M(9.0f) - (gl.M(11.0f) / 2.0f))) / gl.M(53.0f)), 0, x59VarArr.length - 1);
            if (a69Var.S != b) {
                a69Var.a.performHapticFeedback(3, 1);
                a69Var.S = b;
                int i = 0;
                while (i < x59VarArr.length) {
                    x59 x59Var = x59VarArr[i];
                    boolean z = b == i;
                    if (x59Var.p != z) {
                        ValueAnimator valueAnimator = x59Var.n;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        x59Var.p = z;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(x59Var.o, z ? 1.0f : 0.0f);
                        x59Var.n = ofFloat;
                        ofFloat.setDuration(180L);
                        x59Var.n.addUpdateListener(x59Var);
                        x59Var.n.setInterpolator(z59.a);
                        x59Var.n.start();
                    }
                    x59 x59Var2 = x59VarArr[i];
                    boolean z2 = b == i || b == -1;
                    if (x59Var2.m != z2) {
                        ValueAnimator valueAnimator2 = x59Var2.k;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        x59Var2.m = z2;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(x59Var2.l, z2 ? 1.0f : 0.0f);
                        x59Var2.k = ofFloat2;
                        ofFloat2.setDuration(180L);
                        x59Var2.k.addUpdateListener(x59Var2);
                        x59Var2.k.setInterpolator(z59.a);
                        x59Var2.k.start();
                    }
                    i++;
                }
            }
        }
    }

    @Override // sc2
    public final void i2(yc2 yc2Var) {
        ov1 ov1Var = this.a;
        ov1Var.Wa.k(yc2Var, ov1Var, true);
        ov1Var.A0.M0(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(yc2 yc2Var, TLRPC.Chat chat, int i, boolean z) {
        int i2;
        rq1 rq1Var;
        rq1 rq1Var2;
        ec4 ec4Var;
        ov1 ov1Var = this.a;
        TLRPC.Chat chat2 = ov1Var.e;
        if (chat2 != null) {
            long j = chat.id;
            long j2 = chat2.id;
            if (j == j2) {
                er1 er1Var = ov1Var.p1;
                if (er1Var != null && i == 0) {
                    er1Var.e(false, false);
                    return;
                } else {
                    if (yc2Var.getMessageObject() != null) {
                        ov1Var.K(i, yc2Var.getMessageObject().e1(), 0, 0, true, false);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            if (j == j2 && !ov1Var.j8()) {
                return;
            }
        } else {
            i2 = i;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (i2 != 0) {
            bundle.putInt("message_id", i2);
        }
        g02 g02Var = ov1Var.c4;
        if (g02Var != null) {
            z77 messageObject = yc2Var.getMessageObject();
            TLRPC.MessageFwdHeader messageFwdHeader = (messageObject == null || messageObject.e1() <= 0) ? null : messageObject.k.fwd_from;
            if (messageFwdHeader != null) {
                TLRPC.Peer peer = messageFwdHeader.from_id;
                if ((peer instanceof TLRPC.TL_peerChannel) && peer.channel_id == chat.id) {
                    int currentAccount = g02Var.r.getCurrentAccount();
                    String str = g02Var.y;
                    long B0 = z77.B0(messageObject.k);
                    int e1 = messageObject.e1();
                    long j3 = chat.id;
                    int i3 = messageFwdHeader.channel_post;
                    int g = bc4.g(currentAccount);
                    long nextLong = Utilities.b.nextLong();
                    if (str.equals("saved")) {
                        ec4Var = null;
                    } else {
                        ec4Var = new ec4(-j3, 0L, i3, "open_channel", null, str, null, g, nextLong);
                        ec4Var.k = B0;
                        ec4Var.l = e1;
                    }
                    if (ec4Var != null) {
                        ni2 ni2Var = bc4.g;
                        yd ydVar = new yd(currentAccount, (Object) ec4Var, (byte) 24);
                        ni2Var.b = bundle;
                        ni2Var.c = ydVar;
                    }
                }
            }
        }
        if (z) {
            x01 x01Var = ov1Var.tc;
            if (x01Var != null) {
                x01Var.a(true);
                ov1Var.tc = null;
            }
            if (yc2Var != null && yc2Var.getMessageObject() != null) {
                rq1Var2 = new rq1(ov1Var, yc2Var.getMessageObject().e1(), yc2Var, (byte) 0);
                ov1Var.tc = rq1Var2;
                if (ov1Var.getMessagesController().C(bundle, ov1Var, yc2Var.getMessageObject(), rq1Var2)) {
                    return;
                }
                ov1 ov1Var2 = new ov1(bundle);
                if (rq1Var2 == null || i2 == 0) {
                    ov1Var.presentFragment(ov1Var2);
                    return;
                }
                rq1 rq1Var3 = rq1Var2;
                gl.e3(new va7((Object) this, (Object) rq1Var3, (Object) chat, i2, (Object) ov1Var2, (byte) 9), 5000L);
                rq1Var3.d();
                return;
            }
            rq1Var = null;
            ov1Var.tc = null;
        } else {
            rq1Var = null;
        }
        rq1Var2 = rq1Var;
        if (ov1Var.getMessagesController().C(bundle, ov1Var, yc2Var.getMessageObject(), rq1Var2)) {
        }
    }

    public final void k(yc2 yc2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, yc2Var.getMessageObject(), null)) {
                eVar.presentFragment(new ov1(bundle));
            }
        }
    }

    @Override // sc2
    public final void k0(yc2 yc2Var) {
        z77 messageObject = yc2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader == null || TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            return;
        }
        String N0 = ue6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
        if (TextUtils.isEmpty(N0)) {
            N0 = ue6.M0(2131746308, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
        z77.d(spannableStringBuilder, false);
        u77 currentMessagesGroup = yc2Var.getCurrentMessagesGroup();
        ov1 ov1Var = this.a;
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.e;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if ((((r77) arrayList.get(i)).l & 1) != 0) {
                    z77 z77Var = (z77) currentMessagesGroup.d.get(i);
                    if (z77Var != messageObject) {
                        int childCount = ov1Var.A0.getChildCount();
                        for (int i2 = 0; i2 < childCount; i2++) {
                            View childAt = ov1Var.A0.getChildAt(i2);
                            if (childAt instanceof yc2) {
                                yc2 yc2Var2 = (yc2) childAt;
                                if (z77Var.T(yc2Var2.getMessageObject())) {
                                    yc2Var = yc2Var2;
                                }
                            }
                        }
                        messageObject = z77Var;
                    }
                } else {
                    i++;
                }
            }
        }
        ov1Var.kc(messageObject, spannableStringBuilder, 1);
        yc2Var.J3(1, false, true);
    }

    @Override // sc2
    public final void k1(yc2 yc2Var) {
        nl8 nl8Var = this.a.Cd;
        if (nl8Var == null || nl8Var.n != yc2Var) {
            return;
        }
        nl8Var.x.getClass();
    }

    @Override // sc2
    public final void l(yc2 yc2Var) {
        ov1 ov1Var = this.a;
        ov1Var.getNotificationCenter().k(or7.o3, Long.valueOf(ov1Var.l6), yc2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    @Override // sc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l0(yc2 yc2Var, boolean z) {
        z77 messageObject;
        u77 currentMessagesGroup = yc2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (z77) arrayList.get(0);
                if (messageObject != null) {
                    ov1 ov1Var = this.a;
                    boolean z2 = !ov1Var.id && messageObject.e1() == ov1Var.hd;
                    if (!z) {
                        return z2;
                    }
                    if (z2 && System.currentTimeMillis() - ov1Var.jd > 1000) {
                        return true;
                    }
                }
                return false;
            }
        }
        messageObject = yc2Var.getMessageObject();
        if (messageObject != null) {
        }
        return false;
    }

    @Override // sc2
    public final boolean l1() {
        ov1 ov1Var = this.a;
        return ov1Var.m1.getMeasuredWidth() > ov1Var.m1.getMeasuredHeight();
    }

    @Override // sc2
    public final void l2(yc2 yc2Var, boolean z, boolean z2) {
        f(yc2Var, z, true, z2);
    }

    @Override // sc2
    public final void m(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        int i2;
        TLRPC.Document document;
        int i3;
        TLRPC.PollResults pollResults;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.Document document2;
        int i4;
        TLRPC.Document document3;
        int i5;
        int i6;
        int i7;
        long j;
        long j2;
        long j3;
        int i8;
        atb atbVar;
        atb atbVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        z77 messageObject = yc2Var.getMessageObject();
        TLRPC.MessageMedia m1 = z77.m1(messageObject);
        if (messageMedia == null || messageObject == null || !(m1 instanceof TLRPC.TL_messageMediaPoll)) {
            return;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) m1;
        TLRPC.WebPage webPage = messageMedia.webpage;
        if (webPage != null) {
            x1(yc2Var, webPage, webPage.url, messageMedia.safe);
            return;
        }
        TLRPC.GeoPoint geoPoint = messageMedia.geo;
        ov1 ov1Var = this.a;
        if (geoPoint != null) {
            if (gl.I1(ov1Var)) {
                vu1 vu1Var = new vu1(3);
                atbVar2 = ((e) ov1Var).resourceProvider;
                vu1Var.setResourceProvider(atbVar2);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = ov1Var.getMessagesController().y1(ov1Var.a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                tL_messageMediaGeo.geo = messageMedia.geo;
                String str = messageMedia.address;
                if (str == null) {
                    str = (pollAnswer == null || (tL_textWithEntities = pollAnswer.text) == null) ? "" : tL_textWithEntities.text;
                }
                tL_messageMediaGeo.address = str;
                tL_message.media = tL_messageMediaGeo;
                vu1Var.V0 = false;
                vu1Var.G0(new z77(dgc.t0, tL_message, false, false));
                ov1Var.presentFragment(vu1Var);
                return;
            }
            return;
        }
        if (z77.N2(messageMedia.document)) {
            vx2.e().m(ov1Var.getParentActivity());
            vx2.e().l(new wu1(this, tL_messageMediaPoll, pollAnswer, yc2Var));
            vx2 e = vx2.e();
            TLRPC.Document document4 = messageMedia.document;
            int i9 = z77.H2(document4) ? 2 : 0;
            z77 messageObject2 = yc2Var.getMessageObject();
            atbVar = ((e) ov1Var).resourceProvider;
            e.j(document4, null, "", null, null, i9, false, messageObject2, atbVar, or7.d3);
            return;
        }
        if (z77.J3(messageMedia.document)) {
            z77 z77Var = MediaController.z().v0;
            if (MediaController.z().H(messageObject) && z77Var != null) {
                if (z77Var.m0 == (i == -3)) {
                    if (MediaController.z().G()) {
                        MediaController.z().V(z77Var);
                        return;
                    } else {
                        MediaController.z().U(z77Var, true);
                        return;
                    }
                }
            }
            TLRPC.Message message = messageObject.k;
            TLRPC.TL_message O5 = ov1.O5(message);
            O5.media = messageMedia;
            O5.attachPath = yl8.c(i, message);
            ArrayList arrayList = new ArrayList();
            i8 = ((e) ov1Var).currentAccount;
            z77 z77Var2 = new z77(i8, O5, false, true);
            z77Var2.m0 = i == -3;
            arrayList.add(z77Var2);
            if (MediaController.z().H(messageObject)) {
                MediaController.z().m(false, true, false, false);
            }
            MediaController.z().q0(arrayList, z77Var2, 0L, true, null, 0L);
            return;
        }
        TLRPC.Document document5 = messageMedia.document;
        if (document5 != null && !z77.J4(document5)) {
            i6 = ((e) ov1Var).currentAccount;
            TLRPC.Document document6 = messageMedia.document;
            ve4 ve4Var = new ve4(i6, messageObject, document6, yl8.c(i, messageObject.k));
            if (ve4Var.g) {
                ud4.H(i6).g(document6);
                ve4Var.a();
                yc2Var.Z();
                return;
            }
            if (!ve4Var.f) {
                ud4.H(i6).Z(document6, messageObject, 2, 0);
                ve4Var.a();
                yc2Var.Z();
                return;
            }
            TLRPC.Message message2 = messageObject.k;
            TLRPC.TL_message O52 = ov1.O5(message2);
            O52.media = messageMedia;
            O52.attachPath = yl8.c(i, message2);
            i7 = ((e) ov1Var).currentAccount;
            xu1 xu1Var = new xu1(i7, O52, false, true);
            if (!z77.y(messageMedia.document)) {
                try {
                    gl.s2(xu1Var, ov1Var.getParentActivity(), ov1Var.Da, false);
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    ov1Var.F4(xu1Var);
                    return;
                }
            }
            PhotoViewer.r0().T1(null, ov1Var, ov1Var.Da);
            PhotoViewer r0 = PhotoViewer.r0();
            if (xu1Var.D != 0) {
                j = ov1Var.l6;
                j2 = ov1Var.d7;
                j3 = ov1Var.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            r0.l1(xu1Var, ov1Var, j, j2, j3, ov1Var.fb);
            return;
        }
        TLRPC.Message message3 = messageObject.k;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
        if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || z77.J4(document3))) {
            i2 = messageMedia3 == messageMedia ? arrayList3.size() : -1;
            TLRPC.TL_message O53 = ov1.O5(message3);
            O53.media = messageMedia3;
            O53.attachPath = yl8.c(-2, message3);
            i5 = ((e) ov1Var).currentAccount;
            arrayList3.add(new ou1(i5, O53, false, true));
            arrayList2.add(-2);
        } else {
            i2 = -1;
        }
        if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || z77.J4(document2))) {
            if (messageMedia2 == messageMedia) {
                i2 = arrayList3.size();
            }
            TLRPC.TL_message O54 = ov1.O5(message3);
            O54.media = messageMedia2;
            O54.attachPath = yl8.c(-3, message3);
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            O54.message = pollResults2.solution;
            O54.entities = pollResults2.solution_entities;
            i4 = ((e) ov1Var).currentAccount;
            arrayList3.add(new pu1(i4, O54, false, true));
            arrayList2.add(-3);
        }
        gyb.b(tL_messageMediaPoll.poll, ov1Var.getUserConfig().e());
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
        if (arrayList4 == null) {
            arrayList4 = poll.answers;
        }
        int i10 = i2;
        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
            TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
            TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
            if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || z77.J4(document))) {
                if (pollAnswer2.unshuffled_index == i) {
                    i10 = arrayList3.size();
                }
                TLRPC.TL_message O55 = ov1.O5(message3);
                O55.media = messageMedia4;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                O55.message = tL_textWithEntities2.text;
                O55.entities = tL_textWithEntities2.entities;
                O55.attachPath = yl8.c(pollAnswer2.unshuffled_index, message3);
                i3 = ((e) ov1Var).currentAccount;
                arrayList3.add(new qu1(i3, O55, false, true));
                arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
            }
        }
        if (i10 <= -1 || arrayList3.isEmpty()) {
            return;
        }
        messageObject.s0 = arrayList2;
        PhotoViewer.r0().T1(null, ov1Var, ov1Var.Da);
        PhotoViewer.r0().n1(arrayList3, i10, ov1Var.a(), 0L, 0L, ov1Var.gb);
    }

    @Override // sc2
    public final void m0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        ov1 ov1Var = this.a;
        if (ov1Var.a8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) hmb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) hmb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
        if (ov1Var.getParentActivity() != null) {
            if (ov1Var.d1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || hmb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                if (tL_inlineButtonTypeCopy == null) {
                    if (tL_inlineButtonTypeUrl != null) {
                        ov1Var.oa(null, tL_inlineButtonTypeUrl.url, true, yc2Var, yc2Var.getMessageObject());
                        try {
                            yc2Var.performHapticFeedback(0, 1);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                String str = tL_inlineButtonTypeCopy.copy_text;
                yx0 yx0Var = new yx0(1, (atb) ov1Var.Da, (Context) ov1Var.getParentActivity(), false);
                yx0Var.G();
                yx0Var.O = str;
                yx0Var.P = false;
                yx0Var.Q = true;
                CharSequence[] charSequenceArr = {ue6.M0(2131751724, null)};
                nh nhVar = new nh((Object) ov1Var, (Object) str, (byte) 3);
                yx0Var.L = charSequenceArr;
                yx0Var.K = nhVar;
                ov1Var.showDialog(yx0Var);
            }
        }
    }

    @Override // sc2
    public final boolean m1(z77 z77Var) {
        xt1 xt1Var;
        ov1 ov1Var = this.a;
        if (ov1Var.Ab != 0 && z77Var.e1() == ov1Var.Ab && z77.B0(z77Var.k) == ov1Var.l6 && ov1Var.g4 == 0) {
            return true;
        }
        return (z77.B0(z77Var.k) == 1271266957 || ((xt1Var = ov1Var.D0) != null && xt1Var.O)) && ov1Var.g4 != 7;
    }

    @Override // sc2
    public final boolean m2(int i) {
        boolean z;
        wn5 wn5Var;
        wn5 wn5Var2;
        if (i != 16 && i != R.id.acc_action_small_button && i != R.id.acc_action_msg_options) {
            return false;
        }
        ov1 ov1Var = this.a;
        z = ((e) ov1Var).inPreviewMode;
        if (!z || !ov1Var.ia) {
            return !b();
        }
        wn5Var = ((e) ov1Var).parentLayout;
        if (wn5Var != null) {
            wn5Var2 = ((e) ov1Var).parentLayout;
            ((ActionBarLayout) wn5Var2).p();
        }
        return true;
    }

    public final void n(TLRPC.Chat chat) {
        if (chat != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override // sc2
    public final boolean n1(yc2 yc2Var, int i) {
        ov1 ov1Var = this.a;
        return ov1Var.pc != 0 && yc2Var.getMessageObject() != null && ov1Var.pc == yc2Var.getMessageObject().e1() && ov1Var.qc == i;
    }

    @Override // sc2
    public final boolean n2(yc2 yc2Var, z77 z77Var) {
        long j;
        ViewGroup viewGroup;
        int i;
        e3a e3aVar;
        kj5 kj5Var;
        g02 g02Var;
        boolean z;
        long j2;
        g02 g02Var2;
        if (z77Var.R4() || z77Var.f4()) {
            f3a f3aVar = this.a.ya;
            if (f3aVar == null || f3aVar.c0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!z77Var.O3()) {
                            p31.b0(this.a).w(R.drawable.tooltip_sound, ue6.M0(2131743152, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.ya = new f3a(this.a.getParentActivity());
                f3a f3aVar2 = this.a.ya;
                tm1 Eb = !z77Var.O3() ? this.a.Eb(z77Var, true) : null;
                xf2 Db = !z77Var.O3() ? this.a.Db(z77Var) : null;
                Activity activity = f3aVar2.a;
                d3a d3aVar = f3aVar2.c;
                f3aVar2.Y = Eb;
                f3aVar2.Z = Db;
                e3a e3aVar2 = f3aVar2.O;
                if (e3aVar2 != null) {
                    d3aVar.removeView(e3aVar2);
                    f3aVar2.O = null;
                }
                f3aVar2.P = yc2Var;
                z77 messageObject = yc2Var.getMessageObject();
                f3aVar2.N = messageObject;
                f3aVar2.T = messageObject != null && messageObject.g4();
                yc2 yc2Var2 = f3aVar2.P;
                f3aVar2.M = yc2Var2 != null ? yc2Var2.getResourcesProvider() : null;
                if (f3aVar2.P != null) {
                    f3aVar2.U = 0.0f;
                    f3aVar2.V = yc2Var.n;
                    if (yc2Var.getParent() instanceof View) {
                        View view = (View) yc2Var.getParent();
                        f3aVar2.U = view.getY() + f3aVar2.U;
                        f3aVar2.V = view.getY() + f3aVar2.V;
                    }
                    int width = f3aVar2.P.getWidth();
                    int height = f3aVar2.P.getHeight();
                    if (f3aVar2.T) {
                        height = Math.min(gl.M(360.0f), Math.min(width, gl.q.y));
                    }
                    f3aVar2.L = height - f3aVar2.P.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / gl.p);
                    j = 0;
                    int i2 = height;
                    viewGroup = d3aVar;
                    e3a e3aVar3 = new e3a(f3aVar2, f3aVar2.getContext(), dgc.t0, f3aVar2.P.getResourcesProvider(), width, i2);
                    f3aVar2.O = e3aVar3;
                    f3aVar2.P.t0(e3aVar3);
                    f3aVar2.O.s0(f3aVar2.P);
                    f3aVar2.O.setDelegate(new mof((byte) 25));
                    e3a e3aVar4 = f3aVar2.O;
                    z77 z77Var2 = f3aVar2.N;
                    u77 currentMessagesGroup = f3aVar2.P.getCurrentMessagesGroup();
                    yc2 yc2Var3 = f3aVar2.P;
                    e3aVar4.z3(z77Var2, currentMessagesGroup, yc2Var3.G, yc2Var3.F, false, false);
                    if (!f3aVar2.T) {
                        y40 y40Var = new y40();
                        f3aVar2.W = y40Var;
                        e3a e3aVar5 = f3aVar2.O;
                        y40Var.i = e3aVar5;
                        e3aVar5.Jc = y40Var;
                        if (e3aVar5.getSeekBarWaveform() != null) {
                            s3a seekBarWaveform = f3aVar2.O.getSeekBarWaveform();
                            seekBarWaveform.L = f3aVar2.s;
                            yc2 yc2Var4 = seekBarWaveform.n;
                            if (yc2Var4 != null) {
                                yc2Var4.invalidate();
                            }
                        }
                    }
                    f3aVar2.I = false;
                    viewGroup.addView(f3aVar2.O, new FrameLayout.LayoutParams(f3aVar2.P.getWidth(), i2, 17));
                    i = ceil;
                } else {
                    j = 0;
                    viewGroup = d3aVar;
                    i = 360;
                }
                TextureView textureView = f3aVar2.Q;
                if (textureView != null) {
                    viewGroup.removeView(textureView);
                    f3aVar2.Q = null;
                }
                if (f3aVar2.T) {
                    f3aVar2.R = false;
                    TextureView textureView2 = new TextureView(activity);
                    f3aVar2.Q = textureView2;
                    viewGroup.addView(textureView2, 0, vxe.c(i, i));
                }
                rkc rkcVar = MediaController.z().j0;
                if (rkcVar != null) {
                    rkcVar.f0();
                }
                rkc rkcVar2 = f3aVar2.x;
                if (rkcVar2 != null) {
                    rkcVar2.f0();
                    f3aVar2.x.l0();
                    f3aVar2.x = null;
                }
                yc2 yc2Var5 = f3aVar2.P;
                if (yc2Var5 != null && yc2Var5.getMessageObject() != null) {
                    ud4.H(f3aVar2.P.getMessageObject().K1);
                    File J = ud4.J(f3aVar2.P.getMessageObject().F0());
                    if (J != null && !J.exists()) {
                        J = new File(J.getPath() + ".enc");
                    }
                    if (J == null || !J.exists()) {
                        ud4.H(f3aVar2.P.getMessageObject().K1);
                        J = ud4.O(f3aVar2.P.getMessageObject().k, false, true);
                        if (J != null && !J.exists()) {
                            J = new File(J.getPath() + ".enc");
                        }
                    }
                    if ((J == null || !J.exists()) && f3aVar2.P.getMessageObject().k.attachPath != null) {
                        J = new File(f3aVar2.P.getMessageObject().k.attachPath);
                    }
                    if (J != null && J.exists()) {
                        rkc rkcVar3 = new rkc();
                        f3aVar2.x = rkcVar3;
                        rkcVar3.K = new jc9(f3aVar2, (byte) 8);
                        if (f3aVar2.W != null) {
                            rkcVar3.L = new bc9((Object) f3aVar2, (byte) 9);
                        }
                        if (f3aVar2.T) {
                            rkcVar3.z0(f3aVar2.Q);
                        }
                        f3aVar2.x.i0(Uri.fromFile(J), "other");
                        f3aVar2.x.g0();
                        ku3 ku3Var = f3aVar2.F;
                        if (ku3Var != null) {
                            ku3Var.s = f3aVar2.x;
                            ku3Var.a();
                        }
                    }
                    ov1 ov1Var = this.a;
                    ov1Var.showDialog(ov1Var.ya);
                    return false;
                }
                kj5 kj5Var2 = f3aVar2.y;
                if (kj5Var2 != null) {
                    viewGroup.removeView(kj5Var2);
                    f3aVar2.y = null;
                }
                z77 z77Var3 = f3aVar2.N;
                boolean z2 = z77Var3 != null && z77Var3.O3();
                z77 z77Var4 = f3aVar2.N;
                if (z77Var4 != null && z77.B0(z77Var4.k) != dgc.h(f3aVar2.N.K1).e()) {
                    kj5 kj5Var3 = new kj5(activity, 3);
                    f3aVar2.y = kj5Var3;
                    kj5Var3.q(true);
                    if (z2) {
                        long B0 = z77.B0(f3aVar2.N.k);
                        z77 z77Var5 = f3aVar2.N;
                        String str = "";
                        if (B0 > j) {
                            TLRPC.User X1 = fg7.s1(z77Var5.K1).X1(Long.valueOf(B0));
                            if (X1 != null) {
                                str = rgc.k(X1, true);
                            }
                        } else {
                            TLRPC.Chat M0 = fg7.s1(z77Var5.K1).M0(Long.valueOf(-B0));
                            if (M0 != null) {
                                str = M0.title;
                            }
                        }
                        f3aVar2.y.u(gl.T2(ue6.a0(null, null, f3aVar2.T ? 2131743232 : 2131743153, str)));
                    } else {
                        f3aVar2.y.u(gl.T2(ue6.M0(f3aVar2.T ? 2131743233 : 2131743154, null)));
                    }
                    f3aVar2.y.r(12.0f);
                    f3aVar2.y.setPadding(gl.M((z2 || f3aVar2.P.G) ? 0.0f : 6.0f), 0, 0, 0);
                    boolean z3 = f3aVar2.T;
                    kj5 kj5Var4 = f3aVar2.y;
                    if (z3) {
                        kj5Var4.p(0.5f, 0.0f);
                        kj5Var = f3aVar2.y;
                        kj5Var.L = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        kj5Var4.p(0.0f, gl.M(34.0f));
                        kj5Var = f3aVar2.y;
                        kj5Var.L = Layout.Alignment.ALIGN_NORMAL;
                    }
                    kj5Var.v(14.0f);
                    kj5 kj5Var5 = f3aVar2.y;
                    kj5Var5.h = kj5.a(kj5Var5.getText(), f3aVar2.y.getTextPaint());
                    boolean z4 = f3aVar2.T;
                    kj5 kj5Var6 = f3aVar2.y;
                    yc2 yc2Var6 = f3aVar2.P;
                    if (z4) {
                        viewGroup.addView(kj5Var6, vxe.d((int) ((yc2Var6.getWidth() / gl.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((f3aVar2.P.getHeight() + f3aVar2.L) / gl.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        viewGroup.addView(kj5Var6, vxe.d((int) ((yc2Var6.getWidth() / gl.p) * 0.6f), 150.0f, 17, ((((f3aVar2.P.getWidth() * (-0.39999998f)) / 2.0f) + f3aVar2.P.getBoundsLeft()) / gl.p) + 1.0f, ((-75.0f) - ((f3aVar2.P.getHeight() / gl.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    f3aVar2.y.w();
                }
                TextView textView = f3aVar2.E;
                if (textView != null) {
                    viewGroup.removeView(textView);
                    f3aVar2.E = null;
                }
                TextView textView2 = new TextView(activity);
                f3aVar2.E = textView2;
                textView2.setTextColor(-1);
                f3aVar2.E.setTypeface(gl.o());
                boolean o = etb.I.o();
                TextView textView3 = f3aVar2.E;
                if (o) {
                    textView3.setBackground(etb.i0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(etb.i0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                f3aVar2.E.setPadding(gl.M(12.0f), gl.M(6.0f), gl.M(12.0f), gl.M(6.0f));
                g4f.a(f3aVar2.E);
                f3aVar2.E.setText(ue6.M0(z2 ? 2131743158 : 2131743155, null));
                f3aVar2.E.setOnClickListener(new b3a(f3aVar2, (byte) 1));
                viewGroup.addView(f3aVar2.E, vxe.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (e3aVar = f3aVar2.O) != null && e3aVar.getMessageObject() != null && f3aVar2.O.getMessageObject().k != null) {
                    f3aVar2.O.getMessageObject().k.media_unread = false;
                    f3aVar2.O.invalidate();
                }
                ov1 ov1Var2 = this.a;
                ov1Var2.showDialog(ov1Var2.ya);
                return false;
            }
        } else {
            if (z77.Q4(z77Var.k) || z77Var.g4()) {
                boolean V = MediaController.z().V(z77Var);
                MediaController.z().u0(V ? this.a.j6(z77Var, false) : null, false);
                if (V && (g02Var = this.a.c4) != null) {
                    g02Var.a(z77Var, "open_media", bc4.f(z77Var), null, true);
                }
                return V;
            }
            if (z77Var.I3()) {
                MediaController z5 = MediaController.z();
                ArrayList G = this.a.D0.G();
                ov1 ov1Var3 = this.a;
                long j3 = ov1Var3.d7;
                boolean z6 = !ov1Var3.D0.O;
                if (ov1Var3.x4) {
                    long c = ov1Var3.c();
                    z = z6;
                    j2 = c;
                } else {
                    z = z6;
                    j2 = 0;
                }
                boolean q0 = z5.q0(G, z77Var, j3, z, null, j2);
                if (q0 && (g02Var2 = this.a.c4) != null) {
                    g02Var2.a(z77Var, "open_media", bc4.f(z77Var), null, true);
                }
                return q0;
            }
        }
        return false;
    }

    public final void o(TLRPC.User user, boolean z) {
        int i;
        int i2;
        int i3;
        if (user != null) {
            long j = user.id;
            if (j != 489000) {
                TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                int i4 = 0;
                if (userProfilePhoto == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                    z = false;
                }
                ov1 ov1Var = this.a;
                TLRPC.User user2 = ov1Var.f;
                if (user2 != null && user2.id == j && ov1Var.g4 == 0 && ov1Var.p1 != null) {
                    i3 = ((e) ov1Var).currentAccount;
                    if (cs0.f0(i3, user.id) != null) {
                        ov1Var.p1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) ov1Var).currentAccount;
                    cs0 f0 = cs0.f0(i, user.id);
                    if (f0 != null) {
                        ov1Var.presentFragment(f0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = ov1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.y3(i4);
                Activity parentActivity = ov1Var.getParentActivity();
                i2 = ((e) ov1Var).classGuid;
                gl.h3(parentActivity, i2);
                ov1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override // sc2
    public final void o0(yc2 yc2Var, int i, int i2) {
        z77 messageObject;
        TLRPC.TL_factCheck R0;
        String str;
        ov1 ov1Var = this.a;
        kj5 kj5Var = ov1Var.P1;
        if (kj5Var != null) {
            kj5Var.f(true);
        }
        if (ov1Var.getParentActivity() == null || (messageObject = yc2Var.getMessageObject()) == null || (R0 = messageObject.R0()) == null || R0.country == null) {
            return;
        }
        try {
            str = new Locale("", R0.country).getDisplayCountry(ue6.D0().y);
        } catch (Exception e) {
            zd4.g(e, true);
            str = R0.country;
        }
        kj5 kj5Var2 = new kj5(ov1Var.getParentActivity(), 3);
        kj5Var2.q(true);
        kj5Var2.L = Layout.Alignment.ALIGN_NORMAL;
        kj5Var2.d = -1L;
        kj5Var2.U = true;
        kj5Var2.e = true;
        kj5Var2.r(12.0f);
        ov1Var.P1 = kj5Var2;
        kj5Var2.r0 = new xj1(this, kj5Var2, (byte) 22);
        kj5Var2.u(gl.T2(ue6.a0(null, null, 2131750805, str)));
        ov1Var.P1.l(ov1Var.L);
        ov1Var.m1.addView(ov1Var.P1, vxe.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
        ov1Var.m1.post(new oq1((Object) this, (Object) yc2Var, i2, i, (byte) 2));
    }

    @Override // sc2
    public final void o1(yc2 yc2Var, boolean z) {
        f(yc2Var, z, false, false);
    }

    @Override // sc2
    public final void o2() {
        ov1 ov1Var = this.a;
        if (!ov1Var.getUserConfig().p()) {
            p31.b0(ov1Var).Q(R.raw.star_premium_2, 36, gl.O2(ue6.H(',', "UnlockSimilarChannelsPremium", ov1Var.getMessagesController().l4.a2.f()), -1, 0, new hu1(this, (byte) 4), null)).j();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", ov1Var.l6);
        bundle.putInt("start_from", 10);
        ov1Var.presentFragment(new jp6(bundle, ov1Var.p1.getSharedMediaPreloader()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sc2
    public final boolean p0(yc2 yc2Var, TLRPC.Chat chat) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        ic0 ic0Var;
        int i6;
        int i7;
        es1 es1Var;
        ds1 ds1Var;
        if (!i()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(ae2.K(chat, false));
        ov1 ov1Var = this.a;
        byte b = 1;
        int i8 = (isEmpty || ov1Var.e == null || ((es1Var = ov1Var.d1) != null && es1Var.getVisibility() == 0) || ((ds1Var = ov1Var.T) != null && ds1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat2 = ov1Var.e;
        int i9 = (chat2 == null || !(ov1Var.s4 == 0 || ov1Var.x4) || (ae2.T(chat2) && !ov1Var.e.megagroup)) ? 0 : 1;
        TLRPC.Chat chat3 = ov1Var.e;
        int i10 = (chat3 == null || chat3.id != chat.id || ov1Var.j8()) ? 1 : 0;
        oc0[] oc0VarArr = new oc0[i10 + 1 + i8 + i9];
        oc0VarArr[0] = oc0.d;
        if (i10 != 0) {
            oc0VarArr[1] = chat.broadcast ? oc0.e : oc0.f;
            i = 2;
        } else {
            i = 1;
        }
        if (i8 != 0) {
            oc0VarArr[i] = oc0.n;
            i++;
        }
        if (i9 != 0) {
            oc0VarArr[i] = oc0.r;
        }
        TLRPC.ChatFull N0 = ov1Var.getMessagesController().N0(chat.id);
        if (N0 != null) {
            ic0Var = ic0.a(chat, N0, oc0VarArr);
            i4 = i8;
            i5 = i9;
            i3 = i10;
            str = null;
        } else {
            i2 = ((e) ov1Var).classGuid;
            iq5 m = iq5.m(dgc.t0, 0, chat);
            iq5 m2 = iq5.m(dgc.t0, 1, chat);
            String str2 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            i3 = i10;
            i4 = i8;
            i5 = i9;
            str = null;
            ic0Var = new ic0(m, m2, null, str2, null, null, chatPhoto != null ? chatPhoto.strippedBitmap : null, chat, oc0VarArr, new hc0(i2, or7.T, chat));
        }
        if (wj4.j(ic0Var)) {
            wj4.t().J((ViewGroup) ov1Var.fragmentView, ov1Var.Da, ic0Var, new he((Object) this, (Object) chat, (Object) yc2Var, (byte) 16));
            return true;
        }
        hx5 K = hx5.K(ov1Var, yc2Var);
        K.b(R.drawable.msg_openprofile, ue6.M0(2131747500, str), new ku1(this, chat, b), false);
        if (chat.broadcast) {
            i6 = R.drawable.msg_channel;
            i7 = 2131747525;
        } else {
            i6 = R.drawable.msg_discussion;
            i7 = 2131747513;
        }
        K.l(i6, ue6.M0(i7, str), new co1(this, yc2Var, chat, (byte) 8), i3);
        K.l(R.drawable.msg_mention, ue6.M0(2131748352, str), new ku1(this, chat, (byte) 2), i4);
        K.l(R.drawable.msg_search, ue6.M0(2131753743, str), new ku1(this, chat, (byte) 3), i5);
        K.t = false;
        K.i = (byte) 3;
        K.h0 = true;
        K.d0(0.0f, -gl.M(48.0f));
        K.c0();
        return true;
    }

    @Override // sc2
    public final hrb p2() {
        return this.a.w9;
    }

    @Override // sc2
    public final void q() {
        this.a.Cc();
    }

    @Override // sc2
    public final void q1(w77 w77Var) {
        StaticLayout staticLayout = w77Var.e;
        if (staticLayout == null || staticLayout.getText() == null) {
            return;
        }
        String charSequence = w77Var.e.getText().toString();
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new ml2(w77Var.L, charSequence, false), 0, spannableString.length(), 33);
        gl.g(spannableString);
        p31.b0(this.a).i(ue6.M0(2131751979, null)).j();
    }

    @Override // sc2
    public final void q2(yc2 yc2Var) {
        this.a.La(yc2Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x066d, code lost:
    
        if (r0.exists() == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0733, code lost:
    
        if (r2.startsWith("text/x-web-markdown") == false) goto L208;
     */
    /* JADX WARN: Removed duplicated region for block: B:216:0x077b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    @Override // sc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r0(yc2 yc2Var, float f, float f2, boolean z) {
        g02 g02Var;
        int i;
        z77 z77Var;
        boolean z2;
        z77 z77Var2;
        long j;
        long j2;
        long j3;
        File file;
        boolean z3;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        int i2;
        z77 messageObject = yc2Var.getMessageObject();
        int i3 = messageObject.D;
        TLRPC.Message message2 = messageObject.k;
        int i4 = 2;
        if (i3 == 23) {
            TLRPC.MessageMedia messageMedia2 = message2.media;
            TL_stories.StoryItem storyItem = messageMedia2.storyItem;
            if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                return;
            }
            storyItem.dialogId = bh3.n(messageMedia2.peer);
            storyItem.messageId = messageObject.e1();
            storyItem.messageType = 2;
            vbb.b(storyItem, this.a.f);
            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), messageObject.k.media.storyItem, mbb.a(this.a.A0));
            return;
        }
        if (z77.K4(message2)) {
            i2 = ((e) this.a).currentAccount;
            if (sr3.q(i2).b(messageObject.k) == 1) {
                messageObject.P = true;
            }
        } else {
            messageObject.P = true;
        }
        if (messageObject.m4()) {
            this.a.Y5(yc2Var, false, false, f, f2, true, false, false);
            return;
        }
        if (messageObject.n4()) {
            return;
        }
        byte b = 0;
        if (z && (message = messageObject.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && !TextUtils.isEmpty(webPage.url)) {
            String str = messageObject.k.media.webpage.url;
            gl.K0(str, false);
            if (this.a.ta(str, yc2Var, null, messageObject.e1(), 2)) {
                return;
            }
            x01 x01Var = this.a.tc;
            if (x01Var != null) {
                x01Var.a(true);
            }
            this.a.tc = yc2Var.getMessageObject() != null ? new ru1(this, yc2Var, b) : null;
            y01.t(this.a.getParentActivity(), Uri.parse(str), true, false, false, this.a.tc, null, false, true, false, false);
            return;
        }
        if (messageObject.T2()) {
            iu1 iu1Var = new iu1(this, messageObject, b);
            TLRPC.MessageMedia n1 = z77.n1(messageObject.k);
            TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) (TLRPC.TL_messageMediaDice.class.isInstance(n1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaDice.class.cast(n1) : null);
            if (tL_messageMediaDice == null || !TextUtils.equals("🎲", tL_messageMediaDice.emoticon)) {
                iu1Var.run();
                return;
            }
            fg7 messagesController = this.a.getMessagesController();
            et etVar = new et(this, messageObject, iu1Var, (byte) 11);
            TLRPC.EmojiGameInfo emojiGameInfo = messagesController.m5;
            if (emojiGameInfo != null) {
                etVar.a(Boolean.valueOf(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo));
                return;
            }
            ArrayList arrayList = messagesController.l5;
            if (arrayList != null) {
                arrayList.add(etVar);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            messagesController.l5 = arrayList2;
            arrayList2.add(etVar);
            messagesController.getConnectionsManager().sendRequestTyped(new TLRPC.TL_messages_getEmojiGameInfo(), new hc(b), new pb7(messagesController, (byte) 5));
            return;
        }
        if ((messageObject.G2() && (!messageObject.F2() || (this.a.Wa.e.containsKey(dx3.p(z77.U(messageObject.F0()))) && this.a.f != null))) || messageObject.V3()) {
            this.a.ib(yc2Var);
            ov1 ov1Var = this.a;
            ov1Var.Wa.k(yc2Var, ov1Var, true);
            this.a.A0.M0(false);
            return;
        }
        byte b2 = 6;
        if (messageObject.l5()) {
            tm1 Eb = this.a.Eb(messageObject, false);
            xf2 Db = this.a.Db(messageObject);
            yc2Var.invalidate();
            final SecretMediaViewer d = SecretMediaViewer.d();
            final Activity parentActivity = this.a.getParentActivity();
            int i5 = dgc.t0;
            d.a = i5;
            ImageReceiver imageReceiver = d.h;
            imageReceiver.d = i5;
            if (d.b != parentActivity) {
                d.b = parentActivity;
                d.f1 = new xz9(parentActivity, null);
                f56 f56Var = new f56((byte) 19, parentActivity, d);
                d.d = f56Var;
                f56Var.setBackgroundDrawable(d.k0);
                d.d.setFocusable(true);
                d.d.setFocusableInTouchMode(true);
                d.d.setClipChildren(false);
                d.d.setClipToPadding(false);
                d.e = new rt(d, parentActivity);
                View view = new View(parentActivity);
                d.f = view;
                view.setBackgroundColor(2130706432);
                d.e.addView(d.f, vxe.e(-1, -2, 80));
                d.e.setFocusable(false);
                d.d.addView(d.e);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d.e.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.gravity = 51;
                d.e.setLayoutParams(layoutParams);
                d.e.setFitsSystemWindows(true);
                d.e.setOnApplyWindowInsetsListener(new pw0(d, (byte) 2));
                d.e.setSystemUiVisibility(1792);
                GestureDetector gestureDetector = new GestureDetector(d.e.getContext(), d);
                d.K0 = gestureDetector;
                gestureDetector.setOnDoubleTapListener(d);
                h20 h20Var = new h20(b2, parentActivity, d);
                d.G = h20Var;
                h20Var.setTitleColor(-1);
                d.G.setSubtitleColor(-1);
                d.G.setBackgroundColor(2130706432);
                d.G.setOccupyStatusBar(true);
                d.G.K(1090519039, false);
                d.G.L(-1, false);
                d.G.setBackButtonImage(R.drawable.ic_ab_back);
                d.G.setTitleRightMargin(gl.M(70.0f));
                d.e.addView(d.G, vxe.c(-2.0f, -1));
                d.G.setActionBarMenuOnItemClick(new ms8(d, (byte) 12));
                kj5 kj5Var = new kj5(parentActivity, 1);
                d.r = kj5Var;
                kj5Var.o(1.0f, -26.0f);
                d.r.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
                d.e.addView(d.r, vxe.d(-1, 80.0f, 53, 0.0f, 48.0f, 0.0f, 0.0f));
                y2a y2aVar = new y2a(d, parentActivity);
                d.n = y2aVar;
                d.e.addView(y2aVar, vxe.d(or7.D1, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
                xm8 xm8Var = new xm8(d, (byte) 12);
                d.T = new z2a(d, parentActivity);
                View view2 = new View(parentActivity);
                d.S = view2;
                view2.setBackgroundColor(2130706432);
                d.T.addView(d.S, vxe.e(-1, -1, or7.D1));
                era eraVar = new era(d.e.getContext());
                d.R = eraVar;
                eraVar.setTextColor(-1);
                d.R.setGravity(53);
                d.R.setTextSize(14);
                d.R.setImportantForAccessibility(2);
                d.T.addView(d.R, vxe.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
                iv8 iv8Var = new iv8((byte) 3, parentActivity, d);
                d.Q = iv8Var;
                zkc zkcVar = new zkc(iv8Var);
                d.P = zkcVar;
                zkcVar.z = gl.M(2.0f);
                zkc zkcVar2 = d.P;
                zkcVar2.k = 872415231;
                zkcVar2.l = 872415231;
                zkcVar2.m = -1;
                zkcVar2.n = -1;
                zkcVar2.A = 1509949439;
                zkcVar2.j = xm8Var;
                d.T.addView(d.Q);
                d.e.addView(d.T, vxe.e(-1, 48, 80));
                wf8 wf8Var = new wf8(null, new d73(), (byte) 1);
                d.X = wf8Var;
                wf8Var.j0 = true;
                wf8Var.h0 = false;
                jh8 jh8Var = new jh8(d.e.getContext());
                d.Y = jh8Var;
                jh8Var.setFactory(new ViewSwitcher.ViewFactory() { // from class: u2a
                    @Override // android.widget.ViewSwitcher.ViewFactory
                    public final View makeView() {
                        SecretMediaViewer secretMediaViewer = SecretMediaViewer.this;
                        return new ih8(parentActivity, secretMediaViewer.Z, secretMediaViewer.X, new aq0(secretMediaViewer, (byte) 3), new t2a());
                    }
                });
                d.Y.setVisibility(4);
                if (!d.v1) {
                    d.v1 = true;
                    d.Y.setLayerType(2, null);
                    d.Y.getCurrentView().setLayerType(2, null);
                    d.Y.getNextView().setLayerType(2, null);
                }
                ImageView imageView = new ImageView(parentActivity);
                d.U = imageView;
                imageView.setBackground(etb.K(gl.M(64.0f), 1711276032));
                ck8 ck8Var = new ck8(28);
                d.V = ck8Var;
                ck8Var.setCallback(d.U);
                d.U.setImageDrawable(d.V);
                d.U.setScaleType(ImageView.ScaleType.CENTER);
                d.U.setScaleX(0.6f);
                d.U.setScaleY(0.6f);
                d.U.setAlpha(0.0f);
                d.U.setPivotX(gl.M(32.0f));
                d.U.setPivotY(gl.M(32.0f));
                d.e.addView(d.U, vxe.e(64, 64, 17));
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                d.c = layoutParams2;
                layoutParams2.height = -1;
                layoutParams2.format = -3;
                layoutParams2.width = -1;
                layoutParams2.gravity = 48;
                layoutParams2.type = 99;
                layoutParams2.flags = -2147409656;
                gl.g2();
                imageReceiver.p0(d.e);
                imageReceiver.V0 = true;
                rrb m = d.X.m(d.d.getContext());
                gl.C2(m);
                d.e.addView(m);
                d.X.Q(d.e);
                d.X.i0 = true;
            }
            SecretMediaViewer.d().h(messageObject, this.a.fb, Eb, Db);
            return;
        }
        if (z77.H2(messageObject.F0()) && z77.i1(messageObject.F0()) != null) {
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(z77.i1(messageObject.F0()));
            ov1 ov1Var2 = this.a;
            tz3 tz3Var = new tz3(ov1Var2, ov1Var2.getParentActivity(), this.a.Da, arrayList3);
            boolean X7 = this.a.X7();
            tz3Var.g0 = X7;
            tz3Var.h = X7;
            this.a.showDialog(tz3Var);
            return;
        }
        if (z77.j1(messageObject.k) != null) {
            u9b u9bVar = new u9b(this.a.getParentActivity(), this.a, z77.j1(messageObject.k), null, (this.a.d1.getVisibility() == 0 || !((chat = this.a.e) == null || ae2.t(chat))) ? null : this.a.a0, this.a.Da);
            boolean X72 = this.a.X7();
            u9bVar.g0 = X72;
            u9bVar.h = X72;
            this.a.showDialog(u9bVar);
            return;
        }
        if (z77.K4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.Z4()) || z77.t3(messageObject.k))) {
            if (messageObject.q4()) {
                if (z77.t3(messageObject.k) || z77.R3(messageObject.k)) {
                    byte b3 = 1;
                    this.a.Y9(messageObject, true, false);
                    if (messageObject.T0 != null) {
                        x01 x01Var2 = this.a.tc;
                        if (x01Var2 != null) {
                            x01Var2.a(true);
                        }
                        this.a.tc = yc2Var.getMessageObject() != null ? new ru1(this, yc2Var, b3) : null;
                        Activity parentActivity2 = this.a.getParentActivity();
                        Uri parse = Uri.parse(messageObject.T0);
                        ov1 ov1Var3 = this.a;
                        y01.t(parentActivity2, parse, true, false, false, ov1Var3.tc, null, false, ov1Var3.getMessagesController().l4.J2.f, false, false);
                        return;
                    }
                    return;
                }
                if (z77.K4(messageObject.k)) {
                    this.a.Y9(messageObject, true, false);
                }
            }
            if (messageObject.L0() > 0.0d && messageObject.g2() > 0 && !messageObject.j3) {
                messageObject.c0 = (float) (messageObject.g2() / messageObject.L0());
            }
            if (!this.a.wa(yc2Var, messageObject) || (g02Var = this.a.c4) == null) {
                return;
            }
            g02Var.a(messageObject, "open_media", bc4.f(messageObject), null, false);
            return;
        }
        int i6 = messageObject.D;
        if (i6 == 3) {
            this.a.Eb(messageObject, true);
            try {
                String str2 = messageObject.k.attachPath;
                File file2 = (str2 == null || str2.length() == 0) ? null : new File(messageObject.k.attachPath);
                if (file2 == null || !file2.exists()) {
                    ud4 fileLoader = this.a.getFileLoader();
                    TLRPC.Message message3 = messageObject.k;
                    fileLoader.getClass();
                    file2 = ud4.O(message3, false, true);
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (Build.VERSION.SDK_INT >= 24) {
                    intent.setFlags(1);
                    Activity parentActivity3 = this.a.getParentActivity();
                    org.telegram.messenger.a.d();
                    intent.setDataAndType(FileProvider.c(parentActivity3, "org.telegram.messenger.beta.provider", file2), "video/mp4");
                } else {
                    intent.setDataAndType(Uri.fromFile(file2), "video/mp4");
                }
                this.a.getParentActivity().startActivityForResult(intent, 500);
                return;
            } catch (Exception e) {
                zd4.g(e, true);
                this.a.F4(messageObject);
                return;
            }
        }
        if (i6 == 4) {
            if (gl.I1(this.a)) {
                boolean C3 = messageObject.C3();
                ov1 ov1Var4 = this.a;
                if (!C3) {
                    ag6 ag6Var = new ag6(ov1Var4.h == null ? 3 : 0);
                    ag6Var.M0 = this.a;
                    ag6Var.G0(messageObject);
                    this.a.presentFragment(ag6Var);
                    return;
                }
                TLRPC.Chat chat2 = ov1Var4.e;
                if (chat2 != null && !ae2.n(chat2) && !this.a.e.megagroup) {
                    i4 = 6;
                }
                ag6 ag6Var2 = new ag6(i4);
                ag6Var2.M0 = this.a;
                ag6Var2.G0(messageObject);
                this.a.presentFragment(ag6Var2);
                return;
            }
            return;
        }
        if (i6 != 9 && i6 != 0) {
            return;
        }
        if (messageObject.I0().toLowerCase().endsWith("attheme")) {
            String str3 = messageObject.k.attachPath;
            if (str3 != null && str3.length() != 0) {
                file = new File(messageObject.k.attachPath);
            }
            file = null;
            if (file == null) {
                ud4 fileLoader2 = this.a.getFileLoader();
                TLRPC.Message message4 = messageObject.k;
                fileLoader2.getClass();
                z3 = true;
                File O = ud4.O(message4, false, true);
                if (O.exists()) {
                    file = O;
                }
            } else {
                z3 = true;
            }
            dtb u = etb.u(file, messageObject.I0(), null, z3);
            ov1 ov1Var5 = this.a;
            if (u != null) {
                ov1Var5.presentFragment(new uvb(u));
                return;
            }
            ov1Var5.N4 = -1;
        }
        if (messageObject.x()) {
            PhotoViewer r0 = PhotoViewer.r0();
            ov1 ov1Var6 = this.a;
            r0.T1(null, ov1Var6, ov1Var6.Da);
            PhotoViewer r02 = PhotoViewer.r0();
            ov1 ov1Var7 = this.a;
            if (messageObject.D != 0) {
                j = ov1Var7.l6;
                j2 = ov1Var7.d7;
                j3 = ov1Var7.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            z77Var = messageObject;
            r02.l1(z77Var, ov1Var7, j, j2, j3, this.a.fb);
            z2 = true;
        } else {
            z77Var = messageObject;
            z2 = false;
        }
        Pattern pattern = ho6.a;
        String Q0 = z77Var.Q0();
        if (!"md".equalsIgnoreCase(Q0) && !"mkd".equalsIgnoreCase(Q0) && !"mdwn".equalsIgnoreCase(Q0) && !"mkdn".equalsIgnoreCase(Q0) && !"mdown".equalsIgnoreCase(Q0) && !"markdown".equalsIgnoreCase(Q0)) {
            String t1 = z77Var.t1();
            if (t1 != null) {
                String lowerCase = t1.toLowerCase();
                if (!lowerCase.startsWith("text/markdown")) {
                    if (!lowerCase.startsWith("text/x-markdown")) {
                    }
                }
            }
            if (!ho6.g(z77Var)) {
                z77Var2 = z77Var;
                if (z2) {
                    try {
                        gl.s2(z77Var2, this.a.getParentActivity(), this.a.Da, false);
                        return;
                    } catch (Exception e2) {
                        zd4.g(e2, true);
                        this.a.F4(z77Var2);
                        return;
                    }
                }
                return;
            }
        }
        z77Var2 = z77Var;
        ov1 ov1Var8 = this.a;
        if (ov1Var8.getParentActivity() != null) {
            hd hdVar = new hd(3, ov1Var8.Da, ov1Var8.getParentActivity());
            hdVar.setCanceledOnTouchOutside(false);
            boolean[] zArr = {false};
            hdVar.setOnCancelListener(new oo1(zArr, (byte) 0));
            hdVar.q(150L);
            new Thread(new yc7(ov1Var8, z77Var2, hdVar, zArr, (byte) 29)).start();
        }
        z2 = true;
        if (z2) {
        }
    }

    @Override // sc2
    public final void s0() {
        yc2 yc2Var;
        z77 messageObject;
        km m;
        ov1 ov1Var = this.a;
        if (ov1Var.A3 || wja.w0 || ov1Var.A0 == null || ov1Var.getParentActivity() == null || ov1Var.fragmentView == null) {
            return;
        }
        kj5 kj5Var = ov1Var.I2;
        if (kj5Var == null) {
            int indexOfChild = ov1Var.m1.indexOfChild(ov1Var.U);
            if (indexOfChild == -1) {
                return;
            }
            kj5 x4 = ov1Var.x4(250.0f, 3, indexOfChild + 1, false);
            ov1Var.I2 = x4;
            x4.d = 10000L;
            x4.m(ov1Var.getParentActivity().getResources().getDrawable(R.drawable.tooltip_sound).mutate());
            ov1Var.I2.u(ue6.M0(2131753747, null));
        } else if (kj5Var.W) {
            return;
        }
        int childCount = ov1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ov1Var.A0.getChildAt(i);
            if ((childAt instanceof yc2) && (messageObject = (yc2Var = (yc2) childAt).getMessageObject()) != null && z77.K4(messageObject.k) && (m = yc2Var.getPhotoImage().m()) != null && m.o() >= 3000 && !ov1Var.I2.W) {
                ImageReceiver photoImage = yc2Var.getPhotoImage();
                float w7 = ov1Var.w7(yc2Var, photoImage.M0);
                float f = photoImage.O0;
                View view = (View) yc2Var.getParent();
                float w72 = ov1Var.w7(yc2Var, -yc2Var.getTop());
                if (w7 <= gl.M(80.0f)) {
                    continue;
                } else if ((w7 + f) - w72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                    ov1Var.ac = yc2Var;
                    kj5 kj5Var2 = ov1Var.I2;
                    kj5Var2.r0 = new un1(ov1Var, (byte) 9);
                    kj5Var2.x(ov1Var.v7(yc2Var, yc2Var.getNoSoundIconCenterX()), w7, true);
                    wja.C(true);
                    return;
                }
            }
        }
    }

    @Override // sc2
    public final String t(long j) {
        TLRPC.Peer peer;
        String C0;
        ov1 ov1Var = this.a;
        if (!rgc.w(ov1Var.f)) {
            TLRPC.Chat chat = ov1Var.e;
            if (chat != null && !ae2.V(chat) && (C0 = ov1Var.getMessagesController().C0(ov1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = ov1Var.r4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return ue6.M0(2131743664, null);
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x06a4, code lost:
    
        if (r7.paid_reactions_available == false) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x06aa, code lost:
    
        if (r4.isEmpty() != false) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x06e2, code lost:
    
        if (r5.f != null) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x06ea, code lost:
    
        if (ae2.p0(r5.e) == false) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x06f0, code lost:
    
        if (r4.isEmpty() != false) goto L184;
     */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0886  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x09c5 A[LOOP:3: B:262:0x09c3->B:263:0x09c5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0a29  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0a43  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0ad2  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0965  */
    @Override // sc2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t0(yc2 yc2Var, TLRPC.PollAnswer pollAnswer) {
        an8 an8Var;
        TLRPC.PollAnswer pollAnswer2;
        an8 an8Var2;
        ov1 ov1Var;
        wm8 wm8Var;
        wl0 wl0Var;
        z77 z77Var;
        boolean z;
        boolean z2;
        boolean z3;
        an8 an8Var3;
        z77 z77Var2;
        hx5 hx5Var;
        ov1 ov1Var2;
        boolean z4;
        ul1 ul1Var;
        int size;
        int i;
        ViewGroup viewGroup;
        an8 an8Var4;
        boolean z5;
        TLRPC.User user;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll;
        boolean z6;
        byte[] bArr;
        wm8 wm8Var2;
        TLRPC.PollAnswerVoters pollAnswerVoters;
        boolean z7;
        an8 an8Var5;
        ArrayList arrayList;
        byte[] bArr2;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll2;
        TLRPC.PollAnswer pollAnswer3;
        String str;
        boolean z8;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll3;
        String str2;
        boolean z9;
        ArrayList<TLRPC.PollAnswerVoters> arrayList2;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll4;
        ov1 ov1Var3 = this.a;
        if (ov1Var3.getParentActivity() != null && ov1Var3.getParentActivity() != null) {
            kj5 kj5Var = ov1Var3.M1;
            if (kj5Var != null && kj5Var.W) {
                kj5Var.f(true);
            }
            mt1 mt1Var = ov1Var3.Q1;
            if (mt1Var != null && mt1Var.W) {
                mt1Var.f(true);
            }
            z77 primaryMessageObject = yc2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia m1 = z77.m1(primaryMessageObject);
            if (primaryMessageObject != null && (m1 instanceof TLRPC.TL_messageMediaPoll)) {
                ov1Var3.v5 = primaryMessageObject;
                ov1Var3.w5 = null;
                an8 an8Var6 = new an8(ov1Var3.getParentActivity(), ov1Var3.getResourceProvider());
                byte[] bArr3 = pollAnswer.option;
                an8Var6.M = yc2Var;
                an8Var6.Q = bArr3;
                z77 messageObject = yc2Var.getMessageObject();
                an8Var6.I = messageObject;
                an8Var6.J = messageObject != null && messageObject.O3();
                yc2 yc2Var2 = an8Var6.M;
                wm8 wm8Var3 = an8Var6.d;
                if (yc2Var2 != null) {
                    an8Var6.N = ov1Var3.R9 - gl.M(4.0f);
                    an8Var6.O = yc2Var.n;
                    if (yc2Var.getParent() instanceof View) {
                        View view = (View) yc2Var.getParent();
                        an8Var6.N = view.getY() + an8Var6.N;
                        an8Var6.O = view.getY() + an8Var6.O;
                    }
                    int width = an8Var6.M.getWidth();
                    int height = an8Var6.M.getHeight();
                    an8Var6.M.getHeight();
                    ym8 ym8Var = new ym8(an8Var6, an8Var6.getContext(), dgc.t0, an8Var6.M.getResourcesProvider(), bArr3, width, height);
                    an8Var = an8Var6;
                    an8Var.K = ym8Var;
                    an8Var.M.r0(ym8Var);
                    an8Var.K.s0(an8Var.M);
                    an8Var.K.setDelegate(new rcf((byte) 23));
                    ym8 ym8Var2 = an8Var.K;
                    z77 z77Var3 = an8Var.I;
                    u77 currentMessagesGroup = an8Var.M.getCurrentMessagesGroup();
                    yc2 yc2Var3 = an8Var.M;
                    ym8Var2.z3(z77Var3, currentMessagesGroup, yc2Var3.G, yc2Var3.F, yc2Var3.H, false);
                    ym8 ym8Var3 = an8Var.K;
                    ym8Var3.e6 = bArr3;
                    wm8Var3.addView(ym8Var3, new FrameLayout.LayoutParams(an8Var.M.getWidth(), height, 51));
                    zm8 zm8Var = new zm8(an8Var.getContext(), dgc.t0, an8Var.M.getResourcesProvider(), width, height, (byte) 0);
                    an8Var.L = zm8Var;
                    an8Var.M.t0(zm8Var);
                    an8Var.M.r0(an8Var.L);
                    an8Var.L.s0(an8Var.M);
                    an8Var.L.setDelegate(new r9f((byte) 23));
                    zm8 zm8Var2 = an8Var.L;
                    z77 z77Var4 = an8Var.I;
                    u77 currentMessagesGroup2 = an8Var.M.getCurrentMessagesGroup();
                    yc2 yc2Var4 = an8Var.M;
                    zm8Var2.z3(z77Var4, currentMessagesGroup2, yc2Var4.G, yc2Var4.F, yc2Var4.H, false);
                    wm8Var3.addView(an8Var.L, new FrameLayout.LayoutParams(an8Var.M.getWidth(), height, 51));
                } else {
                    an8Var = an8Var6;
                }
                vr1 vr1Var = an8Var.f;
                vr1Var.bringToFront();
                wm8 wm8Var4 = an8Var.e;
                wm8Var4.bringToFront();
                an8Var.n.bringToFront();
                vr1Var.v(false);
                Activity activity = an8Var.a;
                View view2 = new View(activity);
                atb atbVar = an8Var.b;
                hx5 J = hx5.J(wm8Var3, atbVar, view2, true);
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll5 = (TLRPC.TL_messageMediaPoll) z77.m1(an8Var.I);
                an8Var.W = z77.V4(tL_messageMediaPoll5);
                int i2 = 0;
                while (true) {
                    if (i2 >= tL_messageMediaPoll5.poll.answers.size()) {
                        pollAnswer2 = null;
                        break;
                    }
                    if (Arrays.equals(tL_messageMediaPoll5.poll.answers.get(i2).option, bArr3)) {
                        pollAnswer2 = tL_messageMediaPoll5.poll.answers.get(i2);
                        break;
                    }
                    i2++;
                }
                wl0 wl0Var2 = an8Var.H;
                if (pollAnswer2 != null) {
                    TLRPC.Poll poll = tL_messageMediaPoll5.poll;
                    boolean z10 = (poll.closed || poll.revoting_disabled) ? false : true;
                    boolean z11 = poll.multiple_choice;
                    ArrayList arrayList3 = new ArrayList();
                    TLRPC.PollResults pollResults = tL_messageMediaPoll5.results;
                    if (pollResults == null || (arrayList2 = pollResults.results) == null) {
                        tL_messageMediaPoll = tL_messageMediaPoll5;
                        z6 = z11;
                        bArr = bArr3;
                        wm8Var2 = wm8Var3;
                        pollAnswerVoters = null;
                        z7 = false;
                    } else {
                        int size2 = arrayList2.size();
                        z6 = z11;
                        int i3 = 0;
                        z7 = false;
                        TLRPC.PollAnswerVoters pollAnswerVoters2 = null;
                        while (i3 < size2) {
                            TLRPC.PollAnswerVoters pollAnswerVoters3 = arrayList2.get(i3);
                            int i4 = i3 + 1;
                            TLRPC.PollAnswerVoters pollAnswerVoters4 = pollAnswerVoters3;
                            wm8 wm8Var5 = wm8Var3;
                            boolean equals = Arrays.equals(pollAnswerVoters4.option, bArr3);
                            if (equals) {
                                pollAnswerVoters2 = pollAnswerVoters4;
                            }
                            byte[] bArr4 = bArr3;
                            if (pollAnswerVoters4.chosen) {
                                if (equals) {
                                    z7 = true;
                                }
                                ArrayList<TLRPC.PollAnswer> arrayList4 = tL_messageMediaPoll5.poll.answers;
                                int size3 = arrayList4.size();
                                tL_messageMediaPoll4 = tL_messageMediaPoll5;
                                int i5 = 0;
                                while (i5 < size3) {
                                    TLRPC.PollAnswer pollAnswer4 = arrayList4.get(i5);
                                    int i6 = i5 + 1;
                                    TLRPC.PollAnswer pollAnswer5 = pollAnswer4;
                                    ArrayList<TLRPC.PollAnswer> arrayList5 = arrayList4;
                                    int i7 = size3;
                                    if (Arrays.equals(pollAnswer5.option, pollAnswerVoters4.option)) {
                                        arrayList3.add(pollAnswer5);
                                    }
                                    arrayList4 = arrayList5;
                                    i5 = i6;
                                    size3 = i7;
                                }
                            } else {
                                tL_messageMediaPoll4 = tL_messageMediaPoll5;
                            }
                            wm8Var3 = wm8Var5;
                            i3 = i4;
                            bArr3 = bArr4;
                            tL_messageMediaPoll5 = tL_messageMediaPoll4;
                        }
                        tL_messageMediaPoll = tL_messageMediaPoll5;
                        bArr = bArr3;
                        wm8Var2 = wm8Var3;
                        pollAnswerVoters = pollAnswerVoters2;
                    }
                    if (pollAnswerVoters == null || pollAnswerVoters.voters <= 0 || !z77.A(tL_messageMediaPoll)) {
                        an8Var5 = an8Var;
                        arrayList = arrayList3;
                        z77Var = primaryMessageObject;
                        wm8Var = wm8Var2;
                        bArr2 = bArr;
                        tL_messageMediaPoll2 = tL_messageMediaPoll;
                    } else {
                        ja9 ja9Var = new ja9(ov1Var3.getCurrentAccount(), atbVar, activity);
                        hx5 M = J.M();
                        M.W(etb.p1(0.06f, etb.v0(etb.E8, atbVar)));
                        ml0 k = izd.k(atbVar);
                        View view3 = M.G;
                        byte b = 0;
                        if (view3 != null) {
                            ul0 c = wl0Var2.c(view3, null, false);
                            c.q(k);
                            view3.setBackground(c);
                        }
                        M.b(R.drawable.ic_ab_back, ue6.M0(2131753741, null), new jo1(J, b), false);
                        M.k();
                        an8Var5 = an8Var;
                        z77Var = primaryMessageObject;
                        arrayList = arrayList3;
                        wm8Var = wm8Var2;
                        byte[] bArr5 = bArr;
                        tL_messageMediaPoll2 = tL_messageMediaPoll;
                        View a = ja9Var.a(ov1Var3, z77.B0(an8Var.I.k), an8Var.I.e1(), bArr5, pollAnswerVoters.voters, new z55(an8Var, ov1Var3, (byte) 20));
                        ov1Var3 = ov1Var3;
                        bArr2 = bArr5;
                        M.q(a);
                        ja9Var.setMinimumHeight(gl.M(48.0f));
                        ja9Var.setText(ue6.G(pollAnswerVoters.voters, "PollVotesCount", new Object[0]));
                        ja9Var.a.d(pollAnswerVoters.recent_voters, false);
                        ja9Var.setLayoutParams(vxe.o(-1, 48));
                        int i8 = etb.I5;
                        rf0 Y = etb.Y(etb.w0(null, i8, false), 12, 0);
                        ytb M2 = cub.M(i8);
                        ja9Var.setBackground(Y);
                        cub.j(ja9Var, Y, null, M2, null);
                        ja9Var.setOnClickListener(new wy5(J, M, (byte) 24));
                        J.q(ja9Var);
                        J.k();
                    }
                    if (!z10) {
                        an8Var2 = an8Var5;
                        ov1Var = ov1Var3;
                        pollAnswer3 = pollAnswer2;
                        str = null;
                        z8 = false;
                    } else if (z7) {
                        str = null;
                        CharSequence M0 = ue6.M0(2131743466, null);
                        an8Var2 = an8Var5;
                        TLRPC.PollAnswer pollAnswer6 = pollAnswer2;
                        Runnable tm8Var = new tm8(an8Var2, z6, ov1Var3, arrayList, pollAnswer6);
                        ov1Var = ov1Var3;
                        pollAnswer3 = pollAnswer6;
                        z8 = false;
                        J.b(R.drawable.msg_unvote, M0, tm8Var, false);
                    } else {
                        an8Var2 = an8Var5;
                        ov1Var = ov1Var3;
                        pollAnswer3 = pollAnswer2;
                        ArrayList arrayList6 = arrayList;
                        str = null;
                        z8 = false;
                        if (en8.a(an8Var2.I) == 0) {
                            J.b(R.drawable.msg_select, ue6.M0(2131746870, null), new tm8(an8Var2, z6, pollAnswer3, ov1Var, arrayList6), false);
                        }
                    }
                    if (ov1Var.N4()) {
                        J.b(R.drawable.menu_reply, ue6.M0(2131746884, str), new la8((Object) an8Var2, (Object) ov1Var, (Object) pollAnswer3, (byte) 8), z8);
                    }
                    if (z77.B0(an8Var2.I.k) >= 0 || pollAnswer3.option == null) {
                        tL_messageMediaPoll3 = tL_messageMediaPoll2;
                        str2 = null;
                        z9 = false;
                    } else {
                        fg7 s1 = fg7.s1(an8Var2.I.K1);
                        tL_messageMediaPoll3 = tL_messageMediaPoll2;
                        String q = bh3.q(s1.b2(z77.B0(an8Var2.I.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(s1.N2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-z77.B0(an8Var2.I.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(an8Var2.I.e1());
                        sb.append("?option=");
                        sb.append(new String(Base64.encode(pollAnswer3.option, 9)));
                        String sb2 = sb.toString();
                        str2 = null;
                        z9 = false;
                        J.b(R.drawable.msg_link, ue6.M0(2131751719, null), new n68(an8Var2, sb2, (byte) 20), false);
                    }
                    J.b(R.drawable.msg_copy, ue6.M0(2131751724, str2), new n68(an8Var2, pollAnswer3, (byte) 21), z9);
                    TLRPC.Peer peer = pollAnswer3.added_by;
                    if (peer != null) {
                        long n = bh3.n(peer);
                        long e = dgc.h(an8Var2.I.K1).e();
                        wl0Var = wl0Var2;
                        long currentTime = ConnectionsManager.getInstance(an8Var2.I.K1).getCurrentTime();
                        ov1 ov1Var4 = ov1Var;
                        long g = fg7.s1(an8Var2.I.K1).l4.V.g(TimeUnit.SECONDS) + pollAnswer3.date;
                        if (!z77.l3(an8Var2.I.k)) {
                            TLRPC.Poll poll2 = tL_messageMediaPoll3.poll;
                            if (!poll2.closed && (poll2.creator || (n == e && currentTime < g))) {
                                J.b(R.drawable.msg_delete, ue6.M0(2131751555, null), new n68(an8Var2, bArr2, (byte) 22), true);
                            }
                        }
                        J.k();
                        TLObject b2 = fg7.s1(an8Var2.I.K1).b2(n);
                        SpannableStringBuilder S2 = gl.S2(ue6.V(null, null, 2131746895, bh3.t(b2), ue6.x(pollAnswer3.date, true)));
                        ov1Var = ov1Var4;
                        ft6 ft6Var = new ft6((Object) an8Var2, n, (Object) ov1Var, (byte) 23);
                        Context context = J.e;
                        FrameLayout frameLayout = new FrameLayout(context);
                        int i9 = etb.i6;
                        atb atbVar2 = J.d;
                        rf0 Y2 = etb.Y(etb.v0(i9, atbVar2), 0, 12);
                        ytb M3 = cub.M(i9);
                        frameLayout.setBackground(Y2);
                        cub.j(frameLayout, Y2, null, M3, atbVar2);
                        ne0 ne0Var = new ne0(context);
                        ne0Var.setRoundRadius(gl.M(17.0f));
                        bc0 bc0Var = new bc0((atb) null);
                        bc0Var.k(b2);
                        ne0Var.g(b2, bc0Var);
                        frameLayout.addView(ne0Var, vxe.d(34, 34.0f, 51, 13.0f, 11.0f, 0.0f, 11.0f));
                        TextView textView = new TextView(context);
                        cub.X(textView, etb.j5, atbVar2);
                        textView.setTextSize(1, 14.0f);
                        textView.setText(S2);
                        textView.setMaxWidth(gl.M(150.0f));
                        textView.setLineSpacing(gl.M(3.0f), 1.0f);
                        frameLayout.addView(textView, vxe.d(-2, -2.0f, 55, 59.0f, 8.0f, 16.0f, 0.0f));
                        frameLayout.setOnClickListener(new pf3(J, ft6Var, (byte) 29));
                        J.r(frameLayout, vxe.o(-1, -2));
                    } else {
                        wl0Var = wl0Var2;
                    }
                } else {
                    an8Var2 = an8Var;
                    ov1Var = ov1Var3;
                    wm8Var = wm8Var3;
                    wl0Var = wl0Var2;
                    z77Var = primaryMessageObject;
                }
                J.W(etb.p1(0.06f, etb.v0(etb.E8, atbVar)));
                J.T(wl0Var, izd.k(atbVar), false);
                J.b0();
                ViewGroup viewGroup2 = J.F;
                an8Var2.S = viewGroup2;
                viewGroup2.setPivotX(0.0f);
                an8Var2.S.setPivotY(0.0f);
                wm8Var4.addView(an8Var2.S, vxe.e(-2, -2, 51));
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                ov1Var.I6(z77Var, arrayList7, arrayList8, arrayList9);
                ul1 ul1Var2 = new ul1(ov1Var, (byte) 10);
                z77 z77Var5 = an8Var2.I;
                ArrayList arrayList10 = ov1Var.getMediaDataController().n;
                boolean z12 = (ov1Var.y() || ov1Var.W7() || ov1Var.f != null || !z77Var5.w2() || (ae2.T(ov1Var.e) && !ov1Var.e.megagroup) || ae2.p0(ov1Var.e) || arrayList10.isEmpty() || !z77Var5.k.reactions.can_see_list || z77Var5.k4()) ? false : true;
                if (z77Var5.k3()) {
                    TLRPC.ChatFull N0 = ov1Var.getMessagesController().N0(-z77Var5.Z0());
                    if (N0 != null) {
                        if (!ov1Var.y()) {
                            if (ov1Var.g4 != 5) {
                                if (!ov1Var.W7()) {
                                    if (z77Var5.c4()) {
                                        if (N0.available_reactions instanceof TLRPC.TL_chatReactionsNone) {
                                        }
                                    }
                                }
                            }
                        }
                        z = false;
                    }
                    z = true;
                } else {
                    if (!z77Var5.k4() && ov1Var.g4 != 5 && !ov1Var.y() && !ov1Var.W7() && z77Var5.c4()) {
                        if ((r7 = ov1Var.s8) != null) {
                        }
                    }
                    z = false;
                }
                boolean z13 = z;
                boolean z14 = (z12 || ov1Var.W7() || ov1Var.e == null || !z77Var5.O3() || !z77Var5.p4() || z77Var5.Y2() || z77Var5.n4() || z77Var5.m4() || z77Var5.k.media_unread || z77Var5.E4() || ConnectionsManager.getInstance(ov1Var.getCurrentAccount()).getCurrentTime() - z77Var5.k.date >= ov1Var.getMessagesController().l4.X0.f() || (!ae2.n0(ov1Var.e) && ae2.T(ov1Var.e)) || (chatFull = ov1Var.s8) == null || chatFull.participants_count > ov1Var.getMessagesController().l4.W0.f() || (z77Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || ov1Var.g4 == 3 || !z77Var5.z() || ae2.p0(ov1Var.e)) ? false : true;
                if (ov1Var.e != null && !z77Var5.N3() && ae2.p0(ov1Var.e) && ae2.A(ov1Var.getCurrentAccount(), ov1Var.e, 24)) {
                    long j = ov1Var.e.linked_monoforum_id;
                    z77Var5.Z0();
                }
                if (!z12 && ov1Var.e == null && ov1Var.h == null && (user = ov1Var.f) != null && !rgc.D(user) && !rgc.B(ov1Var.f) && !rgc.u(ov1Var.f)) {
                    TLRPC.User user2 = ov1Var.f;
                    if (!user2.bot && !rgc.C(user2.id) && (((userFull = ov1Var.t8) == null || !userFull.read_dates_private) && !ov1Var.W7() && z77Var5.O3() && z77Var5.p4() && !z77Var5.Y2() && !z77Var5.n4() && !z77Var5.m4() && !z77Var5.k.media_unread && !z77Var5.E4() && ov1Var.getConnectionsManager().getCurrentTime() - z77Var5.k.date < ov1Var.getMessagesController().l4.Y0.f() && !(z77Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                        z2 = true;
                        TLRPC.User user3 = ov1Var.f;
                        boolean z15 = ((user3 == null && (rgc.B(user3) || rgc.u(ov1Var.f))) || ov1Var.W7() || !z77Var5.X2() || (z77Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                        z3 = z14;
                        hx5 J2 = hx5.J(wm8Var, ov1Var.getResourceProvider(), null, !z12 || z14);
                        if (z3) {
                            an8Var3 = an8Var2;
                            z77Var2 = z77Var5;
                            hx5Var = J2;
                            ov1Var2 = ov1Var;
                            z4 = z13;
                            ul1Var = ul1Var2;
                            if (z2) {
                                hx5Var.r(new d97(an8Var3.getContext(), 0, z77Var2, new rm8(an8Var3, (byte) 1), an8Var3.b), vxe.o(-1, 36));
                                hx5Var.k();
                            } else if (z15) {
                                hx5Var.r(new d97(an8Var3.getContext(), 1, z77Var2, new rm8(an8Var3, (byte) 2), an8Var3.b), vxe.o(-1, 36));
                                hx5Var.k();
                            }
                        } else {
                            j97 j97Var = new j97(an8Var2.getContext(), ov1Var.getCurrentAccount(), z77Var5, ov1Var.e);
                            FrameLayout frameLayout2 = new FrameLayout(an8Var2.getContext());
                            frameLayout2.addView(j97Var, vxe.c(36.0f, -1));
                            hx5 M4 = J2.M();
                            a8 a8Var = new a8(0, an8Var2.b, an8Var2.getContext(), true, false);
                            a8Var.setItemHeight(44);
                            an8 an8Var7 = an8Var2;
                            a8Var.j(ue6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                            z77Var2 = z77Var5;
                            a8Var.getTextView().setPadding(ue6.a0 ? 0 : gl.M(40.0f), 0, ue6.a0 ? gl.M(40.0f) : 0, 0);
                            FrameLayout frameLayout3 = new FrameLayout(an8Var7.getContext());
                            LinearLayout linearLayout = new LinearLayout(an8Var7.getContext());
                            cub.h(etb.G8, atbVar, linearLayout);
                            linearLayout.setOrientation(1);
                            ov1 ov1Var5 = ov1Var;
                            ub9 a2 = j97Var.a();
                            frameLayout3.addView(a8Var);
                            linearLayout.addView(frameLayout3);
                            z4 = z13;
                            linearLayout.addView(new j8(an8Var7.getContext(), atbVar), vxe.o(-1, 8));
                            frameLayout3.setOnClickListener(new um8(J2, (byte) 0));
                            ul1Var = ul1Var2;
                            vm8 vm8Var = new vm8(an8Var7, j97Var, ov1Var5, a2, linearLayout, J2, M4);
                            ov1Var2 = ov1Var5;
                            an8Var3 = an8Var7;
                            hx5Var = J2;
                            j97Var.setOnClickListener(vm8Var);
                            linearLayout.addView(a2, vxe.o(-1, -2));
                            M4.q(linearLayout);
                            hx5Var.q(frameLayout2);
                            hx5Var.k();
                        }
                        size = arrayList7.size();
                        for (i = 0; i < size; i++) {
                            hx5Var.b(((Integer) arrayList7.get(i)).intValue(), (CharSequence) arrayList8.get(i), new j95((Object) an8Var3, (Object) ul1Var, ((Integer) arrayList9.get(i)).intValue(), (byte) 26), false);
                        }
                        hx5Var.W(etb.p1(0.06f, etb.v0(etb.E8, atbVar)));
                        hx5Var.T(wl0Var, izd.k(atbVar), false);
                        hx5Var.b0();
                        ViewGroup viewGroup3 = hx5Var.F;
                        an8Var3.U = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        an8Var3.U.setPivotY(0.0f);
                        wm8Var4.addView(an8Var3.U, vxe.e(-2, -2, 51));
                        viewGroup = an8Var3.U;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new s38(an8Var3, (byte) 11));
                            an8Var3.U.setOnTouchListener(new a7(an8Var3, (byte) 14));
                        }
                        if (z4) {
                            an8Var4 = an8Var3;
                            z5 = true;
                        } else {
                            an8 an8Var8 = an8Var3;
                            ov1 ov1Var6 = ov1Var2;
                            a99 a99Var = new a99((ov1Var2.getUserConfig().e() > ov1Var2.a() ? 1 : (ov1Var2.getUserConfig().e() == ov1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, ov1Var2.getCurrentAccount(), an8Var3.b, an8Var3.getContext(), ov1Var6);
                            a99Var.a = true;
                            a99Var.setPadding(gl.M(4.0f) + (ue6.a0 ? 0 : 24), gl.M(4.0f), gl.M(4.0f) + (ue6.a0 ? 24 : 0), gl.M(22.0f));
                            an8Var4 = an8Var8;
                            z77 z77Var6 = z77Var2;
                            a99Var.setDelegate(new e4d(an8Var4, ov1Var6, z77Var6, a99Var, false, (byte) 12));
                            an8Var4.R = a99Var;
                            wm8Var4.addView(a99Var, vxe.e(-2, (int) ((a99Var.getTopOffset() / gl.p) + 52.0f + 22.0f), 51));
                            TLRPC.ChatFull chatFull2 = ov1Var6.s8;
                            z5 = true;
                            a99Var.m(z77Var6, chatFull2, true);
                            an8Var4.R.setTransitionProgress(1.0f);
                        }
                        an8Var4.e();
                        an8Var4.f0 = new hu1(this, (byte) 0);
                        an8Var4.show();
                        return z5;
                    }
                }
                z2 = false;
                TLRPC.User user32 = ov1Var.f;
                if (user32 == null) {
                }
                z3 = z14;
                hx5 J22 = hx5.J(wm8Var, ov1Var.getResourceProvider(), null, !z12 || z14);
                if (z3) {
                }
                size = arrayList7.size();
                while (i < size) {
                }
                hx5Var.W(etb.p1(0.06f, etb.v0(etb.E8, atbVar)));
                hx5Var.T(wl0Var, izd.k(atbVar), false);
                hx5Var.b0();
                ViewGroup viewGroup32 = hx5Var.F;
                an8Var3.U = viewGroup32;
                viewGroup32.setPivotX(0.0f);
                an8Var3.U.setPivotY(0.0f);
                wm8Var4.addView(an8Var3.U, vxe.e(-2, -2, 51));
                viewGroup = an8Var3.U;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z4) {
                }
                an8Var4.e();
                an8Var4.f0 = new hu1(this, (byte) 0);
                an8Var4.show();
                return z5;
            }
        }
        return false;
    }

    @Override // sc2
    public final void t1(yc2 yc2Var, int i) {
        int i2;
        int i3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        TL_stories.StoryItem storyItem;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.User user;
        String e;
        int i4;
        TLRPC.User user2;
        int i5;
        TLRPC.WebPage webPage;
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        z77 messageObject = yc2Var.getMessageObject();
        File file = null;
        byte b = 1;
        if (i == 19) {
            x01 x01Var = this.a.tc;
            if (x01Var != null) {
                x01Var.a(true);
            }
            this.a.tc = yc2Var.getMessageObject() != null ? new ru1(this, yc2Var, (byte) 2) : null;
            ov1 ov1Var = this.a;
            final x01 x01Var2 = ov1Var.tc;
            final Activity parentActivity = ov1Var.getParentActivity();
            final atb resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            x01Var2.d();
            x01Var2.b = new fn0(atomicBoolean, (byte) 0);
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 instanceof TLRPC.TL_messageMediaGiveawayResults) {
                TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = (TLRPC.TL_messageMediaGiveawayResults) messageMedia3;
                tL_messageMediaGiveaway = new TLRPC.TL_messageMediaGiveaway();
                tL_messageMediaGiveaway.prize_description = tL_messageMediaGiveawayResults.prize_description;
                tL_messageMediaGiveaway.months = tL_messageMediaGiveawayResults.months;
                tL_messageMediaGiveaway.quantity = tL_messageMediaGiveawayResults.winners_count + tL_messageMediaGiveawayResults.unclaimed_count;
                tL_messageMediaGiveaway.only_new_subscribers = tL_messageMediaGiveawayResults.only_new_subscribers;
                tL_messageMediaGiveaway.until_date = tL_messageMediaGiveawayResults.until_date;
                tL_messageMediaGiveaway.stars = tL_messageMediaGiveawayResults.stars;
                tL_messageMediaGiveaway.flags = tL_messageMediaGiveawayResults.flags;
            } else {
                tL_messageMediaGiveaway = (TLRPC.TL_messageMediaGiveaway) messageMedia3;
            }
            final TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway2 = tL_messageMediaGiveaway;
            final String b2 = jn0.b(messageObject);
            TLRPC.Chat M0 = fg7.s1(dgc.t0).M0(Long.valueOf(-messageObject.Z0()));
            final boolean z = M0 != null && ae2.V(M0);
            final long j = messageObject.k.date * 1000;
            zn0.e(messageObject, new vhc(atomicBoolean, x01Var2, z, b2, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) { // from class: gn0
                public final /* synthetic */ AtomicBoolean a;
                public final /* synthetic */ x01 b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ String d;
                public final /* synthetic */ TLRPC.TL_messageMediaGiveaway e;
                public final /* synthetic */ Activity f;
                public final /* synthetic */ atb g;

                {
                    this.e = tL_messageMediaGiveaway2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override // vhc
                public final void a(Object obj) {
                    TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                    if (this.a.get()) {
                        return;
                    }
                    this.b.b();
                    boolean z2 = payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo;
                    boolean z3 = this.c;
                    String str = this.d;
                    TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway3 = this.e;
                    Activity activity = this.f;
                    atb atbVar = this.g;
                    if (z2) {
                        jn0.d(z3, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, atbVar);
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        jn0.e(z3, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, atbVar);
                    }
                }
            }, new ym0(atomicBoolean, x01Var2, (byte) 0));
            return;
        }
        byte b3 = 21;
        if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z2 = r11.a;
            org.telegram.messenger.a.q();
            y01.u(this.a.getParentActivity(), r11.g);
            return;
        }
        if (i == 84) {
            this.a.Ka(yc2Var);
            return;
        }
        if (i == 80) {
            ov1 ov1Var2 = this.a;
            pm pmVar = mn8.H1;
            if (ov1Var2.getParentActivity() != null) {
                ov1Var2.showDialog(new mn8(ov1Var2.getContext(), ov1Var2.getCurrentAccount(), messageObject, ov1Var2.getResourceProvider()));
                return;
            }
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 == null || (webPage = messageMedia4.webpage) == null || webPage.cached_page == null) {
                return;
            }
            g02 g02Var = this.a.c4;
            if (g02Var != null) {
                String str = webPage.url;
                jc4 jc4Var = g02Var.n;
                long uptimeMillis = SystemClock.uptimeMillis();
                if (str == null || !str.equals(jc4Var.a) || uptimeMillis - jc4Var.b >= 1000) {
                    jc4Var.a = str;
                    jc4Var.b = uptimeMillis;
                    g02Var.a(messageObject, "open_iv", null, null, false);
                }
            }
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(messageObject) == null) {
                this.a.createArticleViewer(false).L(messageObject, null, null, null);
                return;
            }
            return;
        }
        byte b4 = 5;
        if (i == 5) {
            long j2 = messageObject.k.media.user_id;
            if (j2 != 0) {
                i5 = ((e) this.a).currentAccount;
                user2 = fg7.s1(i5).X1(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            ov1 ov1Var3 = this.a;
            TLRPC.MessageMedia messageMedia5 = messageObject.k.media;
            String str2 = messageMedia5.phone_number;
            String str3 = messageMedia5.vcard;
            String str4 = messageMedia5.first_name;
            String str5 = messageMedia5.last_name;
            if (user2 != null) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user2.id);
                bundle.putBoolean("show_add_to_contacts", true);
                bundle.putString("vcard", str3);
                bundle.putString("vcard_phone", str2);
                bundle.putString("vcard_first_name", str4);
                bundle.putString("vcard_last_name", str5);
                ov1Var3.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File g1 = gl.g1();
                    g1.mkdirs();
                    file = new File(g1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                ov1Var3.showDialog(new bc8(ov1Var3, null, user2, null, file, pb8.h(str2, false), str4, str5, ov1Var3.Da));
                return;
            } catch (Exception e2) {
                zd4.g(e2, true);
                return;
            }
        }
        if (i == 30) {
            this.a.presentFragment(new ov1(rw6.k(messageObject.k.media.user_id, "user_id")));
            return;
        }
        if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = fg7.s1(i4).X1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.Z1)) {
                    e = messageObject.Z1.toString();
                } else if (TextUtils.isEmpty(user.phone)) {
                    String str6 = z77.n1(messageObject.k).phone_number;
                    e = !TextUtils.isEmpty(str6) ? pb8.f().e(str6) : ue6.M0(2131747546, null);
                } else {
                    e = psb.l(new StringBuilder("+"), user.phone, pb8.f());
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", e);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new fv2(bundle2));
                return;
            }
            return;
        }
        if (i == 23 || i == 24) {
            boolean z3 = i == 24;
            TLRPC.Message message2 = messageObject.k;
            TLRPC.WebPage webPage2 = (message2 == null || (messageMedia = message2.media) == null) ? null : messageMedia.webpage;
            if (webPage2 == null || webPage2.url == null) {
                return;
            }
            Matcher matcher = Pattern.compile("^https?\\:\\/\\/t\\.me\\/add(?:emoji|stickers)\\/(.+)$").matcher(webPage2.url);
            x01 x01Var3 = this.a.tc;
            if (x01Var3 != null) {
                x01Var3.a(true);
            }
            this.a.tc = yc2Var.getMessageObject() != null ? new ru1(this, yc2Var, (byte) 3) : null;
            if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                String group = matcher.group(1);
                i2 = ((e) this.a).currentAccount;
                if (nv6.d0(i2).q0(group) == null) {
                    this.a.tc.d();
                    TLRPC.TL_messages_getStickerSet tL_messages_getStickerSet = new TLRPC.TL_messages_getStickerSet();
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_inputStickerSetShortName.short_name = group;
                    tL_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                    i3 = ((e) this.a).currentAccount;
                    this.a.tc.b = new yd(this, ConnectionsManager.getInstance(i3).sendRequest(tL_messages_getStickerSet, new e91(b, this, z3)), b3);
                    return;
                }
            }
            y01.t(this.a.getParentActivity(), Uri.parse(webPage2.url), true, true, false, this.a.tc, null, false, true, false, false);
            return;
        }
        if (messageObject.q4()) {
            this.a.Y9(messageObject, false, false);
            if (messageObject.T0 != null) {
                x01 x01Var4 = this.a.tc;
                if (x01Var4 != null) {
                    x01Var4.a(true);
                }
                this.a.tc = yc2Var.getMessageObject() != null ? new ru1(this, yc2Var, (byte) 4) : null;
                Activity parentActivity2 = this.a.getParentActivity();
                Uri parse = Uri.parse(messageObject.T0);
                ov1 ov1Var4 = this.a;
                y01.t(parentActivity2, parse, true, false, false, ov1Var4.tc, null, false, ov1Var4.getMessagesController().l4.J2.f, false, false);
                return;
            }
            return;
        }
        TLRPC.WebPage W1 = messageObject.W1();
        if (W1 == null && (message = messageObject.k) != null && (messageMedia2 = message.media) != null) {
            W1 = messageMedia2.webpage;
        }
        TLRPC.WebPage webPage3 = W1;
        if (webPage3 != null) {
            if (webPage3.attributes != null) {
                for (int i6 = 0; i6 < webPage3.attributes.size(); i6++) {
                    if ((webPage3.attributes.get(i6) instanceof TLRPC.TL_webPageAttributeStory) && (storyItem = (tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) webPage3.attributes.get(i6)).storyItem) != null) {
                        storyItem.dialogId = bh3.n(tL_webPageAttributeStory.peer);
                        tL_webPageAttributeStory.storyItem.messageId = messageObject.e1();
                        tL_webPageAttributeStory.storyItem.messageType = 1;
                        this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, mbb.a(this.a.A0));
                        return;
                    }
                }
            }
            if (this.a.ta(webPage3.url, yc2Var, null, messageObject.e1(), 2)) {
                return;
            }
            x01 x01Var5 = this.a.tc;
            if (x01Var5 != null) {
                x01Var5.a(true);
            }
            this.a.tc = yc2Var.getMessageObject() != null ? new ru1(this, yc2Var, b4) : null;
            y01.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.tc, null, false, true, false, false);
        }
    }

    @Override // sc2
    public final void u(yc2 yc2Var, float f, float f2) {
        ov1 ov1Var = this.a;
        ov1Var.Y5(yc2Var, false, false, f, f2, true, false, false);
        ov1Var.A0.getClass();
        ov1Var.Ec(RecyclerView.S(yc2Var));
    }

    @Override // sc2
    public final void u1(yc2 yc2Var, boolean z, boolean z2) {
        f(yc2Var, z, false, z2);
    }

    @Override // sc2
    public final void v0(yc2 yc2Var, long j) {
        Bundle k = rw6.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, yc2Var.getMessageObject(), null)) {
            eVar.presentFragment(new ov1(k));
        }
    }

    @Override // sc2
    public final void w1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            ov1 ov1Var = this.a;
            rw3.D0(ov1Var, z77Var, ov1Var.fb, str2, str3, str4, str, i, i2, -1, ov1Var.X7());
        } catch (Throwable th) {
            zd4.g(th, true);
        }
    }

    @Override // sc2
    public final boolean x0(yc2 yc2Var) {
        int i;
        z77 messageObject;
        TLRPC.Message message;
        if (yc2Var == null) {
            return false;
        }
        ov1 ov1Var = this.a;
        if (ov1Var.getParentActivity() == null) {
            return false;
        }
        i = ((e) ov1Var).currentAccount;
        if (!fg7.s1(i).D4() || (messageObject = yc2Var.getMessageObject()) == null || (message = messageObject.k) == null || message.rich_message == null) {
            return false;
        }
        if (!messageObject.L2 || message.translatedRichMessage == null) {
            return messageObject.u(ov1Var.e);
        }
        return false;
    }

    @Override // sc2
    public final void x1(yc2 yc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        boolean z2 = (z || !y01.j(str, false, false)) ? z : true;
        ov1 ov1Var = this.a;
        g02 g02Var = ov1Var.c4;
        if (g02Var != null) {
            g02Var.b(yc2Var.getMessageObject(), str);
        }
        x01 x01Var = ov1Var.tc;
        if (x01Var != null) {
            x01Var.a(true);
        }
        ov1Var.tc = yc2Var.getMessageObject() == null ? null : new uu1(this, yc2Var);
        if (z2 || y01.g(parse, false, null)) {
            y01.t(ov1Var.getParentActivity(), parse, true, true, false, ov1Var.tc, null, false, true, false, false);
        } else {
            ij.o0(ov1Var, str, true, true, true, !z2, ov1Var.tc, webPage, ov1Var.Da);
        }
    }

    @Override // sc2
    public final void y1(yc2 yc2Var) {
        z77 messageObject = yc2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override // sc2
    public final void z(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        iq5 b;
        String str2;
        boolean isEmpty = TextUtils.isEmpty(str);
        ov1 ov1Var = this.a;
        if (!isEmpty) {
            y01.u(ov1Var.getParentActivity(), "https://" + ov1Var.getMessagesController().N2 + "/nft/" + str);
            return;
        }
        i = ((e) ov1Var).currentAccount;
        bq8 bq8Var = new bq8(ov1Var, i, user, null, null, ov1Var.Da);
        yc2Var.getLocationOnScreen(new int[2]);
        bq8Var.m2 = yc2Var.getNameStatusX();
        bq8Var.n2 = yc2Var.getNameStatusY();
        bq8Var.q2 = yc2Var.getScaleX();
        bq8Var.o2 = yc2Var.getLeft();
        bq8Var.p2 = yc2Var.getTop();
        bq8Var.r2 = yc2Var;
        int f = rgc.f(user);
        if (f < 7) {
            bq8Var.l2 = Integer.valueOf(ov1Var.getThemedColor(etb.r8[f]));
        } else {
            i2 = ((e) ov1Var).currentAccount;
            wf7 wf7Var = fg7.s1(i2).F3;
            vf7 d = wf7Var != null ? wf7Var.d(f) : null;
            bq8Var.l2 = d != null ? Integer.valueOf(d.f()) : null;
        }
        tl tlVar = yc2Var.Da;
        if (tlVar != null && (tlVar.f[0] instanceof vl)) {
            bq8Var.q2 *= 0.95f;
            if (document != null) {
                ne0 ne0Var = new ne0(ov1Var.getParentActivity());
                jlb d2 = rq3.d(document.thumbs, etb.m6, 0.2f, false);
                TLRPC.PhotoSize x = ud4.x(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = iq5.b(document);
                    if (d2 != null) {
                        d2.e = 512;
                        d2.f = 512;
                    }
                    str2 = "160_160_g";
                } else {
                    if (d2 != null && z77.K2(document, false)) {
                        d2.e = 512;
                        d2.f = 512;
                    }
                    b = iq5.b(document);
                    str2 = "160_160";
                }
                iq5 iq5Var = b;
                String str3 = str2;
                ne0Var.setLayerNum(7);
                ne0Var.setRoundRadius(gl.M(4.0f));
                ne0Var.k(iq5Var, str3, iq5.c(x, document), "140_140", d2, document);
                if (z77.B4(document)) {
                    Integer num = bq8Var.l2;
                    ne0Var.setColorFilter(new PorterDuffColorFilter(num != null ? num.intValue() : ov1Var.getThemedColor(etb.v6), PorterDuff.Mode.SRC_IN));
                    bq8Var.t2 = z77.i1(document);
                } else {
                    bq8Var.t2 = z77.i1(document);
                }
                bq8Var.s2 = ne0Var;
                bq8Var.v2 = true;
            }
        }
        ov1Var.showDialog(bq8Var);
    }

    @Override // sc2
    public final boolean z1() {
        ov1 ov1Var = this.a;
        return ov1Var.m1.getKeyboardHeight() + ov1Var.Na >= gl.M(20.0f);
    }
}
