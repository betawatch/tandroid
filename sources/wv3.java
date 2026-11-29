// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wv3 extends FrameLayout {
    public xe0 a;
    public xe0 b;
    public Drawable c;
    public Drawable d;
    public final Drawable e;
    public Paint f;
    public RectF h;
    public final ViewGroup[] n;
    public final /* synthetic */ xv3 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv3(xv3 xv3Var, Context context) {
        super(context);
        this.r = xv3Var;
        this.f = new Paint(1);
        this.h = new RectF();
        this.n = new ViewGroup[2];
        int i = 0;
        setWillNotDraw(false);
        setPadding(0, hm.L(24.0f), 0, hm.L(24.0f));
        LinearLayout j = mk9.j(context, 1);
        addView(j, dve.e(-2, -2, 17));
        dm1 dm1Var = new dm1(context);
        dm1Var.setCustomText(nd6.M0(2131742468, null));
        j.addView(dm1Var, dve.t(-2, -2, 17, 0, 0, 0, 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(R.drawable.widget_bg);
        j.addView(linearLayout, dve.t(-2, -2, 17, 10, 0, 10, 0));
        xv3Var.d = new ImageView(context);
        int i2 = xv3Var.x;
        if (i2 == 0) {
            while (i < 2) {
                this.n[i] = (ViewGroup) xv3Var.getParentActivity().getLayoutInflater().inflate(R.layout.shortcut_widget_item, (ViewGroup) null);
                linearLayout.addView(this.n[i], dve.o(-1, -2));
                i++;
            }
            linearLayout.addView(xv3Var.d, dve.r(op7.u3, op7.p2, 17));
            xv3Var.d.setImageResource(R.drawable.chats_widget_preview);
        } else if (i2 == 1) {
            while (i < 2) {
                this.n[i] = (ViewGroup) xv3Var.getParentActivity().getLayoutInflater().inflate(R.layout.contacts_widget_item, (ViewGroup) null);
                linearLayout.addView(this.n[i], dve.o(op7.p2, -2));
                i++;
            }
            linearLayout.addView(xv3Var.d, dve.r(op7.p2, op7.p2, 17));
            xv3Var.d.setImageResource(R.drawable.contacts_widget_preview);
        }
        a();
        this.e = brb.W0(context, R.drawable.greydivider_bottom, brb.b7);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:118|(1:120)(2:129|(1:131)(9:132|(1:134)(1:136)|135|122|123|124|125|99|100))|121|122|123|124|125|99|100) */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x03b9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x03ba, code lost:
    
        fd4.g(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0263, code lost:
    
        if ((r0 instanceof org.telegram.tgnet.TLRPC.TL_messageActionChannelMigrateFrom) == false) goto L107;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:194:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x018e A[Catch: all -> 0x01f0, TryCatch #0 {all -> 0x01f0, blocks: (B:212:0x013c, B:38:0x0151, B:41:0x0167, B:43:0x0172, B:44:0x0187, B:45:0x01dd, B:200:0x0178, B:202:0x017e, B:203:0x0182, B:204:0x018e, B:206:0x0199, B:207:0x01a7), top: B:211:0x013c }] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x013c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x05b8  */
    /* JADX WARN: Type inference failed for: r0v94, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v25, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v31, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v9, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v23, types: [org.telegram.tgnet.TLRPC$FileLocation] */
    /* JADX WARN: Type inference failed for: r7v49, types: [rc0] */
    /* JADX WARN: Type inference failed for: r7v56, types: [org.telegram.tgnet.TLRPC$FileLocation] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        ViewGroup[] viewGroupArr;
        TLRPC.Dialog dialog;
        int i;
        TLRPC.Chat N0;
        String str;
        TLRPC.FileLocation fileLocation;
        TLRPC.User user;
        Bitmap decodeFile;
        int i2;
        String format;
        rc0 rc0Var;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.FileLocation fileLocation2;
        ViewGroup[] viewGroupArr2;
        TLRPC.Dialog dialog2;
        TLRPC.Chat chat;
        TLRPC.User user2;
        TLRPC.Chat chat2;
        String str2;
        ?? r7;
        Bitmap decodeFile2;
        s67 s67Var;
        TLRPC.Chat N02;
        TLRPC.User user3;
        String str3;
        SpannableStringBuilder valueOf;
        String j;
        char c;
        ?? r13;
        String str4;
        String str5;
        rc0 rc0Var2;
        TLRPC.UserProfilePhoto userProfilePhoto2;
        ?? r72;
        xv3 xv3Var = this.r;
        ArrayList arrayList = xv3Var.e;
        int i3 = xv3Var.x;
        int i4 = 2131745961;
        int i5 = 2131745597;
        int i6 = 8;
        int i7 = 2;
        ?? r15 = 1;
        ViewGroup[] viewGroupArr3 = this.n;
        int i8 = 0;
        ?? r12 = 0;
        if (i3 == 0) {
            int i9 = 0;
            while (i9 < i7) {
                if (arrayList.isEmpty()) {
                    dialog2 = i9 < xv3Var.getMessagesController().F.size() ? (TLRPC.Dialog) xv3Var.getMessagesController().F.get(i9) : r12;
                    viewGroupArr2 = viewGroupArr3;
                } else if (i9 < arrayList.size()) {
                    viewGroupArr2 = viewGroupArr3;
                    TLRPC.Dialog dialog3 = (TLRPC.Dialog) xv3Var.getMessagesController().R.f(((Long) arrayList.get(i9)).longValue());
                    if (dialog3 == null) {
                        dialog3 = new TLRPC.TL_dialog();
                        dialog3.id = ((Long) arrayList.get(i9)).longValue();
                    }
                    dialog2 = dialog3;
                } else {
                    viewGroupArr2 = viewGroupArr3;
                    dialog2 = r12;
                }
                if (dialog2 == null) {
                    viewGroupArr2[i9].setVisibility(i6);
                } else {
                    viewGroupArr2[i9].setVisibility(i8);
                    if (fh3.D(dialog2.id)) {
                        user2 = xv3Var.getMessagesController().Y1(Long.valueOf(dialog2.id));
                        if (user2 != null) {
                            String M0 = nec.D(user2) ? nd6.M0(i5, r12) : nec.B(user2) ? nd6.M0(i4, r12) : nec.z(user2) ? nd6.M0(2131749050, r12) : rw2.m(i8, user2.first_name, user2.last_name);
                            if (nec.B(user2) || nec.D(user2) || (userProfilePhoto2 = user2.photo) == null || (r72 = userProfilePhoto2.photo_small) == 0 || r72.volume_id == 0 || r72.local_id == 0) {
                                str2 = M0;
                                chat = r12;
                                chat2 = chat;
                            } else {
                                chat2 = r72;
                                str2 = M0;
                                chat = r12;
                            }
                            ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_text)).setText(str2);
                            if (chat2 == null) {
                                try {
                                    xv3Var.getFileLoader().getClass();
                                    decodeFile2 = BitmapFactory.decodeFile(ad4.J(chat2, r12, r15, r15).toString());
                                } catch (Throwable th) {
                                    fd4.g(th, r15);
                                }
                            } else {
                                decodeFile2 = r12;
                            }
                            int L = hm.L(48.0f);
                            Bitmap createBitmap = Bitmap.createBitmap(L, L, Bitmap.Config.ARGB_8888);
                            createBitmap.eraseColor(i8);
                            Canvas canvas = new Canvas(createBitmap);
                            if (decodeFile2 != null) {
                                if (user2 != null) {
                                    ?? rc0Var3 = new rc0(i8, user2);
                                    if (nec.B(user2)) {
                                        rc0Var3.f(12);
                                        rc0Var2 = rc0Var3;
                                    } else {
                                        rc0Var2 = rc0Var3;
                                        if (nec.D(user2)) {
                                            rc0Var3.f(r15);
                                            rc0Var2 = rc0Var3;
                                        }
                                    }
                                } else {
                                    rc0Var2 = new rc0(chat);
                                }
                                rc0Var2.setBounds(i8, i8, L, L);
                                rc0Var2.draw(canvas);
                            } else {
                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                BitmapShader bitmapShader = new BitmapShader(decodeFile2, tileMode, tileMode);
                                if (this.f == null) {
                                    this.f = new Paint((int) r15);
                                    this.h = new RectF();
                                }
                                float width = L / decodeFile2.getWidth();
                                canvas.save();
                                canvas.scale(width, width);
                                this.f.setShader(bitmapShader);
                                this.h.set(0.0f, 0.0f, decodeFile2.getWidth(), decodeFile2.getHeight());
                                canvas.drawRoundRect(this.h, decodeFile2.getWidth(), decodeFile2.getHeight(), this.f);
                                canvas.restore();
                            }
                            canvas.setBitmap(null);
                            ((ImageView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_avatar)).setImageBitmap(createBitmap);
                            ArrayList arrayList2 = (ArrayList) xv3Var.getMessagesController().S.f(dialog2.id);
                            s67Var = (arrayList2 != null || arrayList2.size() <= 0) ? null : (s67) arrayList2.get(0);
                            if (s67Var == null) {
                                long Z0 = s67Var.Z0();
                                if (Z0 > 0) {
                                    user3 = xv3Var.getMessagesController().Y1(Long.valueOf(Z0));
                                    N02 = null;
                                } else {
                                    N02 = xv3Var.getMessagesController().N0(Long.valueOf(-Z0));
                                    user3 = null;
                                }
                                int color = getContext().getResources().getColor(R.color.widget_text);
                                if (s67Var.k instanceof TLRPC.TL_messageService) {
                                    if (de2.T(chat)) {
                                        TLRPC.MessageAction messageAction = s67Var.k.action;
                                        str5 = "";
                                        if (!(messageAction instanceof TLRPC.TL_messageActionHistoryClear)) {
                                            str5 = "";
                                        }
                                        color = getContext().getResources().getColor(R.color.widget_action_text);
                                        str4 = str5;
                                    }
                                    str5 = s67Var.v;
                                    color = getContext().getResources().getColor(R.color.widget_action_text);
                                    str4 = str5;
                                } else if (chat == null || chat.id <= 0 || N02 != null || (de2.T(chat) && !de2.n0(chat))) {
                                    TLRPC.Message message = s67Var.k;
                                    TLRPC.MessageMedia messageMedia = message.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && (messageMedia.photo instanceof TLRPC.TL_photoEmpty) && messageMedia.ttl_seconds != 0) {
                                        str4 = nd6.M0(2131753908, null);
                                    } else if ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && (messageMedia.document instanceof TLRPC.TL_documentEmpty) && messageMedia.ttl_seconds != 0) {
                                        str4 = nd6.M0(2131753893, null);
                                    } else if (s67Var.z != null) {
                                        str4 = (s67.K4(message) ? "📹 " : s67.Q4(s67Var.k) ? "🎤 " : s67Var.I3() ? "🎧 " : s67.R3(s67Var.k) ? "🖼 " : "📎 ") + ((Object) s67Var.z);
                                    } else {
                                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                            str3 = "📊 " + ((TLRPC.TL_messageMediaPoll) messageMedia).poll.question.text;
                                        } else if (messageMedia instanceof TLRPC.TL_messageMediaGame) {
                                            str3 = "🎮 " + s67Var.k.media.game.title;
                                        } else if (s67Var.D == 14) {
                                            str3 = te4.q("🎧 ", s67Var.w1(true), " - ", s67Var.y1(true));
                                        } else {
                                            ?? r0 = s67Var.v;
                                            hm.v1(r0, s67Var.a2, null);
                                            str3 = r0;
                                        }
                                        String str6 = str3;
                                        str4 = str6;
                                        if (s67Var.k.media != null) {
                                            str4 = str6;
                                            if (!s67Var.F3()) {
                                                color = getContext().getResources().getColor(R.color.widget_action_text);
                                                str4 = str6;
                                            }
                                        }
                                    }
                                } else {
                                    String M02 = s67Var.O3() ? nd6.M0(2131750432, null) : user3 != null ? nec.k(user3, r15).replace("\n", "") : "DELETED";
                                    CharSequence charSequence = s67Var.z;
                                    boolean z = r15;
                                    try {
                                        if (charSequence != null) {
                                            String charSequence2 = charSequence.toString();
                                            if (charSequence2.length() > 150) {
                                                charSequence2 = charSequence2.substring(0, op7.f2);
                                            }
                                            Object[] objArr = new Object[2];
                                            objArr[0] = (s67.K4(s67Var.k) ? "📹 " : s67.Q4(s67Var.k) ? "🎤 " : s67Var.I3() ? "🎧 " : s67.R3(s67Var.k) ? "🖼 " : "📎 ") + charSequence2.replace('\n', ' ');
                                            objArr[z ? 1 : 0] = M02;
                                            valueOf = SpannableStringBuilder.valueOf(String.format("%2$s: \u2068%1$s\u2069", objArr));
                                        } else if (s67Var.k.media == null || s67Var.F3()) {
                                            String str7 = s67Var.k.message;
                                            if (str7 != null) {
                                                if (str7.length() > 150) {
                                                    str7 = str7.substring(0, op7.f2);
                                                }
                                                valueOf = SpannableStringBuilder.valueOf(String.format("%2$s: \u2068%1$s\u2069", str7.replace('\n', ' ').trim(), M02));
                                            } else {
                                                valueOf = SpannableStringBuilder.valueOf("");
                                            }
                                        } else {
                                            color = getContext().getResources().getColor(R.color.widget_action_text);
                                            TLRPC.MessageMedia messageMedia2 = s67Var.k.media;
                                            if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                                j = te4.y("📊 \u2068", ((TLRPC.TL_messageMediaPoll) messageMedia2).poll.question.text, "\u2069");
                                            } else if (messageMedia2 instanceof TLRPC.TL_messageMediaGame) {
                                                j = te4.y("🎮 \u2068", messageMedia2.game.title, "\u2069");
                                            } else {
                                                j = s67Var.D == 14 ? b10.j("🎧 \u2068", s67Var.w1(z), " - ", s67Var.y1(z), "\u2069") : s67Var.v.toString();
                                                c = ' ';
                                                Object[] objArr2 = new Object[2];
                                                objArr2[0] = j.replace('\n', c);
                                                objArr2[z ? 1 : 0] = M02;
                                                SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(String.format("%2$s: \u2068%1$s\u2069", objArr2));
                                                valueOf2.setSpan(new kp4(brb.o9, null), M02.length() + 2, valueOf2.length(), 33);
                                                r13 = valueOf2;
                                                r13.setSpan(new kp4(brb.k9, null), 0, M02.length() + 1, 33);
                                                str4 = r13;
                                            }
                                            c = ' ';
                                            Object[] objArr22 = new Object[2];
                                            objArr22[0] = j.replace('\n', c);
                                            objArr22[z ? 1 : 0] = M02;
                                            SpannableStringBuilder valueOf22 = SpannableStringBuilder.valueOf(String.format("%2$s: \u2068%1$s\u2069", objArr22));
                                            valueOf22.setSpan(new kp4(brb.o9, null), M02.length() + 2, valueOf22.length(), 33);
                                            r13 = valueOf22;
                                            r13.setSpan(new kp4(brb.k9, null), 0, M02.length() + 1, 33);
                                            str4 = r13;
                                        }
                                        r13.setSpan(new kp4(brb.k9, null), 0, M02.length() + 1, 33);
                                        str4 = r13;
                                    } catch (Exception e) {
                                        fd4.g(e, true);
                                        str4 = r13;
                                    }
                                    r13 = valueOf;
                                }
                                ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_time)).setText(nd6.e1(s67Var.k.date));
                                ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_message)).setText(str4.toString());
                                ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_message)).setTextColor(color);
                            } else {
                                if (dialog2.last_message_date != 0) {
                                    ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_time)).setText(nd6.e1(dialog2.last_message_date));
                                } else {
                                    ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_time)).setText("");
                                }
                                ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_message)).setText("");
                            }
                            if (dialog2.unread_count <= 0) {
                                ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_badge)).setText(String.format("%d", Integer.valueOf(dialog2.unread_count)));
                                viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_badge).setVisibility(0);
                                if (xv3Var.getMessagesController().q2(dialog2.id, 0L, null)) {
                                    viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_badge).setBackgroundResource(R.drawable.widget_counter_muted);
                                } else {
                                    viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_badge).setBackgroundResource(R.drawable.widget_counter);
                                }
                            } else {
                                viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_badge).setVisibility(8);
                            }
                        } else {
                            chat = r12;
                            chat2 = chat;
                            str2 = "";
                            ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_text)).setText(str2);
                            if (chat2 == null) {
                            }
                            int L2 = hm.L(48.0f);
                            Bitmap createBitmap2 = Bitmap.createBitmap(L2, L2, Bitmap.Config.ARGB_8888);
                            createBitmap2.eraseColor(i8);
                            Canvas canvas2 = new Canvas(createBitmap2);
                            if (decodeFile2 != null) {
                            }
                            canvas2.setBitmap(null);
                            ((ImageView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_avatar)).setImageBitmap(createBitmap2);
                            ArrayList arrayList22 = (ArrayList) xv3Var.getMessagesController().S.f(dialog2.id);
                            if (arrayList22 != null) {
                            }
                            if (s67Var == null) {
                            }
                            if (dialog2.unread_count <= 0) {
                            }
                        }
                    } else {
                        TLRPC.Chat N03 = xv3Var.getMessagesController().N0(Long.valueOf(-dialog2.id));
                        if (N03 != null) {
                            String str8 = N03.title;
                            TLRPC.ChatPhoto chatPhoto = N03.photo;
                            if (chatPhoto == null || (r7 = chatPhoto.photo_small) == 0 || r7.volume_id == 0 || r7.local_id == 0) {
                                str2 = str8;
                                chat2 = r12;
                                chat = N03;
                                user2 = chat2;
                            } else {
                                chat2 = r7;
                                str2 = str8;
                                chat = N03;
                                user2 = r12;
                            }
                            ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_text)).setText(str2);
                            if (chat2 == null) {
                            }
                            int L22 = hm.L(48.0f);
                            Bitmap createBitmap22 = Bitmap.createBitmap(L22, L22, Bitmap.Config.ARGB_8888);
                            createBitmap22.eraseColor(i8);
                            Canvas canvas22 = new Canvas(createBitmap22);
                            if (decodeFile2 != null) {
                            }
                            canvas22.setBitmap(null);
                            ((ImageView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_avatar)).setImageBitmap(createBitmap22);
                            ArrayList arrayList222 = (ArrayList) xv3Var.getMessagesController().S.f(dialog2.id);
                            if (arrayList222 != null) {
                            }
                            if (s67Var == null) {
                            }
                            if (dialog2.unread_count <= 0) {
                            }
                        } else {
                            chat = N03;
                            user2 = r12;
                            chat2 = user2;
                            str2 = "";
                            ((TextView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_text)).setText(str2);
                            if (chat2 == null) {
                            }
                            int L222 = hm.L(48.0f);
                            Bitmap createBitmap222 = Bitmap.createBitmap(L222, L222, Bitmap.Config.ARGB_8888);
                            createBitmap222.eraseColor(i8);
                            Canvas canvas222 = new Canvas(createBitmap222);
                            if (decodeFile2 != null) {
                            }
                            canvas222.setBitmap(null);
                            ((ImageView) viewGroupArr2[i9].findViewById(R.id.shortcut_widget_item_avatar)).setImageBitmap(createBitmap222);
                            ArrayList arrayList2222 = (ArrayList) xv3Var.getMessagesController().S.f(dialog2.id);
                            if (arrayList2222 != null) {
                            }
                            if (s67Var == null) {
                            }
                            if (dialog2.unread_count <= 0) {
                            }
                        }
                    }
                }
                i9++;
                viewGroupArr3 = viewGroupArr2;
                i4 = 2131745961;
                i5 = 2131745597;
                i8 = 0;
                r12 = 0;
                i6 = 8;
                i7 = 2;
                r15 = 1;
            }
            viewGroupArr = viewGroupArr3;
            viewGroupArr[i8].findViewById(R.id.shortcut_widget_item_divider).setVisibility(viewGroupArr[1].getVisibility());
            viewGroupArr[1].findViewById(R.id.shortcut_widget_item_divider).setVisibility(8);
        } else {
            viewGroupArr = viewGroupArr3;
            if (i3 == 1) {
                int i10 = 0;
                while (true) {
                    if (i10 >= 2) {
                        break;
                    }
                    int i11 = 0;
                    for (int i12 = 2; i11 < i12; i12 = 2) {
                        int i13 = (i10 << 1) + i11;
                        if (arrayList.isEmpty()) {
                            if (i13 < xv3Var.getMediaDataController().j1.size()) {
                                long j2 = ((TLRPC.TL_topPeer) xv3Var.getMediaDataController().j1.get(i13)).peer.user_id;
                                TLRPC.Dialog dialog4 = (TLRPC.Dialog) xv3Var.getMessagesController().R.f(j2);
                                if (dialog4 == null) {
                                    dialog4 = new TLRPC.TL_dialog();
                                    dialog4.id = j2;
                                }
                                dialog = dialog4;
                            }
                            dialog = null;
                        } else {
                            if (i13 < arrayList.size()) {
                                dialog = (TLRPC.Dialog) xv3Var.getMessagesController().R.f(((Long) arrayList.get(i13)).longValue());
                                if (dialog == null) {
                                    dialog = new TLRPC.TL_dialog();
                                    dialog.id = ((Long) arrayList.get(i13)).longValue();
                                }
                            }
                            dialog = null;
                        }
                        int i14 = R.id.contacts_widget_item2;
                        if (dialog == null) {
                            ViewGroup viewGroup = viewGroupArr[i10];
                            if (i11 == 0) {
                                i14 = R.id.contacts_widget_item1;
                            }
                            viewGroup.findViewById(i14).setVisibility(4);
                            if (i13 == 0 || i13 == 2) {
                                viewGroupArr[i10].setVisibility(8);
                            }
                            i = i10;
                        } else {
                            ViewGroup viewGroup2 = viewGroupArr[i10];
                            if (i11 == 0) {
                                i14 = R.id.contacts_widget_item1;
                            }
                            viewGroup2.findViewById(i14).setVisibility(0);
                            if (i13 == 0 || i13 == 2) {
                                viewGroupArr[i10].setVisibility(0);
                            }
                            if (fh3.D(dialog.id)) {
                                TLRPC.User Y1 = xv3Var.getMessagesController().Y1(Long.valueOf(dialog.id));
                                str = nec.D(Y1) ? nd6.M0(2131745597, null) : nec.B(Y1) ? nd6.M0(2131745961, null) : nec.z(Y1) ? nd6.M0(2131749050, null) : nec.k(Y1, true);
                                if (nec.B(Y1) || nec.D(Y1) || Y1 == null || (userProfilePhoto = Y1.photo) == null || (fileLocation2 = userProfilePhoto.photo_small) == null) {
                                    i = i10;
                                } else {
                                    i = i10;
                                    if (fileLocation2.volume_id != 0 && fileLocation2.local_id != 0) {
                                        user = Y1;
                                        fileLocation = fileLocation2;
                                        N0 = null;
                                    }
                                }
                                user = Y1;
                                N0 = null;
                                fileLocation = null;
                            } else {
                                i = i10;
                                N0 = xv3Var.getMessagesController().N0(Long.valueOf(-dialog.id));
                                str = N0.title;
                                TLRPC.ChatPhoto chatPhoto2 = N0.photo;
                                if (chatPhoto2 == null || (fileLocation = chatPhoto2.photo_small) == null || fileLocation.volume_id == 0 || fileLocation.local_id == 0) {
                                    fileLocation = null;
                                }
                                user = null;
                            }
                            ((TextView) viewGroupArr[i].findViewById(i11 == 0 ? R.id.contacts_widget_item_text1 : R.id.contacts_widget_item_text2)).setText(str);
                            if (fileLocation != null) {
                                try {
                                    xv3Var.getFileLoader().getClass();
                                    decodeFile = BitmapFactory.decodeFile(ad4.J(fileLocation, null, true, true).toString());
                                } catch (Throwable th2) {
                                    i2 = 1;
                                    fd4.g(th2, true);
                                }
                            } else {
                                decodeFile = null;
                            }
                            int L3 = hm.L(48.0f);
                            Bitmap createBitmap3 = Bitmap.createBitmap(L3, L3, Bitmap.Config.ARGB_8888);
                            createBitmap3.eraseColor(0);
                            Canvas canvas3 = new Canvas(createBitmap3);
                            if (decodeFile == null) {
                                if (user != null) {
                                    rc0Var = new rc0(0, user);
                                    if (nec.B(user)) {
                                        rc0Var.f(12);
                                    } else if (nec.D(user)) {
                                        rc0Var.f(1);
                                    }
                                } else {
                                    rc0Var = new rc0(N0);
                                }
                                rc0Var.setBounds(0, 0, L3, L3);
                                rc0Var.draw(canvas3);
                            } else {
                                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                                BitmapShader bitmapShader2 = new BitmapShader(decodeFile, tileMode2, tileMode2);
                                float width2 = L3 / decodeFile.getWidth();
                                canvas3.save();
                                canvas3.scale(width2, width2);
                                this.f.setShader(bitmapShader2);
                                this.h.set(0.0f, 0.0f, decodeFile.getWidth(), decodeFile.getHeight());
                                canvas3.drawRoundRect(this.h, decodeFile.getWidth(), decodeFile.getHeight(), this.f);
                                canvas3.restore();
                            }
                            canvas3.setBitmap(null);
                            ((ImageView) viewGroupArr[i].findViewById(i11 == 0 ? R.id.contacts_widget_item_avatar1 : R.id.contacts_widget_item_avatar2)).setImageBitmap(createBitmap3);
                            i2 = 1;
                            int i15 = dialog.unread_count;
                            int i16 = R.id.contacts_widget_item_badge_bg2;
                            if (i15 > 0) {
                                if (i15 > 99) {
                                    Object[] objArr3 = new Object[i2];
                                    objArr3[0] = 99;
                                    format = String.format("%d+", objArr3);
                                } else {
                                    Object[] objArr4 = new Object[i2];
                                    objArr4[0] = Integer.valueOf(i15);
                                    format = String.format("%d", objArr4);
                                }
                                ((TextView) viewGroupArr[i].findViewById(i11 == 0 ? R.id.contacts_widget_item_badge1 : R.id.contacts_widget_item_badge2)).setText(format);
                                ViewGroup viewGroup3 = viewGroupArr[i];
                                if (i11 == 0) {
                                    i16 = R.id.contacts_widget_item_badge_bg1;
                                }
                                viewGroup3.findViewById(i16).setVisibility(0);
                            } else {
                                ViewGroup viewGroup4 = viewGroupArr[i];
                                if (i11 == 0) {
                                    i16 = R.id.contacts_widget_item_badge_bg1;
                                }
                                viewGroup4.findViewById(i16).setVisibility(8);
                            }
                        }
                        i11++;
                        i10 = i;
                    }
                    i10++;
                }
            }
        }
        int visibility = viewGroupArr[0].getVisibility();
        ImageView imageView = xv3Var.d;
        if (visibility == 0) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xe0 xe0Var = this.a;
        if (xe0Var != null) {
            xe0Var.dispose();
            this.a = null;
        }
        xe0 xe0Var2 = this.b;
        if (xe0Var2 != null) {
            xe0Var2.dispose();
            this.b = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0101  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        qm5 qm5Var;
        xe0 xe0Var;
        qm5 qm5Var2;
        Drawable s0 = brb.s0();
        if (s0 != this.c && s0 != null) {
            if (brb.f1()) {
                this.d = this.c;
                this.b = this.a;
            } else {
                xe0 xe0Var2 = this.a;
                if (xe0Var2 != null) {
                    xe0Var2.dispose();
                    this.a = null;
                }
            }
            this.c = s0;
        }
        xv3 xv3Var = this.r;
        qm5Var = ((e) xv3Var).parentLayout;
        float themeAnimationValue = qm5Var.getThemeAnimationValue();
        int i = 0;
        while (i < 2) {
            Drawable drawable = i == 0 ? this.d : this.c;
            if (drawable != null) {
                if (i == 1 && this.d != null) {
                    qm5Var2 = ((e) xv3Var).parentLayout;
                    if (qm5Var2 != null) {
                        drawable.setAlpha((int) (255.0f * themeAnimationValue));
                        if (!(drawable instanceof ColorDrawable) || (drawable instanceof GradientDrawable) || (drawable instanceof lj7)) {
                            drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                            if (drawable instanceof ye0) {
                                drawable.draw(canvas);
                            } else {
                                this.a = ((ye0) drawable).b(canvas, this);
                            }
                        } else if (drawable instanceof BitmapDrawable) {
                            if (((BitmapDrawable) drawable).getTileModeX() == Shader.TileMode.REPEAT) {
                                canvas.save();
                                float f = 2.0f / hm.p;
                                canvas.scale(f, f);
                                drawable.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
                            } else {
                                int measuredHeight = getMeasuredHeight();
                                float max = Math.max(getMeasuredWidth() / drawable.getIntrinsicWidth(), measuredHeight / drawable.getIntrinsicHeight());
                                int ceil = (int) Math.ceil(drawable.getIntrinsicWidth() * max);
                                int ceil2 = (int) Math.ceil(drawable.getIntrinsicHeight() * max);
                                int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                                int i2 = (measuredHeight - ceil2) / 2;
                                canvas.save();
                                canvas.clipRect(0, 0, ceil, getMeasuredHeight());
                                drawable.setBounds(measuredWidth, i2, ceil + measuredWidth, ceil2 + i2);
                            }
                            drawable.draw(canvas);
                            canvas.restore();
                        }
                        if (i == 0 && this.d != null && themeAnimationValue >= 1.0f) {
                            xe0Var = this.b;
                            if (xe0Var != null) {
                                xe0Var.dispose();
                                this.b = null;
                            }
                            this.d = null;
                            invalidate();
                        }
                    }
                }
                drawable.setAlpha(op7.d4);
                if (drawable instanceof ColorDrawable) {
                }
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                if (drawable instanceof ye0) {
                }
                if (i == 0) {
                    xe0Var = this.b;
                    if (xe0Var != null) {
                    }
                    this.d = null;
                    invalidate();
                }
            }
            i++;
        }
        int measuredWidth2 = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        Drawable drawable2 = this.e;
        drawable2.setBounds(0, 0, measuredWidth2, measuredHeight2);
        drawable2.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(264.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSetPressed(boolean z) {
    }
}
