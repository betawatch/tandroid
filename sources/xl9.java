// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xl9 extends LinearLayout {
    public static final /* synthetic */ int c = 0;
    public TLRPC.RequestPeerType a;
    public ArrayList b;

    public final void a(Boolean bool, int i, int i2) {
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            ArrayList arrayList = this.b;
            if (booleanValue) {
                arrayList.add(yl9.a(nm.X2(fj6.M0(i, null))));
            } else {
                arrayList.add(yl9.a(nm.X2(fj6.M0(i2, null))));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r13v1, types: [boolean] */
    public void set(TLRPC.RequestPeerType requestPeerType) {
        ArrayList arrayList = this.b;
        if (this.a != requestPeerType) {
            this.a = requestPeerType;
            removeAllViews();
            arrayList.clear();
            if (requestPeerType instanceof TLRPC.TL_requestPeerTypeUser) {
                a(((TLRPC.TL_requestPeerTypeUser) requestPeerType).premium, 2131746871, 2131746872);
            } else {
                boolean z = requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast;
                if (z) {
                    a(requestPeerType.has_username, 2131746879, 2131746880);
                    Boolean bool = requestPeerType.bot_participant;
                    if (bool != null && bool.booleanValue()) {
                        arrayList.add(yl9.a(nm.X2(fj6.M0(2131746882, null))));
                    }
                    Boolean bool2 = requestPeerType.creator;
                    if (bool2 != null && bool2.booleanValue()) {
                        arrayList.add(yl9.a(nm.X2(fj6.M0(2131746881, null))));
                    }
                } else {
                    a(requestPeerType.has_username, 2131746873, 2131746874);
                    a(requestPeerType.forum, 2131746877, 2131746878);
                    Boolean bool3 = requestPeerType.bot_participant;
                    if (bool3 != null && bool3.booleanValue()) {
                        arrayList.add(yl9.a(nm.X2(fj6.M0(2131746876, null))));
                    }
                    Boolean bool4 = requestPeerType.creator;
                    if (bool4 != null && bool4.booleanValue()) {
                        arrayList.add(yl9.a(nm.X2(fj6.M0(2131746875, null))));
                    }
                }
                Boolean bool5 = requestPeerType.creator;
                if (bool5 == null || !bool5.booleanValue()) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights = requestPeerType.user_admin_rights;
                    SpannableStringBuilder X2 = nm.X2(fj6.M0(2131746869, null));
                    SpannableStringBuilder X22 = nm.X2(fj6.M0(2131746870, null));
                    if (tL_chatAdminRights != null) {
                        ArrayList arrayList2 = new ArrayList();
                        if (tL_chatAdminRights.change_info) {
                            y69.n(1, z ? fj6.M0(2131751247, null) : fj6.M0(2131751246, null), arrayList2);
                        }
                        if (tL_chatAdminRights.post_messages && z) {
                            y69.n(1, fj6.M0(2131751235, null), arrayList2);
                        }
                        if (tL_chatAdminRights.edit_messages && z) {
                            y69.n(1, fj6.M0(2131751242, null), arrayList2);
                        }
                        if (tL_chatAdminRights.delete_messages) {
                            y69.n(1, fj6.M0(z ? 2131751244 : 2131751239, null), arrayList2);
                        }
                        if (tL_chatAdminRights.ban_users && !z) {
                            y69.n(1, fj6.M0(2131751251, null), arrayList2);
                        }
                        if (tL_chatAdminRights.invite_users) {
                            y69.n(1, fj6.M0(2131751253, null), arrayList2);
                        }
                        if (tL_chatAdminRights.pin_messages && !z) {
                            y69.n(1, fj6.M0(2131751236, null), arrayList2);
                        }
                        if (tL_chatAdminRights.add_admins) {
                            y69.n(1, fj6.M0(2131751254, null), arrayList2);
                        }
                        if (tL_chatAdminRights.anonymous && !z) {
                            y69.n(1, fj6.M0(2131751226, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_call) {
                            y69.n(1, fj6.M0(2131744321, null), arrayList2);
                        }
                        if (tL_chatAdminRights.manage_topics && !z) {
                            y69.n(1, fj6.M0(2131748298, null), arrayList2);
                        }
                        if (arrayList2.size() == 1) {
                            arrayList.add(yl9.a(TextUtils.concat(X22, " ", ((yl9) arrayList2.get(0)).b)));
                        } else if (!arrayList2.isEmpty()) {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(X2);
                            valueOf.append((CharSequence) " ");
                            for (int i = 0; i < arrayList2.size(); i++) {
                                if (i > 0) {
                                    valueOf.append((CharSequence) ", ");
                                }
                                valueOf.append((CharSequence) ((yl9) arrayList2.get(i)).b.toString().toLowerCase());
                            }
                            valueOf.append((CharSequence) ".");
                            arrayList.add(yl9.a(valueOf));
                        }
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            bm5 bm5Var = new bm5(getContext(), 20);
            bm5Var.setText(fj6.M0(2131746868, null));
            int i2 = yle.X5;
            ane.h(i2, null, bm5Var);
            addView(bm5Var, euh.o(-1, -2));
            View to4Var = new to4(getContext(), 9, (byte) 1);
            to4Var.setBackground(null);
            ane.h(i2, null, to4Var);
            addView(to4Var, euh.o(-1, -2));
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                yl9 yl9Var = (yl9) obj;
                Context context = getContext();
                t1 t1Var = new t1((byte) 11, context, false);
                ane.h(yle.X5, null, t1Var);
                t1Var.setOrientation(0);
                ImageView imageView = new ImageView(context);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(yl9Var.a <= 0 ? R.drawable.list_check : R.drawable.list_circle);
                ane.s(imageView, yle.F6, null, PorterDuff.Mode.MULTIPLY);
                t1Var.addView(imageView, euh.q(20, 20, 0.0f, 51, ((yl9Var.a ? 1 : 0) << 4) + 17, -1, 0, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                ane.X(textView, yle.t6, null);
                textView.setSingleLine(false);
                textView.setText(yl9Var.b);
                t1Var.addView(textView, euh.t(-1, -2, 1, 6, 4, 24, 4));
                addView(t1Var, euh.o(-1, -2));
            }
            int i4 = yle.X5;
            View to4Var2 = new to4(getContext(), 12, (byte) 1);
            to4Var2.setBackground(null);
            ane.h(i4, null, to4Var2);
            addView(to4Var2, euh.o(-1, -2));
            Drawable Y0 = yle.Y0(getContext(), R.drawable.greydivider_bottom, yle.V6);
            View to4Var3 = new to4(getContext(), 12, (byte) 1);
            to4Var3.setBackground(Y0);
            addView(to4Var3, euh.o(-1, -2));
        }
    }
}
