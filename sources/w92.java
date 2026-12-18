// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class w92 extends an9 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final Object e;

    public w92(Context context) {
        this.c = (byte) 16;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        tk3 tk3Var = new tk3();
        tk3Var.a = on6.M0(2131743691, null);
        tk3Var.b = on6.M0(2131743683, null);
        tk3Var.c = (byte) 0;
        tk3Var.d = (byte) 0;
        tk3Var.e = true;
        tk3Var.f = false;
        tk3Var.g = (byte) 0;
        tk3Var.h = currentTimeMillis;
        tk3Var.i = false;
        tk3Var.j = false;
        tk3Var.k = 2;
        arrayList.add(tk3Var);
        tk3 tk3Var2 = new tk3();
        tk3Var2.a = on6.M0(2131743690, null);
        tk3Var2.b = on6.M0(2131743682, null);
        tk3Var2.c = (byte) 1;
        tk3Var2.d = (byte) 2;
        tk3Var2.e = false;
        tk3Var2.f = false;
        tk3Var2.g = (byte) 0;
        tk3Var2.h = currentTimeMillis - 3600;
        tk3Var2.i = false;
        tk3Var2.j = false;
        tk3Var2.k = -1;
        arrayList.add(tk3Var2);
        tk3 tk3Var3 = new tk3();
        tk3Var3.a = on6.M0(2131743689, null);
        tk3Var3.b = on6.M0(2131743681, null);
        tk3Var3.c = (byte) 2;
        tk3Var3.d = (byte) 3;
        tk3Var3.e = false;
        tk3Var3.f = true;
        tk3Var3.g = (byte) 0;
        tk3Var3.h = currentTimeMillis - 7200;
        tk3Var3.i = false;
        tk3Var3.j = true;
        tk3Var3.k = -1;
        arrayList.add(tk3Var3);
        tk3 tk3Var4 = new tk3();
        tk3Var4.a = on6.M0(2131743688, null);
        tk3Var4.b = on6.M0(2131743680, null);
        tk3Var4.c = (byte) 3;
        tk3Var4.d = (byte) 0;
        tk3Var4.e = false;
        tk3Var4.f = false;
        tk3Var4.g = (byte) 2;
        tk3Var4.h = currentTimeMillis - 10800;
        tk3Var4.i = false;
        tk3Var4.j = false;
        tk3Var4.k = -1;
        arrayList.add(tk3Var4);
        tk3 tk3Var5 = new tk3();
        tk3Var5.a = on6.M0(2131743687, null);
        tk3Var5.b = on6.M0(2131743679, null);
        tk3Var5.c = (byte) 4;
        tk3Var5.d = (byte) 0;
        tk3Var5.e = false;
        tk3Var5.f = false;
        tk3Var5.g = (byte) 1;
        tk3Var5.h = currentTimeMillis - 14400;
        tk3Var5.i = false;
        tk3Var5.j = false;
        tk3Var5.k = 2;
        arrayList.add(tk3Var5);
        tk3 tk3Var6 = new tk3();
        tk3Var6.a = on6.M0(2131743686, null);
        tk3Var6.b = on6.M0(2131743678, null);
        tk3Var6.c = (byte) 5;
        tk3Var6.d = (byte) 0;
        tk3Var6.e = false;
        tk3Var6.f = false;
        tk3Var6.g = (byte) 0;
        tk3Var6.h = currentTimeMillis - 18000;
        tk3Var6.i = false;
        tk3Var6.j = false;
        tk3Var6.k = -1;
        arrayList.add(tk3Var6);
        tk3 tk3Var7 = new tk3();
        tk3Var7.a = on6.M0(2131743685, null);
        tk3Var7.b = on6.M0(2131743677, null);
        tk3Var7.c = (byte) 6;
        tk3Var7.d = (byte) 0;
        tk3Var7.e = false;
        tk3Var7.f = false;
        tk3Var7.g = (byte) 0;
        tk3Var7.h = currentTimeMillis - 21600;
        tk3Var7.i = true;
        tk3Var7.j = false;
        tk3Var7.k = -1;
        arrayList.add(tk3Var7);
        tk3 tk3Var8 = new tk3();
        tk3Var8.a = on6.M0(2131743684, null);
        tk3Var8.b = on6.M0(2131743676, null);
        tk3Var8.c = (byte) 0;
        tk3Var8.d = (byte) 0;
        tk3Var8.e = false;
        tk3Var8.f = false;
        tk3Var8.g = (byte) 0;
        tk3Var8.h = currentTimeMillis - 25200;
        tk3Var8.i = true;
        tk3Var8.j = false;
        tk3Var8.k = -1;
        arrayList.add(tk3Var8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void G(co9 co9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        CharSequence M0;
        ArrayList arrayList;
        int i21;
        int i22;
        int i23;
        ArrayList arrayList2;
        int i24;
        int i25;
        int i26;
        int i27;
        boolean z;
        int i28;
        int i29;
        int i30;
        int i31 = co9Var.f;
        if (i31 == 0) {
            qq5 qq5Var = (qq5) co9Var.a;
            NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity.y) {
                qq5Var.setText(on6.M0(2131747515, "NotificationsForChats"));
                return;
            }
            if (i == notificationsSettingsActivity.I) {
                qq5Var.setText(on6.M0(2131748904, "InAppNotifications"));
                return;
            }
            if (i == notificationsSettingsActivity.O) {
                qq5Var.setText(on6.M0(2131750844, "Events"));
                return;
            }
            if (i == notificationsSettingsActivity.Q) {
                qq5Var.setText(on6.M0(2131747497, "NotificationsOther"));
                return;
            }
            if (i == notificationsSettingsActivity.W) {
                qq5Var.setText(on6.M0(2131745721, "Reset"));
                return;
            }
            if (i == notificationsSettingsActivity.K) {
                qq5Var.setText(on6.M0(2131742797, "VoipNotificationSettings"));
                return;
            } else if (i == notificationsSettingsActivity.R) {
                qq5Var.setText(on6.M0(2131753719, "BadgeNumber"));
                return;
            } else {
                if (i == notificationsSettingsActivity.r) {
                    qq5Var.setText(on6.M0(2131744934, "ShowNotificationsFor"));
                    return;
                }
                return;
            }
        }
        if (i31 == 1) {
            f3c f3cVar = (f3c) co9Var.a;
            i2 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences = ep7.s1(i2).c4;
            i3 = ((NotificationsSettingsActivity) this.e).inappSoundRow;
            if (i == i3) {
                f3cVar.f(on6.M0(2131748900, null), sharedPreferences.getBoolean("EnableInAppSounds", true), true);
                return;
            }
            i4 = ((NotificationsSettingsActivity) this.e).inappVibrateRow;
            if (i == i4) {
                f3cVar.f(on6.M0(2131748899, null), sharedPreferences.getBoolean("EnableInAppVibrate", true), true);
                return;
            }
            i5 = ((NotificationsSettingsActivity) this.e).inappPreviewRow;
            if (i == i5) {
                f3cVar.f(on6.M0(2131748901, null), sharedPreferences.getBoolean("EnableInAppPreview", true), true);
                return;
            }
            i6 = ((NotificationsSettingsActivity) this.e).inappPriorityRow;
            if (i == i6) {
                f3cVar.g(on6.M0(2131748903, null), on6.M0(2131748902, null), sharedPreferences.getBoolean("EnableInAppPopup", true), true, false);
                return;
            }
            i7 = ((NotificationsSettingsActivity) this.e).contactJoinedRow;
            if (i == i7) {
                f3cVar.f(on6.M0(2131751749, "ContactJoined"), sharedPreferences.getBoolean("EnableContactJoined", true), true);
                return;
            }
            i8 = ((NotificationsSettingsActivity) this.e).pinnedMessageRow;
            if (i == i8) {
                f3cVar.f(on6.M0(2131746834, "PinnedMessages"), sharedPreferences.getBoolean("PinnedMessages", true), false);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity2 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity2.T) {
                f3cVar.f("Android Auto", sharedPreferences.getBoolean("EnableAutoNotifications", false), true);
                return;
            }
            if (i == notificationsSettingsActivity2.w) {
                f3cVar.g(on6.M0(2131747482, "NotificationsService"), on6.M0(2131747479, "NotificationsServiceInfo"), sharedPreferences.getBoolean("pushService", ((NotificationsSettingsActivity) this.e).getMessagesController().q4.I3.f), true, true);
                return;
            }
            if (i == notificationsSettingsActivity2.x) {
                f3cVar.g(on6.M0(2131747481, "NotificationsServiceConnection"), on6.M0(2131747480, "NotificationsServiceConnectionInfo"), sharedPreferences.getBoolean("pushConnection", ((NotificationsSettingsActivity) this.e).getMessagesController().q4.J3.f), true, true);
                return;
            }
            i9 = notificationsSettingsActivity2.badgeNumberShowRow;
            if (i == i9) {
                f3cVar.f(on6.M0(2131753717, "BadgeNumberShow"), ((NotificationsSettingsActivity) this.e).getNotificationsController().V, true);
                return;
            }
            i10 = ((NotificationsSettingsActivity) this.e).badgeNumberMutedRow;
            if (i == i10) {
                f3cVar.f(on6.M0(2131753718, "BadgeNumberMutedChats"), ((NotificationsSettingsActivity) this.e).getNotificationsController().W, true);
                return;
            }
            i11 = ((NotificationsSettingsActivity) this.e).badgeNumberMessagesRow;
            if (i == i11) {
                f3cVar.f(on6.M0(2131753716, "BadgeNumberUnread"), ((NotificationsSettingsActivity) this.e).getNotificationsController().X, false);
                return;
            }
            i12 = ((NotificationsSettingsActivity) this.e).inchatSoundRow;
            if (i == i12) {
                f3cVar.f(on6.M0(2131748898, "InChatSound"), sharedPreferences.getBoolean("EnableInChatSound", true), true);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity3 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity3.L) {
                f3cVar.f(on6.M0(2131743136, "Vibrate"), sharedPreferences.getBoolean("EnableCallVibrate", true), true);
                return;
            }
            i13 = notificationsSettingsActivity3.accountsAllRow;
            if (i == i13) {
                f3cVar.f(on6.M0(2131754287, "AllAccounts"), ep7.f1().getBoolean("AllAccounts", true), false);
                return;
            }
            return;
        }
        if (i31 == 2) {
            m3c m3cVar = (m3c) co9Var.a;
            m3cVar.setMultilineDetail(true);
            i14 = ((NotificationsSettingsActivity) this.e).resetNotificationsRow;
            if (i == i14) {
                m3cVar.a(on6.M0(2131745715, "ResetAllNotifications"), on6.M0(2131743408, "UndoAllCustom"), false);
                return;
            }
            return;
        }
        if (i31 != 3) {
            if (i31 != 5) {
                if (i31 == 6) {
                    r3c r3cVar = (r3c) co9Var.a;
                    if (i == ((NotificationsSettingsActivity) this.e).s) {
                        r3cVar.setText(on6.M0(2131744933, "ShowNotificationsForInfo"));
                        return;
                    }
                    return;
                }
                return;
            }
            z4c z4cVar = (z4c) co9Var.a;
            i30 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences2 = ep7.s1(i30).c4;
            NotificationsSettingsActivity notificationsSettingsActivity4 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity4.M) {
                String string = sharedPreferences2.getString("CallsRingtone", on6.M0(2131751558, "DefaultRingtone"));
                if (string.equals("NoSound")) {
                    string = on6.M0(2131747761, "NoSound");
                }
                z4cVar.c(on6.M0(2131742759, "VoipSettingsRingtone"), string, ((NotificationsSettingsActivity) this.e).a0, false);
                ((NotificationsSettingsActivity) this.e).a0 = false;
                return;
            }
            if (i != notificationsSettingsActivity4.L) {
                if (i == notificationsSettingsActivity4.U) {
                    int i32 = sharedPreferences2.getInt("repeat_messages", 60);
                    z4cVar.c(on6.M0(2131745879, "RepeatNotifications"), i32 == 0 ? on6.M0(2131745878, "RepeatNotificationsNever") : i32 < 60 ? on6.G(i32, "Minutes", new Object[0]) : on6.G(i32 / 60, "Hours", new Object[0]), ((NotificationsSettingsActivity) this.e).b0, false);
                    ((NotificationsSettingsActivity) this.e).b0 = false;
                    return;
                }
                return;
            }
            int i33 = sharedPreferences2.getInt("vibrate_calls", 0);
            if (i33 == 0) {
                z4cVar.c(on6.M0(2131743136, "Vibrate"), on6.M0(2131743135, "VibrationDefault"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 1) {
                z4cVar.c(on6.M0(2131743136, "Vibrate"), on6.M0(2131744964, "Short"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 2) {
                z4cVar.c(on6.M0(2131743136, "Vibrate"), on6.M0(2131743134, "VibrationDisabled"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 3) {
                z4cVar.c(on6.M0(2131743136, "Vibrate"), on6.M0(2131748405, "Long"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 4) {
                z4cVar.c(on6.M0(2131743136, "Vibrate"), on6.M0(2131747427, "OnlyIfSilent"), ((NotificationsSettingsActivity) this.e).Z, true);
            }
            ((NotificationsSettingsActivity) this.e).Z = false;
            return;
        }
        g38 g38Var = (g38) co9Var.a;
        i15 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        SharedPreferences sharedPreferences3 = ep7.s1(i15).c4;
        i16 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        int currentTime = ConnectionsManager.getInstance(i16).getCurrentTime();
        i17 = ((NotificationsSettingsActivity) this.e).privateRow;
        if (i == i17) {
            M0 = on6.M0(2131747484, null);
            arrayList = ((NotificationsSettingsActivity) this.e).d;
            i21 = sharedPreferences3.getInt("EnableAll2", 0);
            i22 = R.drawable.msg_openprofile;
        } else {
            i18 = ((NotificationsSettingsActivity) this.e).groupRow;
            if (i != i18) {
                i19 = ((NotificationsSettingsActivity) this.e).storiesRow;
                int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i == i19) {
                    M0 = on6.M0(2131747538, null);
                    NotificationsSettingsActivity notificationsSettingsActivity5 = (NotificationsSettingsActivity) this.e;
                    ArrayList arrayList3 = notificationsSettingsActivity5.h;
                    ArrayList arrayList4 = notificationsSettingsActivity5.n;
                    if (sharedPreferences3.getBoolean("EnableAllStories", false)) {
                        i34 = 0;
                    }
                    i23 = R.drawable.msg_menu_stories;
                    i21 = i34;
                    arrayList = arrayList3;
                    arrayList2 = arrayList4;
                } else {
                    i20 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                    if (i == i20) {
                        M0 = on6.M0(2131747542, null);
                        i21 = (sharedPreferences3.getBoolean("EnableReactionsMessages", true) || sharedPreferences3.getBoolean("EnableReactionsStories", true)) ? 0 : Integer.MAX_VALUE;
                        arrayList = null;
                        i23 = R.drawable.msg_reactions;
                        arrayList2 = null;
                    } else {
                        M0 = on6.M0(2131747527, null);
                        arrayList = ((NotificationsSettingsActivity) this.e).f;
                        i21 = sharedPreferences3.getInt("EnableChannel2", 0);
                        i22 = R.drawable.msg_channel;
                    }
                }
                i24 = i21 >= currentTime ? 1 : 0;
                if (i24 == 0 || i21 - 31536000 >= currentTime) {
                    i25 = 0;
                    i26 = 0;
                } else {
                    i26 = 0;
                    i25 = 2;
                }
                StringBuilder sb = new StringBuilder();
                i27 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                CharSequence charSequence = M0;
                if (i == i27) {
                    if (arrayList != null && !arrayList.isEmpty()) {
                        i24 = i21 < currentTime ? 1 : i26;
                        if (i24 != 0) {
                            sb.append(on6.M0(2131747498, "NotificationsOn"));
                        } else if (i21 - 31536000 >= currentTime) {
                            sb.append(on6.M0(2131747500, "NotificationsOff"));
                        } else {
                            Object[] objArr = new Object[1];
                            objArr[i26] = on6.e1(i21);
                            sb.append(on6.a0("NotificationsOffUntil", null, 2131747499, objArr));
                        }
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        int size = arrayList.size();
                        i28 = ((NotificationsSettingsActivity) this.e).storiesRow;
                        if (i == i28 && !sharedPreferences3.contains("EnableAllStories") && arrayList2 != null) {
                            size += arrayList2.size();
                        }
                        sb.append(on6.G(size, "Exception", new Object[i26]));
                    } else if (arrayList2 == null || arrayList2.isEmpty()) {
                        sb.append(on6.M0(2131743781, "TapToChange"));
                    } else {
                        if (i21 > 0) {
                            sb.append(on6.M0(2131747500, "NotificationsOff"));
                        } else {
                            sb.append(on6.M0(2131747498, "NotificationsOn"));
                        }
                        if (!arrayList2.isEmpty() && !sharedPreferences3.contains("EnableAllStories")) {
                            sb.append(", ");
                            sb.append(on6.G(arrayList2.size(), "AutoException", new Object[0]));
                        }
                    }
                    z = i24;
                } else if (i21 > 0) {
                    sb.append(on6.M0(2131747500, "NotificationsOff"));
                    z = i26;
                } else {
                    if (sharedPreferences3.getBoolean("EnableReactionsMessages", true)) {
                        sb.append(on6.M0(2131747541, null));
                    }
                    if (sharedPreferences3.getBoolean("EnableReactionsStories", true)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(on6.M0(2131747540, null));
                    }
                    z = 1;
                }
                i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                g38Var.b(charSequence, sb, i23, z, i25, false, i == i29, false);
            }
            M0 = on6.M0(2131747513, null);
            arrayList = ((NotificationsSettingsActivity) this.e).e;
            i21 = sharedPreferences3.getInt("EnableGroup2", 0);
            i22 = R.drawable.msg_groups;
        }
        i23 = i22;
        arrayList2 = null;
        if (i21 >= currentTime) {
        }
        if (i24 == 0) {
        }
        i25 = 0;
        i26 = 0;
        StringBuilder sb2 = new StringBuilder();
        i27 = ((NotificationsSettingsActivity) this.e).reactionsRow;
        CharSequence charSequence2 = M0;
        if (i == i27) {
        }
        i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
        g38Var.b(charSequence2, sb2, i23, z, i25, false, i == i29, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if (org.telegram.ui.Wallet.c.D(r7).U() == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void H(co9 co9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i9 = co9Var.f;
        View view = co9Var.a;
        boolean z = true;
        if (i9 == 0) {
            f3c f3cVar = (f3c) view;
            i2 = passcodeActivity.fingerprintRow;
            if (i == i2) {
                f3cVar.f(on6.M0(2131743395, null), hwa.C, false);
                return;
            }
            if (i == passcodeActivity.R) {
                f3cVar.f(on6.M0(2131745445, null), hwa.z, false);
                return;
            }
            if (i != passcodeActivity.O) {
                if (i == passcodeActivity.N) {
                    String M0 = on6.M0(2131742681, null);
                    i3 = ((e) passcodeActivity).currentAccount;
                    f3cVar.f(M0, c.D(i3).V(), false);
                    return;
                }
                return;
            }
            String M02 = on6.M0(2131742682, null);
            i4 = ((e) passcodeActivity).currentAccount;
            if (c.D(i4).e()) {
                i5 = ((e) passcodeActivity).currentAccount;
            }
            z = false;
            f3cVar.f(M02, z, false);
            return;
        }
        if (i9 == 1) {
            z4c z4cVar = (z4c) view;
            i6 = passcodeActivity.changePasscodeRow;
            if (i == i6) {
                z4cVar.b(on6.M0(2131752519, null), true);
                if (hwa.r.isEmpty()) {
                    int i10 = j6c.y6;
                    z4cVar.setTag(Integer.valueOf(i10));
                    m7c.X(z4cVar.getTextView(), i10, null);
                    return;
                } else {
                    int i11 = j6c.A6;
                    z4cVar.setTag(Integer.valueOf(i11));
                    m7c.X(z4cVar.getTextView(), i11, null);
                    return;
                }
            }
            i7 = passcodeActivity.autoLockRow;
            if (i == i7) {
                int i12 = hwa.x;
                z4cVar.c(on6.M0(2131753786, null), i12 == 0 ? on6.a0("AutoLockDisabled", null, 2131753785, new Object[0]) : i12 < 3600 ? on6.a0("AutoLockInTime", null, 2131753784, on6.G(i12 / 60, "Minutes", new Object[0])) : i12 < 86400 ? on6.a0("AutoLockInTime", null, 2131753784, on6.G((int) Math.ceil((i12 / 60.0f) / 60.0f), "Hours", new Object[0])) : on6.a0("AutoLockInTime", null, 2131753784, on6.G((int) Math.ceil(((i12 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])), false, true);
                int i13 = j6c.A6;
                z4cVar.setTag(Integer.valueOf(i13));
                m7c.X(z4cVar.getTextView(), i13, null);
                return;
            }
            i8 = passcodeActivity.disablePasscodeRow;
            if (i == i8) {
                z4cVar.b(on6.M0(2131751392, null), false);
                int i14 = j6c.k7;
                z4cVar.setTag(Integer.valueOf(i14));
                m7c.X(z4cVar.getTextView(), i14, null);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 == 4) {
                    yd8 yd8Var = (yd8) view;
                    yd8Var.a.f(R.raw.utyan_passcode, 100, 100, null);
                    yd8Var.a.d();
                    return;
                }
                return;
            }
            qq5 qq5Var = (qq5) view;
            qq5Var.setHeight(46);
            if (i == passcodeActivity.Q) {
                qq5Var.setText(on6.M0(2131745447, null));
                return;
            } else {
                if (i == passcodeActivity.M) {
                    qq5Var.setText(on6.M0(2131742594, null));
                    return;
                }
                return;
            }
        }
        r3c r3cVar = (r3c) view;
        if (i == passcodeActivity.K) {
            r3cVar.setText(on6.M0(2131747261, null));
            r3cVar.setBackground(null);
            r3cVar.getTextView().setGravity(1);
        } else if (i == passcodeActivity.L) {
            r3cVar.setText(on6.M0(2131753783, null));
            r3cVar.getTextView().setGravity(on6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.P) {
            r3cVar.setText(on6.M0(2131742593, null));
            r3cVar.getTextView().setGravity(on6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.S) {
            r3cVar.setText(on6.M0(2131745446, null));
            r3cVar.getTextView().setGravity(on6.a0 ? 5 : 3);
        }
    }

    private final void I(co9 co9Var, int i) {
        ko8 ko8Var = (ko8) this.e;
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                un8 un8Var = (un8) view;
                un8Var.setTag(Integer.valueOf(i));
                if (i == ko8Var.H) {
                    un8Var.a(ko8Var.R, on6.M0(2131743634, null));
                    return;
                } else {
                    if (i == ko8Var.I) {
                        un8Var.a(ko8Var.S, on6.M0(2131743635, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        vn8 vn8Var = (vn8) view;
        vn8Var.setTag(Integer.valueOf(i));
        if (i == ko8Var.b) {
            vn8Var.a(on6.M0(2131751085, null), 0, ko8Var.K);
            return;
        }
        if (i == ko8Var.r) {
            vn8Var.a(on6.M0(2131748987, null), -100, ko8Var.T);
            return;
        }
        if (i == ko8Var.d) {
            vn8Var.a(on6.M0(2131751728, null), -100, ko8Var.M);
            return;
        }
        if (i == ko8Var.c) {
            vn8Var.a(on6.M0(2131750816, null), -100, ko8Var.L);
            return;
        }
        if (i == ko8Var.f) {
            vn8Var.a(on6.M0(2131742368, null), -100, ko8Var.N);
            return;
        }
        if (i == ko8Var.e) {
            vn8Var.a(on6.M0(2131745551, null), -100, ko8Var.O);
            return;
        }
        if (i == ko8Var.w) {
            vn8Var.a(on6.M0(2131743043, null), 0, ko8Var.V);
            return;
        }
        if (i == ko8Var.s) {
            vn8Var.a(on6.M0(2131745063, null), -100, ko8Var.U);
            return;
        }
        if (i == ko8Var.x) {
            vn8Var.a(on6.M0(2131749226, null), 0, ko8Var.W);
            return;
        }
        if (i == ko8Var.y) {
            vn8Var.a(on6.M0(2131744965, null), 0, ko8Var.b0);
        } else if (i == ko8Var.h) {
            vn8Var.a(on6.M0(2131750805, null), 0, ko8Var.P);
        } else if (i == ko8Var.n) {
            vn8Var.a(on6.M0(2131744891, null), 0, ko8Var.Q);
        }
    }

    private final void J(co9 co9Var, int i) {
        boolean Q0;
        so8 so8Var = (so8) this.e;
        f07 f07Var = so8Var.N;
        ArrayList arrayList = so8Var.n;
        ArrayList arrayList2 = so8Var.c;
        HashMap hashMap = so8Var.b;
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 == 0) {
            mn8 mn8Var = (mn8) view;
            mn8Var.setItemSize(so8Var.V);
            mn8Var.setUnderColor(j6c.v0(null, so8Var.y0, false));
            xf0 imageView = mn8Var.getImageView();
            mn8Var.setTag(Integer.valueOf(i));
            imageView.r();
            if (f07Var != null) {
                p07 p07Var = (p07) f07Var.e.get(i);
                mn8Var.h(p07Var, arrayList2.size() > 1, true, false, false);
                int i3 = p07Var.C;
                mn8Var.e(so8Var.e ? arrayList2.indexOf(Integer.valueOf(i3)) : -1, hashMap.containsKey(Integer.valueOf(i3)), false);
                Q0 = PhotoViewer.Q0(p07Var.I);
            } else {
                t07 t07Var = (t07) so8Var.f.get(i);
                mn8Var.i(t07Var);
                mn8Var.getVideoInfoContainer().setVisibility(4);
                mn8Var.e(so8Var.e ? arrayList2.indexOf(t07Var.B) : -1, hashMap.containsKey(t07Var.B), false);
                Q0 = PhotoViewer.Q0(t07Var.g());
            }
            imageView.getImageReceiver().u0(!Q0, true);
            mn8Var.getCheckBox().setVisibility((so8Var.X != 0 || Q0) ? 8 : 0);
            return;
        }
        if (i2 == 1) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = so8Var.V;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i2 == 2) {
            p07 p07Var2 = (p07) f07Var.e.get(i);
            jwa jwaVar = (jwa) view;
            jwaVar.setPhotoEntry(p07Var2);
            jwaVar.b(hashMap.containsKey(Integer.valueOf(p07Var2.C)), false);
            jwaVar.setTag(Integer.valueOf(i));
            return;
        }
        if (i2 == 3) {
            b3c b3cVar = (b3c) view;
            if (i < arrayList.size()) {
                b3cVar.o(R.drawable.msg_recent, (CharSequence) arrayList.get(i), false);
            } else {
                b3cVar.o(R.drawable.msg_clear_recent, on6.M0(2131752026, null), false);
            }
        }
    }

    private final void K(co9 co9Var, int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        xo8 xo8Var = (xo8) co9Var.a;
        int M = cm.M(85.0f);
        int M2 = i != 0 ? cm.M(6.0f) : 0;
        xo8Var.f = M;
        ck2 ck2Var = xo8Var.c;
        xf0 xf0Var = xo8Var.a;
        wo8 wo8Var = xo8Var.e;
        xo8Var.h = M2;
        ((FrameLayout.LayoutParams) xo8Var.b.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) xf0Var.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) wo8Var.getLayoutParams()).rightMargin = M2;
        xf0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (!(obj instanceof p07)) {
            if (obj instanceof t07) {
                t07 t07Var = (t07) obj;
                xo8Var.setTag(t07Var);
                xo8Var.setImage(t07Var);
                wo8Var.setVisibility(4);
                ck2Var.a.f(-1, true, false);
                ck2Var.setVisibility(0);
                return;
            }
            return;
        }
        p07 p07Var = (p07) obj;
        int i2 = p07Var.C;
        xo8Var.setTag(p07Var);
        wo8Var.setVisibility(4);
        String str = p07Var.c;
        if (str != null) {
            xf0Var.p(str, null, context.getResources().getDrawable(R.drawable.nophotos));
        } else if (p07Var.I != null) {
            xf0Var.s(p07Var.J, p07Var.K, true);
            if (!p07Var.b || p07Var.d()) {
                StringBuilder m = le9.m(i2, "thumb://", ":");
                m.append(p07Var.I);
                xf0Var.p(m.toString(), null, context.getResources().getDrawable(R.drawable.nophotos));
            } else {
                wo8Var.setVisibility(0);
                xo8Var.d.setText(cm.h0(p07Var.E, false, false));
                xf0Var.p("vthumb://" + i2 + ":" + p07Var.I, null, context.getResources().getDrawable(R.drawable.nophotos));
            }
        } else {
            xf0Var.setImageResource(R.drawable.nophotos);
        }
        ck2Var.a.f(-1, true, false);
        ck2Var.setVisibility(0);
    }

    private final void L(co9 co9Var, int i) {
        int i2;
        int i3;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        ArrayList arrayList2 = proxyListActivity.J;
        int i4 = co9Var.f;
        View view = co9Var.a;
        switch (i4) {
            case 1:
                z4c z4cVar = (z4c) view;
                m7c.X(z4cVar.getTextView(), j6c.A6, null);
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    z4cVar.b(on6.M0(2131754384, null), proxyListActivity.H != -1);
                    break;
                } else if (i == proxyListActivity.H) {
                    m7c.X(z4cVar.getTextView(), j6c.j7, null);
                    z4cVar.b(on6.M0(2131751539, null), false);
                    break;
                }
                break;
            case 2:
                qq5 qq5Var = (qq5) view;
                if (i == proxyListActivity.h) {
                    qq5Var.setText(on6.M0(2131746211, null));
                    break;
                }
                break;
            case 3:
                f3c f3cVar = (f3c) view;
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    f3cVar.f(on6.M0(2131743305, null), proxyListActivity.d, proxyListActivity.w != -1);
                    break;
                } else if (i == proxyListActivity.w) {
                    f3cVar.f(on6.M0(2131743307, null), hwa.W0, true);
                    break;
                }
                break;
            case 4:
                r3c r3cVar = (r3c) view;
                if (i == proxyListActivity.y) {
                    r3cVar.setText(on6.M0(2131746209, null));
                    break;
                }
                break;
            case 5:
                hd9 hd9Var = (hd9) view;
                gwa gwaVar = (gwa) arrayList2.get(i - proxyListActivity.n);
                hd9Var.setProxy(gwaVar);
                hd9Var.setChecked(hwa.x1 == gwaVar);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                hd9Var.h = contains;
                hd9Var.f.a(contains, false);
                hd9Var.a(!arrayList.isEmpty(), false);
                break;
            case 6:
                if (i == proxyListActivity.x) {
                    o4b o4bVar = (o4b) view;
                    ArrayList arrayList3 = new ArrayList(id9.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        strArr[i5] = on6.a0(null, null, 2131746208, arrayList3.get(i5));
                    }
                    o4bVar.setCallback(new ce8((byte) 19));
                    o4bVar.b(hwa.X0, null, strArr);
                    break;
                }
                break;
        }
    }

    private final void M(co9 co9Var, int i) {
        fxb fxbVar = (fxb) co9Var.a;
        gxb gxbVar = (gxb) this.d;
        ArrayList arrayList = gxbVar.x;
        String str = arrayList == null ? null : ((h47) arrayList.get(i)).a;
        int direction = gxbVar.getDirection();
        int i2 = fxb.h;
        fxbVar.a = str;
        if (str == null || !str.startsWith("animated_")) {
            fxbVar.setImageDrawable(m14.f(str));
        } else {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = fxbVar.b;
                if (!(drawable instanceof rm) || ((rm) drawable).h() != parseLong) {
                    fxbVar.setImageDrawable(rm.m(ztc.w0, parseLong, null, fxbVar.f.d()));
                }
            } catch (Exception unused) {
                fxbVar.setImageDrawable(null);
            }
        }
        if (fxbVar.d != direction) {
            fxbVar.d = direction;
            fxbVar.requestLayout();
        }
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = co9Var.b();
                y92 y92Var = (y92) obj;
                if (b2 == y92Var.J0 || b2 == y92Var.V0 || b2 == y92Var.Q0 || b2 == y92Var.U0 || b2 == y92Var.R0 || b2 == y92Var.W0 || b2 == y92Var.S0 || b2 == y92Var.T0 || b2 == y92Var.X0 || b2 == y92Var.Y0 || b2 == y92Var.c1.b || b2 == y92Var.b1.b || b2 == y92Var.a1) {
                    break;
                }
                break;
            case 1:
                int b3 = co9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                i = dataAutoDownloadActivity.photosRow;
                if (b3 != i) {
                    i2 = dataAutoDownloadActivity.videosRow;
                    if (b3 != i2) {
                        i3 = dataAutoDownloadActivity.filesRow;
                        if (b3 != i3) {
                            i4 = dataAutoDownloadActivity.storiesRow;
                            if (b3 != i4) {
                            }
                        }
                    }
                }
                break;
            case 2:
                int b4 = co9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b4 != dataSettingsActivity.e && b4 != dataSettingsActivity.f && b4 != dataSettingsActivity.h && b4 != dataSettingsActivity.s) {
                    i5 = dataSettingsActivity.useLessDataForCallsRow;
                    if (b4 != i5 && b4 != dataSettingsActivity.w) {
                        i6 = dataSettingsActivity.proxyRow;
                        if (b4 != i6) {
                            i7 = dataSettingsActivity.clearDraftsRow;
                            if (b4 != i7 && b4 != dataSettingsActivity.I && b4 != dataSettingsActivity.H && b4 != dataSettingsActivity.J && b4 != dataSettingsActivity.K && b4 != dataSettingsActivity.O && b4 != dataSettingsActivity.N && b4 != dataSettingsActivity.n) {
                                i8 = dataSettingsActivity.saveToGalleryGroupsRow;
                                if (b4 != i8) {
                                    i9 = dataSettingsActivity.saveToGalleryPeerRow;
                                    if (b4 != i9) {
                                        i10 = dataSettingsActivity.saveToGalleryChannelsRow;
                                        if (b4 != i10) {
                                            i11 = dataSettingsActivity.resetDownloadRow;
                                            if (b4 != i11) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 5:
                if (wz8.G(3)[co9Var.f] == 1) {
                    break;
                }
                break;
            case 6:
                int b5 = co9Var.b();
                xt6 xt6Var = (xt6) obj;
                if (b5 == xt6Var.c || b5 == xt6Var.d || b5 == xt6Var.e || b5 == xt6Var.f || b5 == xt6Var.h || b5 == xt6Var.r) {
                    break;
                }
                break;
            case 7:
                int b6 = co9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b6 != notificationsSettingsActivity.y && b6 != notificationsSettingsActivity.H && b6 != notificationsSettingsActivity.I && b6 != notificationsSettingsActivity.O && b6 != notificationsSettingsActivity.Q && b6 != notificationsSettingsActivity.W && b6 != notificationsSettingsActivity.R && b6 != notificationsSettingsActivity.P && b6 != notificationsSettingsActivity.V && b6 != notificationsSettingsActivity.J && b6 != notificationsSettingsActivity.K && b6 != notificationsSettingsActivity.S && b6 != notificationsSettingsActivity.r && b6 != notificationsSettingsActivity.s && b6 != notificationsSettingsActivity.X && b6 != notificationsSettingsActivity.N) {
                    break;
                }
                break;
            case 8:
                int b7 = co9Var.b();
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                i12 = passcodeActivity.fingerprintRow;
                if (b7 != i12) {
                    i13 = passcodeActivity.autoLockRow;
                    if (b7 != i13 && b7 != passcodeActivity.R) {
                        i14 = passcodeActivity.changePasscodeRow;
                        if (b7 != i14) {
                            i15 = passcodeActivity.disablePasscodeRow;
                            if (b7 != i15 && b7 != passcodeActivity.N && b7 != passcodeActivity.O) {
                            }
                        }
                    }
                }
                break;
            case 11:
                so8 so8Var = (so8) obj;
                if (so8Var.N == null) {
                    if (TextUtils.isEmpty(so8Var.w)) {
                        if (co9Var.f != 3) {
                        }
                    } else if (co9Var.b() >= so8Var.f.size()) {
                    }
                }
                break;
            case 13:
                int b8 = co9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                i16 = proxyListActivity.useProxyRow;
                if (b8 != i16 && b8 != proxyListActivity.w) {
                    i17 = proxyListActivity.proxyAddRow;
                    if (b8 != i17 && b8 != proxyListActivity.H && (b8 < proxyListActivity.n || b8 >= proxyListActivity.r)) {
                    }
                }
                break;
            case 14:
                if (co9Var.f == 0) {
                    break;
                }
                break;
            case 16:
                if (co9Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        z2b z2bVar;
        z2b z2bVar2;
        z2b z2bVar3;
        z2b z2bVar4;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.I.size();
        z2bVar = ((e) proxyListActivity).simpleActionBar;
        boolean K = z2bVar.K();
        if (size <= 0) {
            if (K) {
                z2bVar2 = ((e) proxyListActivity).simpleActionBar;
                z2bVar2.J();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
                return;
            }
            return;
        }
        z2bVar3 = ((e) proxyListActivity).simpleActionBar;
        z2bVar3.X(size, K);
        if (K) {
            return;
        }
        z2bVar4 = ((e) proxyListActivity).simpleActionBar;
        z2bVar4.e0();
        int i2 = proxyListActivity.n;
        n(i2, proxyListActivity.r - i2, 2);
    }

    public final void F() {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        proxyListActivity.I.clear();
        int i = proxyListActivity.n;
        n(i, proxyListActivity.r - i, 1);
        E();
    }

    public final void N(int i) {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        int i2 = proxyListActivity.n;
        if (i < i2 || i >= proxyListActivity.r) {
            return;
        }
        gwa gwaVar = (gwa) proxyListActivity.J.get(i - i2);
        if (arrayList.contains(gwaVar)) {
            arrayList.remove(gwaVar);
        } else {
            arrayList.add(gwaVar);
        }
        h(i, 1);
        E();
    }

    @Override // gn9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((y92) obj).f1;
            case 1:
                return ((DataAutoDownloadActivity) obj).y;
            case 2:
                return ((DataSettingsActivity) obj).X;
            case 3:
                return ((wn4) obj).h.size();
            case 4:
                int size = ((so4) obj).t1.size();
                return size < 10 ? size + 1 : size;
            case 5:
                return ((bt4) obj).I.size();
            case 6:
                return ((xt6) obj).w;
            case 7:
                return ((NotificationsSettingsActivity) obj).Y;
            case 8:
                return ((PasscodeActivity) obj).T;
            case 9:
                if (((fn8) obj).d != null) {
                    return (int) Math.ceil(r4.size() / r2.n);
                }
                return 0;
            case 10:
                return ((ko8) obj).J;
            case 11:
                so8 so8Var = (so8) obj;
                ArrayList arrayList = so8Var.n;
                ArrayList arrayList2 = so8Var.f;
                f07 f07Var = so8Var.N;
                if (f07Var != null) {
                    return f07Var.e.size();
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2.size() + (!so8Var.s ? 1 : 0);
                }
                if (!TextUtils.isEmpty(so8Var.w) || arrayList.isEmpty()) {
                    return 0;
                }
                return arrayList.size() + 2;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                ps8 ps8Var = photoViewer.d;
                if (ps8Var == null || ps8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 13:
                return ((ProxyListActivity) obj).e;
            case 14:
                return jp6.g() + 1;
            case 15:
                ArrayList arrayList3 = ((gxb) this.d).x;
                if (arrayList3 != null) {
                    return arrayList3.size();
                }
                return 0;
            case 16:
                return ((ArrayList) obj).size();
            default:
                return ((o3d) obj).h.size();
        }
    }

    @Override // gn9
    public final long c(int i) {
        int i2;
        int i3;
        int i4;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 3:
                i2 = ((wn4) obj).p0.get(i);
                break;
            case 10:
            case 11:
                return i;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (i == proxyListActivity.f) {
                    return -1L;
                }
                if (i == proxyListActivity.s) {
                    return -2L;
                }
                i3 = proxyListActivity.proxyAddRow;
                if (i == i3) {
                    return -3L;
                }
                i4 = proxyListActivity.useProxyRow;
                if (i == i4) {
                    return -4L;
                }
                if (i == proxyListActivity.h) {
                    return -6L;
                }
                if (i == proxyListActivity.H) {
                    return -8L;
                }
                if (i == proxyListActivity.w) {
                    return -9L;
                }
                if (i == proxyListActivity.x) {
                    return -10L;
                }
                if (i == proxyListActivity.y) {
                    return -11L;
                }
                if (i < proxyListActivity.n || i >= proxyListActivity.r) {
                    return -7L;
                }
                return ((gwa) proxyListActivity.J.get(i - r2)).hashCode();
            case 15:
                if (((gxb) this.d).x == null) {
                    return 0L;
                }
                return ((h47) r2.get(i)).a.hashCode();
            case 17:
                i2 = ((l3d) ((o3d) obj).h.get(i)).a;
                break;
            default:
                return super.c(i);
        }
        return i2;
    }

    @Override // gn9
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                y92 y92Var = (y92) obj;
                if (i == y92Var.Q0 || i == y92Var.U0 || i == y92Var.V0 || i == y92Var.R0 || i == y92Var.S0 || i == y92Var.T0 || i == y92Var.W0 || i == y92Var.b1.b || i == y92Var.c1.b) {
                    return 10;
                }
                if (i == y92Var.A0 || i == y92Var.H0 || i == y92Var.L0 || i == y92Var.D0) {
                    return 0;
                }
                if (i == y92Var.G0) {
                    return 1;
                }
                if (i == y92Var.K0 || i == y92Var.M0 || i == y92Var.F0 || i == y92Var.Z0) {
                    return 2;
                }
                if (i == y92Var.J0 || i == y92Var.X0 || i == y92Var.a1) {
                    return 3;
                }
                if (i == y92Var.B0) {
                    return 4;
                }
                if (i == y92Var.C0) {
                    return 11;
                }
                if (i == y92Var.E0) {
                    return 7;
                }
                if (i == y92Var.N0 || i == y92Var.O0 || i == y92Var.Y0) {
                    return 6;
                }
                if (i == y92Var.P0) {
                    return 8;
                }
                return i == 0 ? 9 : 5;
            case 1:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                i2 = dataAutoDownloadActivity.autoDownloadRow;
                if (i == i2) {
                    return 0;
                }
                if (i == dataAutoDownloadActivity.s) {
                    return 1;
                }
                if (i == dataAutoDownloadActivity.r || i == dataAutoDownloadActivity.w) {
                    return 2;
                }
                i3 = dataAutoDownloadActivity.usageProgressRow;
                if (i == i3) {
                    return 3;
                }
                i4 = dataAutoDownloadActivity.photosRow;
                if (i != i4) {
                    i5 = dataAutoDownloadActivity.videosRow;
                    if (i != i5) {
                        i6 = dataAutoDownloadActivity.filesRow;
                        if (i != i6) {
                            i7 = dataAutoDownloadActivity.storiesRow;
                            if (i != i7) {
                                return 5;
                            }
                        }
                    }
                }
                return 4;
            case 2:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (i == dataSettingsActivity.r || i == dataSettingsActivity.x || i == dataSettingsActivity.R || i == dataSettingsActivity.T || i == dataSettingsActivity.P || i == dataSettingsActivity.U || i == dataSettingsActivity.W) {
                    return 0;
                }
                if (i == dataSettingsActivity.d || i == dataSettingsActivity.y || i == dataSettingsActivity.Q || i == 0 || i == dataSettingsActivity.S || i == dataSettingsActivity.M || i == dataSettingsActivity.V) {
                    return 2;
                }
                if (i == dataSettingsActivity.I || i == dataSettingsActivity.H || i == dataSettingsActivity.J || i == dataSettingsActivity.K || i == dataSettingsActivity.N || i == dataSettingsActivity.O) {
                    return 3;
                }
                if (i == dataSettingsActivity.L) {
                    return 4;
                }
                if (i != dataSettingsActivity.e && i != dataSettingsActivity.h && i != dataSettingsActivity.f) {
                    i8 = dataSettingsActivity.saveToGalleryGroupsRow;
                    if (i != i8) {
                        i9 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i != i9) {
                            i10 = dataSettingsActivity.saveToGalleryChannelsRow;
                            if (i != i10) {
                                return (i == dataSettingsActivity.s || i == dataSettingsActivity.w || i == dataSettingsActivity.n) ? 6 : 1;
                            }
                        }
                    }
                }
                return 5;
            case 3:
            case 4:
                return 0;
            case 5:
                return wz8.F(((ts4) ((bt4) obj).I.get(i)).b);
            case 6:
                xt6 xt6Var = (xt6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == xt6Var.c || i == xt6Var.d || i == xt6Var.e || i == xt6Var.f || i == xt6Var.h) {
                    return 1;
                }
                if (i == xt6Var.n) {
                    return 2;
                }
                return i != xt6Var.r ? 4 : 3;
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (i == notificationsSettingsActivity.O || i == notificationsSettingsActivity.Q || i == notificationsSettingsActivity.W || i == notificationsSettingsActivity.K || i == notificationsSettingsActivity.R || i == notificationsSettingsActivity.I || i == notificationsSettingsActivity.y || i == notificationsSettingsActivity.r) {
                    return 0;
                }
                i11 = notificationsSettingsActivity.inappSoundRow;
                if (i != i11) {
                    i12 = notificationsSettingsActivity.inappVibrateRow;
                    if (i != i12 && i != notificationsSettingsActivity.x) {
                        i13 = notificationsSettingsActivity.inappPreviewRow;
                        if (i != i13) {
                            i14 = notificationsSettingsActivity.contactJoinedRow;
                            if (i != i14) {
                                i15 = notificationsSettingsActivity.pinnedMessageRow;
                                if (i != i15 && i != notificationsSettingsActivity.w) {
                                    i16 = notificationsSettingsActivity.badgeNumberMutedRow;
                                    if (i != i16) {
                                        i17 = notificationsSettingsActivity.badgeNumberMessagesRow;
                                        if (i != i17) {
                                            i18 = notificationsSettingsActivity.badgeNumberShowRow;
                                            if (i != i18) {
                                                i19 = notificationsSettingsActivity.inappPriorityRow;
                                                if (i != i19) {
                                                    i20 = notificationsSettingsActivity.inchatSoundRow;
                                                    if (i != i20 && i != notificationsSettingsActivity.T) {
                                                        i21 = notificationsSettingsActivity.accountsAllRow;
                                                        if (i != i21) {
                                                            i22 = notificationsSettingsActivity.resetNotificationsRow;
                                                            if (i == i22) {
                                                                return 2;
                                                            }
                                                            i23 = notificationsSettingsActivity.privateRow;
                                                            if (i != i23) {
                                                                i24 = notificationsSettingsActivity.groupRow;
                                                                if (i != i24) {
                                                                    i25 = notificationsSettingsActivity.channelsRow;
                                                                    if (i != i25) {
                                                                        i26 = notificationsSettingsActivity.storiesRow;
                                                                        if (i != i26) {
                                                                            i27 = notificationsSettingsActivity.reactionsRow;
                                                                            if (i != i27) {
                                                                                if (i == notificationsSettingsActivity.N || i == notificationsSettingsActivity.H || i == notificationsSettingsActivity.P || i == notificationsSettingsActivity.V || i == notificationsSettingsActivity.J || i == notificationsSettingsActivity.S || i == notificationsSettingsActivity.X) {
                                                                                    return 4;
                                                                                }
                                                                                return i != notificationsSettingsActivity.s ? 5 : 6;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            return 3;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return 1;
            case 8:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                i28 = passcodeActivity.fingerprintRow;
                if (i != i28 && i != passcodeActivity.R && i != passcodeActivity.O && i != passcodeActivity.N) {
                    i29 = passcodeActivity.changePasscodeRow;
                    if (i != i29) {
                        i30 = passcodeActivity.autoLockRow;
                        if (i != i30) {
                            i31 = passcodeActivity.disablePasscodeRow;
                            if (i != i31) {
                                if (i == passcodeActivity.L || i == passcodeActivity.S || i == passcodeActivity.K || i == passcodeActivity.P) {
                                    return 2;
                                }
                                if (i == passcodeActivity.Q || i == passcodeActivity.M) {
                                    return 3;
                                }
                                if (i == 0) {
                                    return 4;
                                }
                            }
                        }
                    }
                    return 1;
                }
                return 0;
            case 9:
                return 0;
            case 10:
                ko8 ko8Var = (ko8) obj;
                return (i == ko8Var.H || i == ko8Var.I) ? 1 : 0;
            case 11:
                so8 so8Var = (so8) obj;
                ArrayList arrayList = so8Var.f;
                if (so8Var.c0) {
                    return 2;
                }
                if (so8Var.N == null) {
                    if (arrayList.isEmpty()) {
                        return i == so8Var.n.size() ? 4 : 3;
                    }
                    if (i >= arrayList.size()) {
                        return 1;
                    }
                }
                return 0;
            case 12:
                return 0;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (i == proxyListActivity.f || i == proxyListActivity.s) {
                    return 0;
                }
                i32 = proxyListActivity.proxyAddRow;
                if (i == i32 || i == proxyListActivity.H) {
                    return 1;
                }
                i33 = proxyListActivity.useProxyRow;
                if (i == i33 || i == proxyListActivity.w) {
                    return 3;
                }
                if (i == proxyListActivity.h) {
                    return 2;
                }
                if (i != proxyListActivity.x) {
                    return (i < proxyListActivity.n || i >= proxyListActivity.r) ? 4 : 5;
                }
                return 6;
            case 14:
                return i != 0 ? 0 : 1;
            case 15:
            default:
                return super.d(i);
            case 16:
                return i != ((ArrayList) obj).size() ? 0 : 1;
            case 17:
                return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:229:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x06a1  */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        boolean z;
        String i0;
        int i2;
        int i3;
        int i4;
        int i5;
        String M0;
        int i6;
        int i7;
        aw3 o;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        String M02;
        int i22;
        int i23;
        aw3 o2;
        int i24;
        boolean z2;
        boolean z3;
        int i25;
        boolean z4;
        int i26;
        String str;
        CharSequence charSequence;
        int i27;
        int i28;
        String M03;
        int i29;
        CharSequence c;
        int i30;
        boolean a;
        CharSequence charSequence2;
        int i31;
        b3c b3cVar;
        int i32;
        TextView textView;
        n3d n3dVar;
        byte b = this.c;
        Object obj = this.d;
        char c2 = 4;
        Object obj2 = this.e;
        r8 = false;
        r8 = false;
        boolean z5 = false;
        int i33 = 0;
        int i34 = 0;
        r8 = false;
        boolean z6 = false;
        boolean z7 = true;
        switch (b) {
            case 0:
                Context context = (Context) obj;
                y92 y92Var = (y92) obj2;
                boolean z8 = y92Var.t0;
                lwc lwcVar = y92Var.b1;
                lwc lwcVar2 = y92Var.c1;
                f6c f6cVar = y92Var.c;
                boolean z9 = y92Var.M;
                int i35 = co9Var.f;
                View view = co9Var.a;
                if (i35 != 0) {
                    if (i35 != 6) {
                        if (i35 != 2) {
                            if (i35 != 3) {
                                if (i35 != 9) {
                                    if (i35 == 10) {
                                        lx8 lx8Var = (lx8) view;
                                        lx8Var.setDivider(false);
                                        if (i == y92Var.Q0) {
                                            lx8Var.a(on6.M0(2131746730, null), on6.M0(2131746729, null), tw5.c, R.drawable.filled_poll_view_24, !y92Var.p0);
                                        } else {
                                            if (i == y92Var.U0) {
                                                lx8Var.a(on6.M0(2131746755, null), on6.M0(2131746754, null), tw5.f, R.drawable.filled_poll_multiple_24, y92Var.q0);
                                            } else if (i == y92Var.S0) {
                                                lx8Var.a(on6.M0(2131746753, null), on6.M0(2131746752, null), tw5.w, R.drawable.filled_poll_revote_24, y92Var.j0);
                                            } else if (i == y92Var.R0) {
                                                lx8Var.a(on6.M0(2131746757, null), on6.M0(2131746756, null), tw5.s, R.drawable.filled_poll_add_24, y92Var.l0);
                                            } else if (i == y92Var.T0) {
                                                lx8Var.a(on6.M0(2131746728, null), on6.M0(2131746727, null), tw5.h, R.drawable.filled_poll_shuffle_24, y92Var.k0);
                                            } else if (i == y92Var.V0) {
                                                lx8Var.a(on6.M0(2131746732, null), on6.M0(2131746731, null), tw5.n, R.drawable.filled_poll_correct_24, y92Var.r0);
                                            } else if (i == lwcVar2.b) {
                                                lx8Var.a(on6.M0(2131746743, null), on6.M0(2131746742, null), tw5.e, R.drawable.filled_location, lwcVar2.a);
                                            } else if (i == lwcVar.b) {
                                                lx8Var.a(on6.M0(2131746735, null), on6.M0(2131746734, null), tw5.d, R.drawable.msg_folders_groups, lwcVar.a);
                                            } else if (i == y92Var.W0) {
                                                lx8Var.a(on6.M0(2131746741, null), on6.M0(2131746740, null), tw5.r, R.drawable.filled_poll_deadline_24, (y92Var.m0 == 0 && y92Var.n0 == 0) ? false : true);
                                                lx8Var = lx8Var;
                                                lx8Var.setDivider((y92Var.m0 == 0 && y92Var.n0 == 0) ? false : true);
                                            }
                                            lx8Var = lx8Var;
                                        }
                                        if (i == y92Var.V0) {
                                            lx8Var.getCheckBox().a.a(z8, false);
                                            break;
                                        } else if (i == y92Var.R0) {
                                            Switch checkBox = lx8Var.getCheckBox();
                                            if (!y92Var.r0 && !y92Var.p0) {
                                                z7 = false;
                                            }
                                            checkBox.a.a(z7, false);
                                            break;
                                        } else {
                                            lx8Var.getCheckBox().a.a(false, false);
                                            break;
                                        }
                                    }
                                } else {
                                    view.requestLayout();
                                    break;
                                }
                            } else {
                                b3c b3cVar2 = (b3c) view;
                                if (i == y92Var.a1) {
                                    String M04 = on6.M0(2131746751, null);
                                    ArrayList arrayList = y92Var.e1;
                                    if (arrayList.isEmpty()) {
                                        i0 = on6.M0(2131745415, null);
                                        z = false;
                                    } else {
                                        z = false;
                                        i0 = arrayList.size() == 1 ? on6.i0(2131750475, (String) arrayList.get(0)) : on6.G(arrayList.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                                    }
                                    b3cVar2.q(M04, i0, z, true);
                                    break;
                                } else if (i == y92Var.X0) {
                                    y92Var.i0(b3cVar2, false);
                                    break;
                                } else {
                                    b3cVar2.g(-1, j6c.Rl);
                                    Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                                    Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                                    int u0 = j6c.u0(j6c.H6, f6cVar);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
                                    drawable2.setColorFilter(new PorterDuffColorFilter(j6c.u0(j6c.e7, f6cVar), mode));
                                    y92Var.D1 = drawable;
                                    y92Var.E1 = drawable2;
                                    b3cVar2.p(on6.M0(z9 ? 2131743588 : 2131754464, null), new pq2(drawable, drawable2), false);
                                    b3cVar2.y = 20;
                                    b3cVar2.s = 58;
                                    break;
                                }
                            }
                        } else {
                            r3c r3cVar = (r3c) view;
                            r3cVar.setFixedSize(0);
                            new pq2(new ColorDrawable(j6c.u0(j6c.U6, f6cVar)), j6c.W0(context, R.drawable.greydivider_bottom, j6c.V6)).x = true;
                            if (i == y92Var.F0) {
                                r3cVar.setText(on6.M0(2131754465, null));
                                break;
                            } else if (i == y92Var.M0) {
                                r3cVar.setFixedSize(12);
                                r3cVar.setText(null);
                                break;
                            } else {
                                int i36 = y92Var.b0 - y92Var.e0;
                                if (i36 <= 0) {
                                    r3cVar.setText(on6.M0(z9 ? 2131743628 : 2131754462, null));
                                    break;
                                } else if (z9) {
                                    r3cVar.setText(on6.H(',', "TodoNewTaskInfo", i36));
                                    break;
                                } else if (i == y92Var.Z0) {
                                    r3cVar.setText(on6.M0(2131746744, null));
                                    break;
                                } else {
                                    r3cVar.setText(on6.a0(null, null, 2131754463, on6.G(i36, "Option", new Object[0])));
                                    break;
                                }
                            }
                        }
                    } else {
                        f3c f3cVar = (f3c) view;
                        if (i == y92Var.N0) {
                            f3cVar.f(on6.M0(2131743613, null), y92Var.u0, y92Var.O0 != -1);
                            f3cVar.e(null, true);
                            break;
                        } else if (i == y92Var.O0) {
                            f3cVar.f(on6.M0(2131743612, null), y92Var.v0, false);
                            f3cVar.e(null, true);
                            break;
                        } else if (i == y92Var.Y0) {
                            f3cVar.f(on6.M0(2131746745, null), y92Var.o0, false);
                            f3cVar.e(null, true);
                            break;
                        }
                    }
                } else {
                    qq5 qq5Var = (qq5) view;
                    if (i == y92Var.A0) {
                        qq5Var.getTextView().setGravity(19);
                        qq5Var.setText(on6.M0(z9 ? 2131743574 : 2131746771, null));
                        break;
                    } else if (i == y92Var.D0) {
                        qq5Var.getTextView().setGravity(19);
                        qq5Var.setText(on6.M0(2131754466, null));
                        break;
                    } else {
                        qq5Var.getTextView().setGravity((on6.a0 ? 5 : 3) | 16);
                        if (i == y92Var.H0) {
                            if (z8) {
                                qq5Var.setText(on6.M0(2131746053, null));
                                break;
                            } else {
                                qq5Var.setText(on6.M0(z9 ? 2131743592 : 2131754231, null));
                                break;
                            }
                        } else if (i == y92Var.L0) {
                            qq5Var.setText(on6.M0(2131745093, null));
                            break;
                        }
                    }
                }
                break;
            case 1:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj2;
                int i37 = dataAutoDownloadActivity.f;
                aw3 aw3Var = dataAutoDownloadActivity.K;
                int i38 = co9Var.f;
                View view2 = co9Var.a;
                if (i38 != 0) {
                    if (i38 != 2) {
                        if (i38 != 3) {
                            if (i38 != 4) {
                                if (i38 == 5) {
                                    r3c r3cVar2 = (r3c) view2;
                                    if (i == dataAutoDownloadActivity.x) {
                                        r3cVar2.setText(on6.M0(2131753829, null));
                                        r3cVar2.setFixedSize(0);
                                        r3cVar2.setImportantForAccessibility(1);
                                        break;
                                    } else if (i == dataAutoDownloadActivity.n) {
                                        if (dataAutoDownloadActivity.r == -1) {
                                            if (i37 == 0) {
                                                r3cVar2.setText(on6.M0(2131753809, null));
                                            } else if (i37 == 1) {
                                                r3cVar2.setText(on6.M0(2131753804, null));
                                            } else if (i37 == 2) {
                                                r3cVar2.setText(on6.M0(2131753807, null));
                                            }
                                            r3cVar2.setImportantForAccessibility(1);
                                            break;
                                        } else {
                                            r3cVar2.setText(null);
                                            r3cVar2.setFixedSize(12);
                                            r3cVar2.setImportantForAccessibility(4);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                g38 g38Var = (g38) view2;
                                g38Var.setDrawLine(true);
                                i3 = dataAutoDownloadActivity.photosRow;
                                if (i == i3) {
                                    M0 = on6.M0(2131753803, null);
                                    i6 = 1;
                                } else {
                                    i4 = dataAutoDownloadActivity.videosRow;
                                    if (i == i4) {
                                        M0 = on6.M0(2131753792, null);
                                        i6 = 4;
                                    } else {
                                        i5 = dataAutoDownloadActivity.storiesRow;
                                        if (i == i5) {
                                            M0 = on6.M0(2131753795, null);
                                            g38Var.setDrawLine(false);
                                            i6 = -1;
                                        } else {
                                            M0 = on6.M0(2131753824, null);
                                            i6 = 8;
                                        }
                                    }
                                }
                                if (i37 == 0) {
                                    i14 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = bw3.q(i14).n();
                                } else if (i37 == 1) {
                                    i8 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = bw3.q(i8).p();
                                } else {
                                    i7 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = bw3.q(i7).o();
                                }
                                long j = o.b[bw3.x(i6)];
                                StringBuilder sb = new StringBuilder();
                                i9 = dataAutoDownloadActivity.storiesRow;
                                if (i != i9) {
                                    i10 = 0;
                                    int i39 = 0;
                                    while (true) {
                                        int[] iArr = o.a;
                                        if (i39 < iArr.length) {
                                            if ((iArr[i39] & i6) != 0) {
                                                if (sb.length() != 0) {
                                                    sb.append(", ");
                                                }
                                                if (i39 == 0) {
                                                    sb.append(on6.M0(2131753827, null));
                                                } else if (i39 == 1) {
                                                    sb.append(on6.M0(2131753800, null));
                                                } else if (i39 == 2) {
                                                    sb.append(on6.M0(2131753821, null));
                                                } else if (i39 == 3) {
                                                    sb.append(on6.M0(2131753828, null));
                                                }
                                                i10++;
                                            }
                                            i39++;
                                        } else if (i10 == 4) {
                                            sb.setLength(0);
                                            i12 = dataAutoDownloadActivity.photosRow;
                                            if (i == i12) {
                                                sb.append(on6.M0(2131753812, null));
                                            } else {
                                                sb.append(on6.a0("AutoDownloadUpToOnAllChats", null, 2131753793, cm.j0(j, false, false)));
                                            }
                                        } else if (i10 == 0) {
                                            sb.append(on6.M0(2131753814, null));
                                        } else {
                                            i11 = dataAutoDownloadActivity.photosRow;
                                            sb = i == i11 ? new StringBuilder(on6.a0("AutoDownloadOnFor", null, 2131753811, sb.toString())) : new StringBuilder(on6.a0("AutoDownloadOnUpToFor", null, 2131753806, cm.j0(j, false, false), sb.toString()));
                                        }
                                    }
                                } else if (o.e) {
                                    sb = new StringBuilder(on6.a0("AutoDownloadOn", null, 2131753813, sb.toString()));
                                    i10 = 1;
                                } else {
                                    sb = new StringBuilder(on6.a0("AutoDownloadOff", null, 2131753814, sb.toString()));
                                    i10 = 0;
                                }
                                if (dataAutoDownloadActivity.h) {
                                    g38Var.setChecked(i10 != 0);
                                }
                                boolean z10 = i10 != 0;
                                i13 = dataAutoDownloadActivity.storiesRow;
                                g38Var.b(M0, sb, 0, z10, 0, true, i != i13, false);
                                break;
                            }
                        } else {
                            dataAutoDownloadActivity.y0((o4b) view2);
                            break;
                        }
                    } else {
                        qq5 qq5Var2 = (qq5) view2;
                        if (i == dataAutoDownloadActivity.r) {
                            qq5Var2.setText(on6.M0(2131753825, null));
                            break;
                        } else if (i == dataAutoDownloadActivity.w) {
                            qq5Var2.setText(on6.M0(2131753794, null));
                            break;
                        }
                    }
                } else {
                    f3c f3cVar2 = (f3c) view2;
                    i2 = dataAutoDownloadActivity.autoDownloadRow;
                    if (i == i2) {
                        f3cVar2.setDrawCheckRipple(true);
                        f3cVar2.f(on6.M0(2131753816, null), aw3Var.g, false);
                        f3cVar2.setTag(Integer.valueOf(aw3Var.g ? j6c.Z5 : j6c.Y5));
                        m7c.h(aw3Var.g ? j6c.Z5 : j6c.Y5, null, f3cVar2);
                        break;
                    }
                }
                break;
            case 2:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj2;
                int i40 = co9Var.f;
                View view3 = co9Var.a;
                switch (i40) {
                    case 1:
                        z4c z4cVar = (z4c) view3;
                        z4cVar.setCanDisable(false);
                        m7c.X(z4cVar.getTextView(), j6c.A6, null);
                        i15 = dataSettingsActivity.useLessDataForCallsRow;
                        if (i == i15) {
                            z4cVar.setIcon(0);
                            int i41 = ep7.e1().getInt("VoipDataSaving", u5d.c());
                            z4cVar.c(on6.M0(2131742747, null), i41 != 0 ? i41 != 1 ? i41 != 2 ? i41 != 3 ? null : on6.M0(2131743315, null) : on6.M0(2131743318, null) : on6.M0(2131743316, null) : on6.M0(2131743317, null), dataSettingsActivity.Y, true);
                            dataSettingsActivity.Y = false;
                            break;
                        } else {
                            i16 = dataSettingsActivity.proxyRow;
                            if (i == i16) {
                                z4cVar.setIcon(0);
                                z4cVar.b(on6.M0(2131746207, null), false);
                                break;
                            } else {
                                i17 = dataSettingsActivity.resetDownloadRow;
                                if (i == i17) {
                                    z4cVar.setIcon(0);
                                    z4cVar.setCanDisable(true);
                                    m7c.X(z4cVar.getTextView(), j6c.j7, null);
                                    z4cVar.b(on6.M0(2131745714, null), false);
                                    break;
                                } else {
                                    i18 = dataSettingsActivity.clearDraftsRow;
                                    if (i == i18) {
                                        z4cVar.setIcon(0);
                                        z4cVar.b(on6.M0(2131746449, null), false);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 2:
                        qq5 qq5Var3 = (qq5) view3;
                        if (i == dataSettingsActivity.d) {
                            qq5Var3.setText(on6.M0(2131753753, null));
                            break;
                        } else if (i == 0) {
                            qq5Var3.setText(on6.M0(2131751635, null));
                            break;
                        } else if (i == dataSettingsActivity.Q) {
                            qq5Var3.setText(on6.M0(2131752571, null));
                            break;
                        } else if (i == dataSettingsActivity.S) {
                            qq5Var3.setText(on6.M0(2131746217, null));
                            break;
                        } else if (i == dataSettingsActivity.y) {
                            qq5Var3.setText(on6.M0(2131743958, null));
                            break;
                        } else if (i == dataSettingsActivity.M) {
                            qq5Var3.setText(on6.M0(2131753750, null));
                            break;
                        } else if (i == dataSettingsActivity.V) {
                            qq5Var3.setText(on6.M0(2131745522, null));
                            break;
                        }
                        break;
                    case 3:
                        f3c f3cVar3 = (f3c) view3;
                        if (i == dataSettingsActivity.H) {
                            f3cVar3.f(on6.M0(2131751103, null), hwa.w0, dataSettingsActivity.J != -1);
                            break;
                        } else if (i != dataSettingsActivity.I) {
                            if (i == dataSettingsActivity.K) {
                                f3cVar3.f("(beta only) Show MKV as Video", hwa.y0, true);
                                break;
                            } else if (i == dataSettingsActivity.J) {
                                f3cVar3.f("(beta only) Stream All Videos", hwa.x0, false);
                                break;
                            } else if (i == dataSettingsActivity.N) {
                                String M05 = on6.M0(2131753751, null);
                                boolean z11 = hwa.a;
                                f3cVar3.f(M05, fk6.e(2048), true);
                                break;
                            } else if (i == dataSettingsActivity.O) {
                                String M06 = on6.M0(2131753749, null);
                                boolean z12 = hwa.a;
                                f3cVar3.f(M06, fk6.e(1024), false);
                                break;
                            }
                        }
                        break;
                    case 4:
                        r3c r3cVar3 = (r3c) view3;
                        if (i == dataSettingsActivity.L) {
                            r3cVar3.setText(on6.M0(2131751117, null));
                            break;
                        }
                        break;
                    case 5:
                        g38 g38Var2 = (g38) view3;
                        i19 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i == i19) {
                            M03 = on6.M0(2131745523, null);
                            y9a y9aVar = kkf.a;
                            i31 = ((e) dataSettingsActivity).currentAccount;
                            c = y9aVar.c(i31);
                            a = kkf.a.a();
                        } else {
                            i20 = dataSettingsActivity.saveToGalleryGroupsRow;
                            if (i == i20) {
                                M03 = on6.M0(2131745530, null);
                                y9a y9aVar2 = kkf.b;
                                i30 = ((e) dataSettingsActivity).currentAccount;
                                c = y9aVar2.c(i30);
                                a = kkf.b.a();
                            } else {
                                i21 = dataSettingsActivity.saveToGalleryChannelsRow;
                                if (i == i21) {
                                    M03 = on6.M0(2131745532, null);
                                    y9a y9aVar3 = kkf.c;
                                    i29 = ((e) dataSettingsActivity).currentAccount;
                                    c = y9aVar3.c(i29);
                                    z3 = kkf.c.a();
                                    z2 = false;
                                    str = M03;
                                    charSequence = c;
                                    o2 = null;
                                    if (o2 == null) {
                                        long[] jArr = o2.b;
                                        StringBuilder sb2 = new StringBuilder();
                                        int i42 = 0;
                                        boolean z13 = false;
                                        int i43 = 0;
                                        boolean z14 = false;
                                        boolean z15 = false;
                                        while (true) {
                                            int[] iArr2 = o2.a;
                                            char c3 = c2;
                                            boolean z16 = z13;
                                            if (i42 < iArr2.length) {
                                                if (!z13) {
                                                    z16 = z13;
                                                    if ((iArr2[i42] & 1) != 0) {
                                                        i43++;
                                                        z16 = true;
                                                    }
                                                }
                                                if (!z14 && (iArr2[i42] & 4) != 0) {
                                                    i43++;
                                                    z14 = true;
                                                }
                                                if (!z15 && (iArr2[i42] & 8) != 0) {
                                                    i43++;
                                                    z15 = true;
                                                }
                                                i42++;
                                                c2 = c3;
                                                z13 = z16;
                                                z14 = z14;
                                                z15 = z15;
                                            } else {
                                                if (!o2.g || i43 == 0) {
                                                    sb2.append(on6.M0(2131747807, null));
                                                } else {
                                                    if (z13) {
                                                        sb2.append(on6.M0(2131753802, null));
                                                    }
                                                    if (z14) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(on6.M0(2131753791, null));
                                                        sb2.append(String.format(" (%1$s)", cm.j0(jArr[1], true, false)));
                                                    }
                                                    if (z15) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(on6.M0(2131753823, null));
                                                        sb2.append(String.format(" (%1$s)", cm.j0(jArr[bw3.x(8)], true, false)));
                                                    }
                                                }
                                                if ((z13 || z14 || z15) && z3) {
                                                    z6 = true;
                                                }
                                                z3 = z6;
                                                charSequence2 = sb2;
                                            }
                                        }
                                    } else {
                                        charSequence2 = charSequence;
                                    }
                                    g38Var2.setAnimationsEnabled(true);
                                    g38Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    break;
                                } else {
                                    if (i == dataSettingsActivity.e) {
                                        M02 = on6.M0(2131742303, null);
                                        i27 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = bw3.q(i27).Q.g;
                                        i28 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = bw3.q(i28).n();
                                    } else if (i == dataSettingsActivity.h) {
                                        M02 = on6.M0(2131742305, null);
                                        i25 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = bw3.q(i25).R.g;
                                        i26 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = bw3.q(i26).p();
                                    } else {
                                        M02 = on6.M0(2131742304, null);
                                        i22 = ((e) dataSettingsActivity).currentAccount;
                                        boolean z17 = bw3.q(i22).S.g;
                                        i23 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = bw3.q(i23).o();
                                        i24 = dataSettingsActivity.resetDownloadRow;
                                        z2 = i24 >= 0;
                                        z3 = z17;
                                        str = M02;
                                        charSequence = null;
                                        if (o2 == null) {
                                        }
                                        g38Var2.setAnimationsEnabled(true);
                                        g38Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    }
                                    z3 = z4;
                                    z2 = true;
                                    str = M02;
                                    charSequence = null;
                                    if (o2 == null) {
                                    }
                                    g38Var2.setAnimationsEnabled(true);
                                    g38Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                }
                            }
                        }
                        z3 = a;
                        z2 = true;
                        str = M03;
                        charSequence = c;
                        o2 = null;
                        if (o2 == null) {
                        }
                        g38Var2.setAnimationsEnabled(true);
                        g38Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                        break;
                    case 6:
                        b3c b3cVar3 = (b3c) view3;
                        if (i == dataSettingsActivity.s) {
                            if (dataSettingsActivity.a0) {
                                b3cVar3.r(on6.M0(2131744340, null), "", false, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                b3cVar = b3cVar3;
                                b3cVar.h(45, true, dataSettingsActivity.Z);
                            } else {
                                b3cVar = b3cVar3;
                                String M07 = on6.M0(2131744340, null);
                                long j2 = dataSettingsActivity.b0;
                                b3cVar.r(M07, j2 <= 0 ? "" : cm.j0(j2, false, false), true, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                b3cVar.h(45, false, dataSettingsActivity.Z);
                            }
                            dataSettingsActivity.Z = false;
                        } else {
                            b3cVar = b3cVar3;
                            if (i == dataSettingsActivity.w) {
                                i32 = ((e) dataSettingsActivity).currentAccount;
                                rjb c4 = rjb.c(i32);
                                b3cVar.r(on6.M0(2131747973, null), cm.j0(c4.e(2, 6) + c4.e(1, 6) + c4.e(0, 6) + c4.d(2, 6) + c4.d(1, 6) + c4.d(0, 6), false, false), true, R.drawable.msg_filled_datausage, -11154873, -14175180, false);
                            } else {
                                if (i == dataSettingsActivity.n) {
                                    String absolutePath = ((File) dataSettingsActivity.c.get(0)).getAbsolutePath();
                                    if (!TextUtils.isEmpty(hwa.d0)) {
                                        int size = dataSettingsActivity.c.size();
                                        while (true) {
                                            if (i34 < size) {
                                                String absolutePath2 = ((File) dataSettingsActivity.c.get(i34)).getAbsolutePath();
                                                if (absolutePath2.startsWith(hwa.d0)) {
                                                    absolutePath = absolutePath2;
                                                } else {
                                                    i34++;
                                                }
                                            }
                                        }
                                    }
                                    b3cVar.r(on6.M0(2131744344, null), on6.M0((absolutePath == null || absolutePath.contains("/storage/emulated/")) ? 2131748873 : 2131745444, null), true, R.drawable.msg_filled_sdcard, -1007845, -1996271, false);
                                }
                                b3cVar = b3cVar;
                            }
                        }
                        b3cVar.setOffsetFromImage(64);
                        break;
                }
            case 3:
                un4 un4Var = (un4) co9Var.a;
                int id = un4Var.b != null ? un4Var.getId() : -1;
                sn4 sn4Var = (sn4) ((wn4) obj2).h.get(i);
                un4Var.b = sn4Var;
                un4Var.e = i;
                un4Var.setContentDescription(sn4Var.b);
                un4Var.requestLayout();
                boolean z18 = un4Var.n;
                sn4 sn4Var2 = un4Var.b;
                if (z18 != (sn4Var2 != null && sn4Var2.g)) {
                    cn.release(un4Var, un4Var.r);
                    cn.release(un4Var, un4Var.S);
                    cn.release(un4Var, un4Var.U);
                    cn.release(un4Var, un4Var.W);
                    if (un4Var.p0) {
                        un4Var.r = cn.update(un4Var.b.g ? 26 : 0, un4Var, un4Var.r, un4Var.s);
                        un4Var.S = cn.update(un4Var.b.g ? 26 : 0, un4Var, un4Var.S, un4Var.T);
                        un4Var.U = cn.update(un4Var.b.g ? 26 : 0, un4Var, un4Var.U, un4Var.V);
                        un4Var.W = cn.update(un4Var.b.g ? 26 : 0, un4Var, un4Var.W, un4Var.a0);
                    }
                    un4Var.n = un4Var.b.g;
                }
                if (id != un4Var.getId()) {
                    un4Var.o0 = un4Var.b.f ? 1.0f : 0.0f;
                    break;
                }
                break;
            case 4:
                Activity activity = (Activity) obj;
                dz0 dz0Var = (dz0) co9Var.a;
                so4 so4Var = (so4) obj2;
                ArrayList arrayList2 = so4Var.u1;
                ArrayList arrayList3 = so4Var.t1;
                if (i < arrayList3.size()) {
                    m7c.s(dz0Var.getImageView(), j6c.D5, null, PorterDuff.Mode.MULTIPLY);
                    ko7 ko7Var = (ko7) arrayList3.get(i);
                    m7c.X(dz0Var.getTextView(), j6c.d5, null);
                    int i44 = ko7Var.g;
                    int i45 = ep7.A5;
                    int i46 = i44 & 31;
                    dz0Var.a(ug7.H5(m14.m(ko7Var.b, dz0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), ko7Var.c, dz0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new kv4(so4Var.getContext(), i46 == 3 ? R.drawable.msg_openprofile : ((i44 & 64) == 0 || i46 != 31) ? i46 == 8 ? R.drawable.msg_channel : i46 == 4 ? R.drawable.msg_groups : i46 == 1 ? R.drawable.msg_contacts : i46 == 16 ? R.drawable.msg_bots : R.drawable.msg_folders : R.drawable.msg_markunread, ko7Var.m), false);
                    dz0Var.getTextView().setEmojiColor(j6c.u0(j6c.xi, so4Var.K0));
                    for (int i47 = 0; i47 < arrayList2.size(); i47++) {
                        if (!ko7Var.a(k5.a(so4Var.a), ((Long) arrayList2.get(i47)).longValue())) {
                            z7 = false;
                        }
                    }
                    dz0Var.setChecked(z7);
                    break;
                } else {
                    dz0Var.getImageView().setColorFilter((ColorFilter) null);
                    Drawable drawable3 = activity.getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable4 = activity.getResources().getDrawable(R.drawable.poll_add_plus);
                    ImageView imageView = dz0Var.getImageView();
                    int i48 = j6c.H6;
                    PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                    m7c.x(imageView, drawable3, i48, null, mode2);
                    m7c.x(dz0Var.getImageView(), drawable4, j6c.e7, null, mode2);
                    pq2 pq2Var = new pq2(drawable3, drawable4);
                    m7c.X(dz0Var.getTextView(), j6c.k6, null);
                    dz0Var.a(on6.M0(2131751675, null), 0, pq2Var, false);
                    break;
                }
                break;
            case 5:
                View view4 = co9Var.a;
                ts4 ts4Var = (ts4) ((bt4) obj2).I.get(i);
                int i49 = ts4Var.b;
                to toVar = ts4Var.f;
                String str2 = ts4Var.a;
                int F = wz8.F(i49);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            at4 at4Var = (at4) view4;
                            at4Var.f = str2.toString();
                            at4Var.d = ((Float) toVar.get(null)).floatValue();
                            at4Var.b = ts4Var.d;
                            at4Var.c = ts4Var.e;
                            at4Var.e = toVar;
                            at4Var.invalidate();
                            break;
                        }
                    } else {
                        qq5 qq5Var4 = (qq5) view4;
                        qq5Var4.setTextColor(j6c.v0(null, j6c.F6, false));
                        qq5Var4.setText(str2);
                        break;
                    }
                } else {
                    nd ndVar = (nd) view4;
                    ndVar.setTextColor(j6c.v0(null, j6c.d5, false));
                    ndVar.a(0, str2);
                    break;
                }
                break;
            case 6:
                xt6 xt6Var = (xt6) obj2;
                int i50 = co9Var.f;
                View view5 = co9Var.a;
                if (i50 != 0) {
                    if (i50 != 1) {
                        if (i50 != 3) {
                            if (i50 == 4) {
                                r3c r3cVar4 = (r3c) view5;
                                if (i == xt6Var.s) {
                                    r3cVar4.setText(on6.M0(2131748424, null));
                                    break;
                                }
                            }
                        } else {
                            z4c z4cVar2 = (z4c) view5;
                            if (i == xt6Var.r) {
                                m7c.X(z4cVar2.getTextView(), j6c.j7, null);
                                z4cVar2.b(on6.M0(2131748423, null), false);
                                break;
                            }
                        }
                    } else {
                        m3c m3cVar = (m3c) view5;
                        if (i == xt6Var.c) {
                            m3cVar.b(R.drawable.msg_contact_add, on6.M0(2131754461, null), on6.M0(2131754460, null), true);
                            break;
                        } else if (i == xt6Var.d) {
                            m3cVar.b(R.drawable.msg_permissions, on6.M0(2131745119, null), on6.M0(2131745118, null), true);
                            break;
                        } else if (i == xt6Var.e) {
                            m3cVar.b(R.drawable.msg_clearcache, on6.M0(2131752057, null), on6.M0(2131752053, null), true);
                            break;
                        } else if (i == xt6Var.f) {
                            m3cVar.b(R.drawable.msg_newphone, on6.M0(2131752512, null), on6.M0(2131752511, null), true);
                            break;
                        } else if (i == xt6Var.h) {
                            m3cVar.b(R.drawable.msg_help, on6.M0(2131751742, null), on6.M0(2131751741, null), false);
                            break;
                        }
                    }
                } else {
                    qq5 qq5Var5 = (qq5) view5;
                    if (i == 0) {
                        qq5Var5.setText(on6.M0(2131754255, null));
                        break;
                    }
                }
                break;
            case 7:
                G(co9Var, i);
                break;
            case 8:
                H(co9Var, i);
                break;
            case 9:
                vo8 vo8Var = (vo8) co9Var.a;
                fn8 fn8Var = (fn8) obj2;
                vo8Var.setAlbumsCount(fn8Var.n);
                while (true) {
                    byte b2 = fn8Var.n;
                    if (i33 >= b2) {
                        vo8Var.requestLayout();
                        break;
                    } else {
                        int i51 = (b2 * i) + i33;
                        if (i51 < fn8Var.d.size()) {
                            vo8Var.a(i33, (f07) fn8Var.d.get(i51));
                        } else {
                            vo8Var.a(i33, null);
                        }
                        i33++;
                    }
                }
            case 10:
                I(co9Var, i);
                break;
            case 11:
                J(co9Var, i);
                break;
            case 12:
                K(co9Var, i);
                break;
            case 13:
                L(co9Var, i);
                break;
            case 14:
                j1b j1bVar = (j1b) obj2;
                int i52 = co9Var.f;
                if (i52 == 0) {
                    ((g1b) co9Var.a).setDialog(j1b.x0(i - 1));
                    break;
                } else if (i52 == 1 && (textView = j1bVar.n1) != null) {
                    textView.setText(on6.a0("SharingLiveLocationTitle", null, 2131744990, on6.G(jp6.g(), "Chats", new Object[0])));
                    break;
                }
                break;
            case 15:
                M(co9Var, i);
                break;
            case 16:
                ArrayList arrayList4 = (ArrayList) obj2;
                if (co9Var.f == 0) {
                    yk3 yk3Var = (yk3) co9Var.a;
                    yk3Var.v2 = i != arrayList4.size() - 1;
                    yk3Var.setDialog((tk3) arrayList4.get(i));
                    break;
                }
                break;
            default:
                m3d m3dVar = (m3d) co9Var.a;
                o3d o3dVar = (o3d) obj2;
                l3d l3dVar = (l3d) o3dVar.h.get(i);
                m3dVar.a = l3dVar;
                m3dVar.setContentDescription(l3dVar.b);
                m3dVar.setAlpha(1.0f);
                m3dVar.requestLayout();
                if (o3dVar.q0 && (n3dVar = o3dVar.H) != null && n3dVar.q(i)) {
                    z5 = true;
                }
                m3dVar.setReordering(z5);
                break;
        }
    }

    @Override // gn9
    public final void w(co9 co9Var, int i, List list) {
        int i2;
        boolean contains;
        switch (this.c) {
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.I;
                int i3 = co9Var.f;
                View view = co9Var.a;
                if (i3 == 5 && !list.isEmpty()) {
                    hd9 hd9Var = (hd9) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.J.get(i - proxyListActivity.n))) != hd9Var.h) {
                        hd9Var.h = contains;
                        hd9Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        hd9Var.a(!arrayList.isEmpty(), true);
                        break;
                    }
                } else if (co9Var.f != 3 || !list.contains(0)) {
                    t(co9Var, i);
                    break;
                } else {
                    f3c f3cVar = (f3c) view;
                    i2 = proxyListActivity.useProxyRow;
                    if (i != i2) {
                        if (i == proxyListActivity.w) {
                            f3cVar.setChecked(hwa.W0);
                            break;
                        }
                    } else {
                        f3cVar.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
            default:
                super.w(co9Var, i, list);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [r92] */
    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View qq5Var;
        View view;
        FrameLayout frameLayout;
        View view2;
        View qq5Var2;
        f6c f6cVar;
        f6c f6cVar2;
        f6c f6cVar3;
        f6c f6cVar4;
        f6c f6cVar5;
        View f3cVar;
        un8 un8Var;
        ViewGroup viewGroup2;
        View auaVar;
        FrameLayout frameLayout2;
        byte b = this.c;
        byte b2 = 17;
        byte b3 = 6;
        Object obj = this.e;
        final byte b4 = 2;
        final byte b5 = 1;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                y92 y92Var = (y92) obj;
                boolean z = y92Var.M;
                f6c f6cVar6 = y92Var.c;
                switch (i) {
                    case 0:
                        qq5Var = new qq5((Context) obj2, j6c.F6, 21, 15, false, y92Var.c);
                        break;
                    case 1:
                        View auaVar2 = new aua(context, (le9) null);
                        new pq2(new ColorDrawable(j6c.u0(j6c.U6, f6cVar6)), j6c.W0(context, R.drawable.greydivider, j6c.V6)).x = true;
                        qq5Var = auaVar2;
                        break;
                    case 2:
                        qq5Var = new r3c(context, f6cVar6);
                        break;
                    case 3:
                        qq5Var = new b3c(context, f6cVar6);
                        break;
                    case 4:
                    case 11:
                        s92 s92Var = new s92(this, (Context) obj2, y92Var.a0 ? 1 : 0, y92Var.c, i);
                        if (i == 11 && !z) {
                            s92Var.setTextRight(98);
                            mw8 b6 = s92Var.b();
                            final boolean z2 = false ? 1 : 0;
                            b6.setOnClickListener(new View.OnClickListener(this) { // from class: r92
                                public final /* synthetic */ w92 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    byte b7 = z2;
                                    w92 w92Var = this.b;
                                    switch (b7) {
                                        case 0:
                                            ((y92) w92Var.e).s0(-2);
                                            break;
                                        case 1:
                                            ((y92) w92Var.e).s0(-3);
                                            break;
                                        default:
                                            ((y92) w92Var.e).l0(view3, (nx8) view3.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        s92Var.e();
                        s92Var.setIconsColor(j6c.i7);
                        s92Var.d(new t92(this, s92Var, i));
                        qq5Var = s92Var;
                        break;
                    case 5:
                    default:
                        v92 v92Var = new v92(this, (Context) obj2, y92Var.a0 ? 1 : 0, new View.OnClickListener(this) { // from class: r92
                            public final /* synthetic */ w92 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view3) {
                                byte b7 = b4;
                                w92 w92Var = this.b;
                                switch (b7) {
                                    case 0:
                                        ((y92) w92Var.e).s0(-2);
                                        break;
                                    case 1:
                                        ((y92) w92Var.e).s0(-3);
                                        break;
                                    default:
                                        ((y92) w92Var.e).l0(view3, (nx8) view3.getParent(), true);
                                        break;
                                }
                            }
                        }, y92Var.c);
                        if (!z) {
                            v92Var.setTextRight(v18.V1);
                            v92Var.b().setOnClickListener(new wd1((Object) this, (Object) v92Var, (byte) 12));
                        }
                        int i2 = j6c.i7;
                        v92Var.setIconsColor(i2);
                        ck2 ck2Var = v92Var.r;
                        if (ck2Var != null) {
                            ck2Var.getCheckBoxBase().i(cm.M(6.0f));
                            CheckBoxBase checkBoxBase = ck2Var.getCheckBoxBase();
                            float f = v92Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        v92Var.getCheckBox().b(-1, i2, j6c.e7);
                        v92Var.d(new h00(this, v92Var, b4));
                        v92Var.setShowNextButton(true);
                        EditTextBoldCursor textView = v92Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new dg(this, v92Var, b4));
                        textView.setOnKeyListener(new y6(v92Var, b4));
                        qq5Var = v92Var;
                        break;
                    case 6:
                        qq5Var = new f3c(context, f6cVar6);
                        break;
                    case 7:
                        u92 u92Var = new u92(this, context, y92Var.a0 ? 1 : 0);
                        u92Var.e();
                        if (!z) {
                            u92Var.setTextRight(98);
                            u92Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: r92
                                public final /* synthetic */ w92 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    byte b7 = b5;
                                    w92 w92Var = this.b;
                                    switch (b7) {
                                        case 0:
                                            ((y92) w92Var.e).s0(-2);
                                            break;
                                        case 1:
                                            ((y92) w92Var.e).s0(-3);
                                            break;
                                        default:
                                            ((y92) w92Var.e).l0(view3, (nx8) view3.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        u92Var.setIconsColor(j6c.i7);
                        u92Var.d(new h00(this, u92Var, b5));
                        qq5Var = u92Var;
                        break;
                    case 8:
                        View q92Var = new q92(context, false ? 1 : 0);
                        q92Var.setTag(-33024);
                        qq5Var = q92Var;
                        break;
                    case 9:
                        View wbVar = new wb(b3, context, this);
                        wbVar.setTag(-33024);
                        qq5Var = wbVar;
                        break;
                    case 10:
                        lx8 lx8Var = new lx8(context, f6cVar6);
                        lx8Var.getCheckBox().setIcon(R.drawable.permission_locked);
                        qq5Var = lx8Var;
                        break;
                }
                return ny6.g(qq5Var, qq5Var, -1, -2);
            case 1:
                Context context2 = (Context) obj2;
                if (i == 0) {
                    f3c f3cVar2 = new f3c(context2);
                    f3cVar2.d(j6c.a6, j6c.I6, j6c.J6, j6c.K6, j6c.L6);
                    f3cVar2.setTypeface(cm.o());
                    f3cVar2.setHeight(56);
                    view = f3cVar2;
                } else if (i == 1) {
                    view = new aua(context2, (le9) null);
                } else if (i == 2) {
                    view = new qq5(context2);
                } else if (i != 3) {
                    view = i != 4 ? new r3c(context2) : new g38(context2);
                } else {
                    o4b o4bVar = new o4b(context2, null);
                    o4bVar.setCallback(new lz2(this, (byte) 12));
                    view = o4bVar;
                }
                return ny6.g(view, view, -1, -2);
            case 2:
                Context context3 = (Context) obj2;
                View b3cVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new b3c(context3) : new g38(context3) : new r3c(context3) : new f3c(context3) : new qq5(context3, 22) : new z4c(context3) : new aua(context3, (le9) null);
                return ny6.g(b3cVar, b3cVar, -1, -2);
            case 3:
                return new lm9(new un4((wn4) obj, (Context) obj2));
            case 4:
                dz0 dz0Var = new dz0(0, null, (Activity) obj2);
                dz0Var.setBackground(null);
                dz0Var.setLayoutParams(new on9(-1, -2));
                return new lm9(dz0Var);
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = wz8.F(wz8.G(3)[i]);
                if (F == 1) {
                    frameLayout = new qq5(launchActivity);
                } else if (F != 2) {
                    frameLayout = new nd(launchActivity, null);
                } else {
                    at4 at4Var = new at4(launchActivity);
                    at4Var.setWillNotDraw(false);
                    TextPaint textPaint = new TextPaint(1);
                    at4Var.h = textPaint;
                    textPaint.setTextSize(cm.M(16.0f));
                    nfa nfaVar = new nfa(launchActivity);
                    at4Var.a = nfaVar;
                    nfaVar.setReportChanges(true);
                    nfaVar.setDelegate(new kn4(at4Var));
                    nfaVar.setImportantForAccessibility(2);
                    at4Var.addView(nfaVar, zdf.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                    frameLayout = at4Var;
                }
                frameLayout.setLayoutParams(new on9(-1, -2));
                return new lm9(frameLayout);
            case 6:
                Context context4 = (Context) obj2;
                if (i == 0) {
                    View qq5Var3 = new qq5(context4);
                    m7c.h(j6c.X5, null, qq5Var3);
                    view2 = qq5Var3;
                } else if (i == 1) {
                    m3c m3cVar = new m3c(context4);
                    m3cVar.setMultilineDetail(true);
                    m7c.h(j6c.X5, null, m3cVar);
                    view2 = m3cVar;
                } else if (i == 2) {
                    view2 = new aua(context4, (le9) null);
                } else if (i != 3) {
                    view2 = new r3c(context4);
                } else {
                    View z4cVar = new z4c(context4);
                    m7c.h(j6c.X5, null, z4cVar);
                    view2 = z4cVar;
                }
                return ny6.g(view2, view2, -1, -2);
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context5 = (Context) obj2;
                if (i == 0) {
                    f6cVar = ((e) notificationsSettingsActivity).resourceProvider;
                    qq5Var2 = new qq5(context5, f6cVar);
                } else if (i == 1) {
                    f6cVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    qq5Var2 = new f3c(context5, f6cVar2);
                } else if (i == 2) {
                    qq5Var2 = new m3c(context5);
                } else if (i == 3) {
                    Context context6 = (Context) obj2;
                    f6cVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                    qq5Var2 = new g38(context6, 21, 64, true, f6cVar3);
                } else if (i == 4) {
                    qq5Var2 = new aua(context5, (le9) null);
                } else if (i != 5) {
                    f6cVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                    qq5Var2 = new r3c(context5, f6cVar5);
                } else {
                    f6cVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                    qq5Var2 = new z4c(0, f6cVar4, context5);
                }
                return new lm9(qq5Var2);
            case 8:
                Context context7 = (Context) obj2;
                if (i == 0) {
                    f3cVar = new f3c(context7);
                } else if (i == 1) {
                    f3cVar = new z4c(context7);
                } else if (i == 3) {
                    f3cVar = new qq5(context7);
                } else if (i != 4) {
                    f3cVar = new r3c(context7);
                } else {
                    f3cVar = new yd8(context7);
                    f3cVar.setTag(-33024);
                }
                return new lm9(f3cVar);
            case 9:
                Context context8 = (Context) obj2;
                vo8 vo8Var = new vo8(context8);
                vo8Var.e = new Paint();
                vo8Var.b = new f07[4];
                vo8Var.a = new to8[4];
                for (int i3 = 0; i3 < 4; i3++) {
                    vo8Var.a[i3] = new to8(vo8Var, context8);
                    vo8Var.addView(vo8Var.a[i3]);
                    vo8Var.a[i3].setVisibility(4);
                    vo8Var.a[i3].setTag(Integer.valueOf(i3));
                    vo8Var.a[i3].setOnClickListener(new k67(vo8Var, (byte) 19));
                }
                vo8Var.setDelegate(new td8(this, (byte) 5));
                return new lm9(vo8Var);
            case 10:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    f6c f6cVar7 = ((ko8) obj).M0;
                    vn8 vn8Var = new vn8(context9);
                    vn8Var.e = new zi7(vn8Var, (byte) 8);
                    TextView textView2 = new TextView(context9);
                    vn8Var.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    vn8Var.addView(textView2, zdf.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context9);
                    vn8Var.b = textView3;
                    m7c.X(textView3, j6c.ig, f6cVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    vn8Var.addView(textView3, zdf.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    xn8 xn8Var = new xn8(context9);
                    Paint paint = new Paint();
                    xn8Var.a = paint;
                    Paint paint2 = new Paint(1);
                    xn8Var.b = paint2;
                    xn8Var.c = cm.M(16.0f);
                    xn8Var.d = 0;
                    xn8Var.e = 0.0f;
                    xn8Var.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    vn8Var.c = xn8Var;
                    vn8Var.addView(xn8Var, zdf.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    vn8Var.setSeekBarDelegate(new td8(this, b3));
                    un8Var = vn8Var;
                } else {
                    un8 un8Var2 = new un8(context9);
                    un8Var2.setOnClickListener(new k67(this, b2));
                    un8Var = un8Var2;
                }
                return new lm9(un8Var);
            case 11:
                so8 so8Var = (so8) obj;
                boolean z3 = so8Var.v0;
                Context context10 = (Context) obj2;
                if (i == 0) {
                    mn8 mn8Var = new mn8(context10, null);
                    mn8Var.setDelegate(new po8(this));
                    mn8Var.getCheckFrame().setVisibility(so8Var.X != 0 ? 8 : 0);
                    viewGroup2 = mn8Var;
                } else if (i == 1) {
                    ViewGroup frameLayout3 = new FrameLayout(context10);
                    frameLayout3.setLayoutParams(new on9(-1, -2));
                    RadialProgressView radialProgressView = new RadialProgressView(context10, null);
                    radialProgressView.setProgressColor(-11371101);
                    frameLayout3.addView(radialProgressView, zdf.c(-1.0f, -1));
                    viewGroup2 = frameLayout3;
                } else if (i == 2) {
                    viewGroup2 = new jwa(1, null, context10);
                } else if (i != 3) {
                    wu3 wu3Var = new wu3(context10, null);
                    wu3Var.setForceDarkTheme(z3);
                    viewGroup2 = wu3Var;
                } else {
                    b3c b3cVar2 = new b3c(23, context10, true);
                    b3cVar2.setLayoutParams(new on9(-1, -2));
                    viewGroup2 = b3cVar2;
                    if (z3) {
                        m7c.W(b3cVar2.a, so8Var.z0, null);
                        m7c.s(b3cVar2.e, j6c.ah, null, PorterDuff.Mode.MULTIPLY);
                        viewGroup2 = b3cVar2;
                    }
                }
                return new lm9(viewGroup2);
            case 12:
                Context context11 = (Context) obj2;
                xo8 xo8Var = new xo8(context11);
                xo8Var.setWillNotDraw(false);
                xf0 xf0Var = new xf0(context11);
                xo8Var.a = xf0Var;
                xf0Var.setRoundRadius(cm.M(4.0f));
                xo8Var.addView(xf0Var, zdf.c(-1.0f, -1));
                FrameLayout frameLayout4 = new FrameLayout(context11);
                xo8Var.b = frameLayout4;
                xo8Var.addView(frameLayout4, zdf.e(42, 42, 53));
                wo8 wo8Var = new wo8(context11);
                xo8Var.e = wo8Var;
                wo8Var.setWillNotDraw(false);
                wo8Var.setPadding(cm.M(3.0f), 0, cm.M(3.0f), 0);
                xo8Var.addView(wo8Var, zdf.e(-1, 16, 83));
                wo8Var.addView(nk4.l(context11, R.drawable.ic_video), zdf.e(-2, -2, 19));
                TextView textView4 = new TextView(context11);
                xo8Var.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                wo8Var.addView(textView4, zdf.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                ck2 ck2Var2 = new ck2(24, null, context11);
                xo8Var.c = ck2Var2;
                ck2Var2.setDrawBackgroundAsArc(11);
                ck2Var2.b(j6c.Q9, j6c.R9, j6c.P9);
                xo8Var.addView(ck2Var2, zdf.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                ck2Var2.setVisibility(0);
                xo8Var.setFocusable(true);
                frameLayout4.setOnClickListener(new k67(this, (byte) 21));
                return new lm9(xo8Var);
            case 13:
                Context context12 = (Context) obj2;
                if (i == 0) {
                    auaVar = new aua(context12, (le9) null);
                } else if (i == 1) {
                    auaVar = new z4c(context12);
                    m7c.h(j6c.X5, null, auaVar);
                } else if (i == 2) {
                    auaVar = new qq5(context12);
                    m7c.h(j6c.X5, null, auaVar);
                } else if (i == 3) {
                    auaVar = new f3c(context12);
                    m7c.h(j6c.X5, null, auaVar);
                } else if (i == 4) {
                    auaVar = new r3c(context12);
                } else if (i != 6) {
                    auaVar = new hd9((ProxyListActivity) obj, context12);
                    m7c.h(j6c.X5, null, auaVar);
                } else {
                    auaVar = new o4b(context12, null);
                    m7c.h(j6c.X5, null, auaVar);
                }
                return ny6.g(auaVar, auaVar, -1, -2);
            case 14:
                Context context13 = (Context) obj2;
                j1b j1bVar = (j1b) obj;
                if (i != 0) {
                    FrameLayout d79Var = new d79(context13, (byte) 7);
                    d79Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context13);
                    j1bVar.n1 = textView5;
                    m7c.X(textView5, j6c.D5, j1bVar.K0);
                    j1bVar.n1.setTextSize(1, 14.0f);
                    j1bVar.n1.setGravity(17);
                    j1bVar.n1.setPadding(0, 0, 0, cm.M(8.0f));
                    d79Var.addView(j1bVar.n1, zdf.c(40.0f, -1));
                    frameLayout2 = d79Var;
                } else {
                    frameLayout2 = new g1b(54, j1bVar.K0, context13, false);
                }
                return new lm9(frameLayout2);
            case 15:
                return new lm9(new fxb((gxb) obj, ((gxb) obj2).getContext()));
            case 16:
                Context context14 = (Context) obj2;
                View yk3Var = i == 0 ? new yk3(context14, false) : new tm6(context14);
                yk3Var.setLayoutParams(new on9(-1, -2));
                return new lm9(yk3Var);
            default:
                return new lm9(new m3d((o3d) obj, (Context) obj2));
        }
    }

    @Override // gn9
    public final void y(co9 co9Var) {
        int i;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                y92 y92Var = (y92) obj;
                ww8 ww8Var = y92Var.C1;
                boolean z = y92Var.M;
                int i2 = co9Var.f;
                View view = co9Var.a;
                if (i2 != 4) {
                    if (i2 != 11) {
                        if (i2 != 5) {
                            if (i2 == 7) {
                                nx8 nx8Var = (nx8) view;
                                nx8Var.setTag(1);
                                CharSequence charSequence = y92Var.h0;
                                nx8Var.o(charSequence != null ? charSequence : "", on6.M0(2131754467, null), false);
                                nx8Var.setTag(null);
                                if (!z) {
                                    nx8Var.e.a(ww8Var.b(-3), false);
                                }
                                y92Var.w0(co9Var.b(), view);
                                break;
                            }
                        } else {
                            int b2 = co9Var.b();
                            nx8 nx8Var2 = (nx8) view;
                            nx8Var2.setTag(1);
                            nx8Var2.a.a(y92Var.q0, false);
                            int i3 = b2 - y92Var.I0;
                            nx8Var2.o(y92Var.c0[i3], on6.M0(z ? 2131743575 : 2131747380, null), true);
                            nx8Var2.setTag(null);
                            if (y92Var.z0 == b2) {
                                EditTextBoldCursor textView = nx8Var2.getTextView();
                                textView.requestFocus();
                                y92Var.d.v(textView);
                                y92Var.z0 = -1;
                            }
                            if (!z) {
                                nx8Var2.e.a(ww8Var.b(i3), false);
                            }
                            y92Var.w0(b2, view);
                            break;
                        }
                    } else {
                        nx8 nx8Var3 = (nx8) view;
                        nx8Var3.setTag(1);
                        CharSequence charSequence2 = y92Var.g0;
                        nx8Var3.o(charSequence2 != null ? charSequence2 : "", on6.M0(2131746055, null), false);
                        nx8Var3.setTag(null);
                        nx8Var3.e.a(ww8Var.b(-2), false);
                        y92Var.w0(co9Var.b(), view);
                        break;
                    }
                } else {
                    nx8 nx8Var4 = (nx8) view;
                    nx8Var4.setTag(1);
                    CharSequence charSequence3 = y92Var.f0;
                    nx8Var4.o(charSequence3 != null ? charSequence3 : "", on6.M0(z ? 2131743573 : 2131746054, null), true);
                    nx8Var4.setTag(null);
                    y92Var.w0(co9Var.b(), view);
                    break;
                }
                break;
            case 2:
                if (co9Var.f == 3) {
                    f3c f3cVar = (f3c) co9Var.a;
                    int b3 = co9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 != dataSettingsActivity.I) {
                        if (b3 != dataSettingsActivity.H) {
                            if (b3 != dataSettingsActivity.J) {
                                if (b3 != dataSettingsActivity.K) {
                                    if (b3 != dataSettingsActivity.N) {
                                        if (b3 == dataSettingsActivity.O) {
                                            boolean z2 = hwa.a;
                                            f3cVar.setChecked(fk6.e(1024));
                                            break;
                                        }
                                    } else {
                                        boolean z3 = hwa.a;
                                        f3cVar.setChecked(fk6.e(2048));
                                        break;
                                    }
                                } else {
                                    f3cVar.setChecked(hwa.y0);
                                    break;
                                }
                            } else {
                                f3cVar.setChecked(hwa.x0);
                                break;
                            }
                        } else {
                            f3cVar.setChecked(hwa.w0);
                            break;
                        }
                    } else {
                        f3cVar.setChecked(hwa.z0);
                        break;
                    }
                }
                break;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (co9Var.f == 3) {
                    f3c f3cVar2 = (f3c) co9Var.a;
                    int b4 = co9Var.b();
                    i = proxyListActivity.useProxyRow;
                    if (b4 != i) {
                        if (b4 == proxyListActivity.w) {
                            f3cVar2.setChecked(hwa.W0);
                            break;
                        }
                    } else {
                        f3cVar2.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
        }
    }

    @Override // gn9
    public final void z(co9 co9Var) {
        switch (this.c) {
            case 0:
                y92 y92Var = (y92) this.e;
                int i = co9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((nx8) co9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (y92Var.a0) {
                            p92 p92Var = y92Var.R;
                            if (p92Var != null) {
                                p92Var.f();
                            }
                            y92Var.n0(true);
                        }
                        y92Var.v1 = null;
                        textView.clearFocus();
                        y92Var.d.j(textView);
                        break;
                    }
                }
                break;
        }
    }

    public w92(bt4 bt4Var, LaunchActivity launchActivity) {
        this.c = (byte) 5;
        this.e = bt4Var;
        this.d = launchActivity;
    }

    public /* synthetic */ w92(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public w92(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 13;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
