// default package

import android.graphics.RectF;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w0(int i, z77 z77Var) {
        this.a = (byte) 17;
        this.b = i;
        this.c = z77Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        byte b = this.a;
        byte b2 = 2;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((vhc) obj).a(Integer.valueOf(i2));
                break;
            case 1:
                ((m) obj).a(Integer.valueOf(i2));
                break;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z = !zArr[i2];
                zArr[i2] = z;
                ((vh2) view).c(z, true);
                break;
            case 3:
                ((ov1) obj).l8(i2);
                break;
            case 4:
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                j22 j22Var = ((ChatAttachAlertPhotoLayout) obj).d;
                j22Var.g2.getActionBarMenuOnItemClick().b(i2);
                j22Var.h2.w(true);
                break;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i2);
                break;
            case 6:
                o44 o44Var = (o44) obj;
                if (o44Var.n != null && i2 != o44Var.s) {
                    hdc hdcVar = o44Var.r;
                    if (hdcVar != null) {
                        hdcVar.A = i2;
                    }
                    o44Var.b(i2, true);
                    o44Var.n.a(Integer.valueOf(i2));
                    break;
                }
                break;
            case 7:
                ((za4) obj).c.a(Integer.valueOf(i2));
                break;
            case 8:
                ((fb5) obj).h1.x(i2, true);
                break;
            case 9:
                fb5 fb5Var = (fb5) ((ge5) obj).d;
                fb5Var.z0(i2);
                fb5Var.dismiss();
                break;
            case 10:
                lm6 lm6Var = (lm6) obj;
                if (!lm6Var.c.q() && !lm6Var.c.I) {
                    int n0 = lm6Var.n0(i2);
                    if (lm6Var.c.getCurrentPosition() == n0) {
                        Object c0 = lm6Var.c0();
                        if (c0 instanceof km6) {
                            ((km6) c0).u();
                            break;
                        }
                    } else {
                        lm6Var.u0(n0, true);
                        lm6Var.c.E(n0);
                        break;
                    }
                }
                break;
            case 11:
                ((jp6) obj).S.f1(i2 + 8);
                break;
            case 12:
                rfb rfbVar = (rfb) obj;
                boolean contains = rfbVar.e.contains(Integer.valueOf(i2));
                ArrayList arrayList = rfbVar.e;
                if (!contains) {
                    arrayList.add(Integer.valueOf(i2));
                } else if (arrayList.size() > 1) {
                    rfbVar.e.remove(Integer.valueOf(i2));
                }
                gl.e0(rfbVar.b, new vl7(rfbVar, r7));
                break;
            case 13:
                ((hq7) obj).U0(i2);
                break;
            case 14:
                gz7 gz7Var = (gz7) obj;
                if (gz7Var.e.getAdapter() instanceof q24) {
                    w34 w34Var = ((q24) gz7Var.e.getAdapter()).c;
                    if ((i2 != 1 && i2 != 2) || !w34Var.x1) {
                        if (i2 == 0 && w34Var.w1) {
                            w34Var.P(true, true, false);
                            break;
                        }
                    } else {
                        w34Var.P(true, false, i2 == 1);
                        break;
                    }
                }
                gz7Var.e.x(i2, false);
                break;
            case 15:
                gc8 gc8Var = (gc8) obj;
                m8 m8Var = gc8Var.L;
                if (m8Var != null && m8Var.isShowing()) {
                    gc8Var.L.d(true);
                }
                if (i2 == 0) {
                    ij.J(gc8Var.getParentActivity(), gc8Var.I.a(), new cc8(gc8Var, (byte) 4));
                    break;
                } else {
                    gc8Var.a0(gc8Var.b, gc8Var.c, true, 0);
                    gc8Var.finishFragment();
                    break;
                }
                break;
            case 16:
                ud8 ud8Var = (ud8) obj;
                m8 m8Var2 = ud8Var.n0;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    ud8Var.n0.d(true);
                }
                if (i2 == 0) {
                    ij.J(ud8Var.getParentActivity(), ud8Var.V.a(), new nd8(ud8Var, b2));
                    break;
                } else {
                    ud8Var.j0(0, true);
                    break;
                }
                break;
            case 17:
                z77 z77Var = (z77) obj;
                int i3 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    gl.d3(new bb7((Object) oca.B(i2), z77.B0(z77Var.k), z77Var.e1(), (Object) keyboardButtonProto.getData(), (byte) 17));
                    break;
                }
                break;
            case 18:
                ((ss8) obj).b.x(i2, true);
                break;
            case 19:
                ppc ppcVar = (ppc) obj;
                if (ppcVar.V == null && view.getAlpha() != 0.0f) {
                    ppcVar.c(i2, true);
                    break;
                }
                break;
            case 20:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                byte b3 = 14;
                if (i2 == 0) {
                    zv8 zv8Var = profileActivity.O;
                    if (!zv8Var.F1) {
                        if (foa.t0(zv8Var.getClosestTab())) {
                            zv8 zv8Var2 = profileActivity.O;
                            profileActivity.O.U0(zv8Var2.s1(zv8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().k5()) {
                            profileActivity.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                            vgb D = vgb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new yv8(profileActivity);
                            D.R(null);
                            break;
                        } else {
                            profileActivity.showDialog(new op8((e) profileActivity, 14, true));
                            break;
                        }
                    }
                }
                if (foa.t0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    zv8 zv8Var3 = profileActivity.O;
                    int s1 = zv8Var3.s1(zv8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(s1, a);
                    v61 v61Var = profileActivity.D5;
                    if (v61Var != null) {
                        v61Var.run();
                        profileActivity.D5 = null;
                    }
                    h31.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<z77> actionModeSelected = profileActivity.O.getActionModeSelected();
                    if (actionModeSelected != null) {
                        for (int i4 = 0; i4 < actionModeSelected.size(); i4++) {
                            TL_stories.StoryItem storyItem = actionModeSelected.valueAt(i4).l;
                            if (storyItem != null) {
                                arrayList2.add(storyItem);
                            }
                        }
                    }
                    profileActivity.O.E(false);
                    if (!arrayList2.isEmpty()) {
                        bb7 bb7Var = new bb7((Object) profileActivity, a, s1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(s1, a, arrayList2);
                        p31.b0(profileActivity).K(R.raw.chats_archived, gl.T2(ue6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), ue6.M0(2131743527, null), bb7Var).j();
                        break;
                    }
                } else {
                    long e = profileActivity.getUserConfig().e();
                    v61 v61Var2 = profileActivity.D5;
                    if (v61Var2 != null) {
                        v61Var2.run();
                        profileActivity.D5 = null;
                    }
                    h31.e();
                    boolean z3 = profileActivity.O.getClosestTab() == 9;
                    ArrayList arrayList3 = new ArrayList();
                    SparseArray<z77> actionModeSelected2 = profileActivity.O.getActionModeSelected();
                    if (actionModeSelected2 != null) {
                        int i5 = 0;
                        for (int i6 = 0; i6 < actionModeSelected2.size(); i6++) {
                            TL_stories.StoryItem storyItem2 = actionModeSelected2.valueAt(i6).l;
                            if (storyItem2 != null) {
                                arrayList3.add(storyItem2);
                                i5++;
                            }
                        }
                        i = i5;
                    } else {
                        i = 0;
                    }
                    profileActivity.O.E(false);
                    if (z3) {
                        profileActivity.O.f1(8);
                    }
                    if (!arrayList3.isEmpty()) {
                        boolean[] zArr2 = new boolean[arrayList3.size()];
                        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                            TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList3.get(i7);
                            zArr2[i7] = storyItem3.pinned;
                            storyItem3.pinned = z3;
                        }
                        profileActivity.getMessagesController().O1().q0(e, arrayList3, false);
                        boolean[] zArr3 = {false};
                        boolean z4 = z3;
                        profileActivity.D5 = new v61((Object) profileActivity, e, (Object) arrayList3, z3, (byte) 9);
                        od7 od7Var = new od7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? p31.b0(profileActivity).L(R.raw.contact_check, ue6.G(i, "StorySavedTitle", new Object[0]), ue6.M0(2131744125, null), ue6.M0(2131743527, null), od7Var).j() : p31.b0(profileActivity).J(R.raw.chats_archived, ue6.G(i, "StoryArchived", new Object[0]), ue6.M0(2131743527, null), 5000, false, od7Var).j()).w = new yr8(profileActivity, zArr3, b3);
                        break;
                    }
                }
                break;
            case 21:
                j49 j49Var = ((u39) obj).h;
                r85 r85Var = j49Var.d;
                ArrayList arrayList4 = j49Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    j49Var.w = true;
                    j49Var.h.a(i2, true);
                    int i8 = ((s39) arrayList4.get(i2)).d;
                    int K0 = r85Var.K0();
                    if ((r85Var.m(i8) != null || Math.abs(i8 - K0) <= j49Var.r * 9) && wja.c()) {
                        m39 m39Var = new m39(j49Var.getContext());
                        m39Var.a = ((s39) arrayList4.get(i2)).d;
                        r85Var.v0(m39Var);
                        break;
                    } else {
                        j49Var.c.G0();
                        kz6 kz6Var = j49Var.f;
                        kz6Var.b = K0 < i8 ? (byte) 0 : (byte) 1;
                        kz6Var.o(i8, 0, false, false);
                        break;
                    }
                }
                break;
            case 22:
                wi wiVar = (wi) obj;
                EditTextBoldCursor editTextBoldCursor = wiVar.i1;
                gl.u1(editTextBoldCursor);
                wiVar.j1.a(Integer.valueOf(i2), editTextBoldCursor.getText().toString());
                wiVar.dismiss();
                break;
            case 23:
                ((rl9) obj).Q.e4(i2);
                break;
            case 24:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i9 = ScrollSlidingTextTabStrip.p0;
                scrollSlidingTextTabStrip.g(view, i2, scrollSlidingTextTabStrip.a.indexOfChild(view));
                break;
            case 25:
                ewa ewaVar = ((fwa) obj).a2;
                int i10 = ewa.w;
                ewaVar.a(i2);
                break;
            case 26:
                ((ewa) obj).a(i2);
                break;
            case 27:
                w6b w6bVar = (w6b) obj;
                w6bVar.i0.E(i2);
                w6bVar.p0(i2, true);
                break;
            case 28:
                pfc pfcVar = (pfc) obj;
                int i11 = pfcVar.b.i.q;
                if (i11 == 2) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    zh0.e().b(false);
                    pfcVar.updateAppUpdateViews(i2, true);
                    break;
                } else if (i11 == 3) {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    zh0 e2 = zh0.e();
                    if (e2.j) {
                        HttpGetFileTask httpGetFileTask = e2.l;
                        if (httpGetFileTask != null) {
                            httpGetFileTask.cancel(false);
                        }
                        e2.j = false;
                        or7.e().k(or7.T4, new Object[0]);
                    }
                    pfcVar.updateAppUpdateViews(i2, true);
                    break;
                } else {
                    File g = a.a.g();
                    if (g != null) {
                        gl.t2(g, "Telegram.apk", "application/vnd.android.package-archive", pfcVar.d, null, false);
                        break;
                    }
                }
                break;
            default:
                q0d q0dVar = (q0d) obj;
                EditText editText = q0dVar.a;
                TextView[] textViewArr = q0dVar.O;
                TextView textView = textViewArr[i2];
                if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                    String charSequence = textViewArr[i2].getText().toString();
                    editText.setText(charSequence);
                    editText.setSelection(charSequence.length());
                    q0dVar.a();
                    q0dVar.a();
                    Runnable runnable = q0dVar.r;
                    if (runnable != null) {
                        editText.post(runnable);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ w0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
